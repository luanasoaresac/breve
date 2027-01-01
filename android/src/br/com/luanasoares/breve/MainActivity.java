package br.com.luanasoares.breve;

import android.Manifest;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Casca Android do Breve. A interface é a mesma página da web, guardada dentro do APK.
 * Aqui ficam só o que a página não consegue fazer sozinha: pedir o microfone ao Android,
 * ditar, copiar texto, manter a tela acesa e pintar as barras do sistema.
 */
public class MainActivity extends Activity {
    /** Endereço reservado pelo Android para conteúdo local. Nada é buscado neste site. */
    private static final String HOST = "appassets.androidplatform.net";
    private static final String INICIO = "https://" + HOST + "/index.html";
    private static final int PEDIR_GRAVAR = 1;
    private static final int PEDIR_DITAR = 2;

    private WebView web;
    private PermissionRequest pedido;
    private SpeechRecognizer ouvido;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        web = new WebView(this);
        web.setBackgroundColor(getResources().getColor(R.color.fundo, getTheme()));
        web.setOverScrollMode(View.OVER_SCROLL_NEVER);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);

        web.addJavascriptInterface(new Ponte(), "BreveAndroid");
        web.setWebViewClient(new Paginas());
        web.setWebChromeClient(new Microfone());

        String url = estado == null ? null : estado.getString("url");
        web.loadUrl(url != null && url.startsWith("https://" + HOST + "/") ? url : INICIO);
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        estado.putString("url", web.getUrl());
    }

    /** O botão voltar fecha o menu, a nota ou as configurações. Na tela inicial, sai do app. */
    @Override
    public void onBackPressed() {
        web.evaluateJavascript("!!(self.breveVoltar&&breveVoltar())", new ValueCallback<String>() {
            @Override
            public void onReceiveValue(String tratou) {
                if (!"true".equals(tratou)) moveTaskToBack(true);
            }
        });
    }

    @Override
    protected void onDestroy() {
        if (ouvido != null) ouvido.destroy();
        web.destroy();
        super.onDestroy();
    }

    private boolean podeGravar() {
        return checkSelfPermission(Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED;
    }

    @Override
    public void onRequestPermissionsResult(int codigo, String[] permissoes, int[] respostas) {
        super.onRequestPermissionsResult(codigo, permissoes, respostas);
        if (codigo == PEDIR_GRAVAR && pedido != null) {
            responder(pedido);
            pedido = null;
        } else if (codigo == PEDIR_DITAR) {
            if (podeGravar()) ouvir();
            else avisar("erro", "");
        }
    }

    private void responder(PermissionRequest p) {
        if (podeGravar()) p.grant(new String[]{PermissionRequest.RESOURCE_AUDIO_CAPTURE});
        else p.deny();
    }

    private void avisar(String tipo, String texto) {
        web.evaluateJavascript("self.breveVoz&&breveVoz(" + JSONObject.quote(tipo) + "," + JSONObject.quote(texto) + ")", null);
    }

    /* ---------- Arquivos do app ---------- */

    private class Paginas extends WebViewClient {
        @Override
        public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
            Uri u = r.getUrl();
            if (!HOST.equals(u.getHost())) return null;
            String caminho = u.getPath();
            if (caminho == null || caminho.equals("/")) caminho = "/index.html";
            Map<String, String> cabecalho = new HashMap<String, String>();
            cabecalho.put("Cache-Control", "no-cache");
            try {
                byte[] b = ler("www" + caminho);
                String faixa = null;
                for (Map.Entry<String, String> h : r.getRequestHeaders().entrySet())
                    if ("range".equalsIgnoreCase(h.getKey())) faixa = h.getValue();
                if (faixa != null && faixa.matches("bytes=\\d+-\\d*")) {
                    String[] p = faixa.substring(6).split("-");
                    int de = Integer.parseInt(p[0]);
                    int ate = p.length > 1 ? Math.min(Integer.parseInt(p[1]), b.length - 1) : b.length - 1;
                    if (de <= ate) {
                        cabecalho.put("Accept-Ranges", "bytes");
                        cabecalho.put("Content-Range", "bytes " + de + "-" + ate + "/" + b.length);
                        cabecalho.put("Content-Length", String.valueOf(ate - de + 1));
                        return new WebResourceResponse(tipo(caminho), null, 206, "Partial Content", cabecalho,
                                new ByteArrayInputStream(b, de, ate - de + 1));
                    }
                }
                return new WebResourceResponse(tipo(caminho), texto(caminho) ? "utf-8" : null, 200, "OK", cabecalho,
                        new ByteArrayInputStream(b));
            } catch (IOException e) {
                return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", cabecalho,
                        new ByteArrayInputStream(new byte[0]));
            }
        }

        /** Links para fora abrem no navegador, nunca dentro do app. Sem @Override: o método é do Android 7 e o app compila com a base do 6. */
        public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
            if (HOST.equals(r.getUrl().getHost())) return false;
            if ("https".equals(r.getUrl().getScheme())) {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, r.getUrl()));
                } catch (RuntimeException e) {
                    // Sem navegador instalado: não há o que abrir.
                }
            }
            return true;
        }
    }

    private byte[] ler(String caminho) throws IOException {
        InputStream e = getAssets().open(caminho);
        try {
            ByteArrayOutputStream s = new ByteArrayOutputStream();
            byte[] b = new byte[16384];
            for (int n; (n = e.read(b)) > 0; ) s.write(b, 0, n);
            return s.toByteArray();
        } finally {
            e.close();
        }
    }

    private static boolean texto(String c) {
        return c.endsWith(".html") || c.endsWith(".js") || c.endsWith(".webmanifest");
    }

    private static String tipo(String c) {
        c = c.toLowerCase(Locale.ROOT);
        if (c.endsWith(".html")) return "text/html";
        if (c.endsWith(".js")) return "text/javascript";
        if (c.endsWith(".mp3")) return "audio/mpeg";
        if (c.endsWith(".woff2")) return "font/woff2";
        if (c.endsWith(".png")) return "image/png";
        if (c.endsWith(".webmanifest")) return "application/manifest+json";
        return "application/octet-stream";
    }

    /* ---------- Microfone para gravar ---------- */

    private class Microfone extends WebChromeClient {
        @Override
        public void onPermissionRequest(final PermissionRequest p) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    boolean audio = false;
                    for (String r : p.getResources())
                        if (PermissionRequest.RESOURCE_AUDIO_CAPTURE.equals(r)) audio = true;
                    if (!audio || !HOST.equals(p.getOrigin().getHost())) {
                        p.deny();
                    } else if (podeGravar()) {
                        responder(p);
                    } else {
                        pedido = p;
                        requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, PEDIR_GRAVAR);
                    }
                }
            });
        }

        @Override
        public void onPermissionRequestCanceled(PermissionRequest p) {
            pedido = null;
        }
    }

    /* ---------- Ditado ---------- */

    private void ouvir() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            avisar("erro", "");
            return;
        }
        if (ouvido == null) {
            ouvido = SpeechRecognizer.createSpeechRecognizer(this);
            ouvido.setRecognitionListener(new Ouvinte());
        }
        Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "pt-BR");
        i.putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true);
        i.putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, getPackageName());
        ouvido.startListening(i);
    }

    private class Ouvinte implements RecognitionListener {
        private String primeiro(Bundle b) {
            ArrayList<String> l = b == null ? null : b.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
            return l == null || l.isEmpty() || l.get(0) == null ? "" : l.get(0);
        }

        @Override
        public void onResults(Bundle b) {
            avisar("final", primeiro(b));
            avisar("fim", "");
        }

        @Override
        public void onPartialResults(Bundle b) {
            avisar("parcial", primeiro(b));
        }

        @Override
        public void onError(int erro) {
            boolean silencio = erro == SpeechRecognizer.ERROR_NO_MATCH
                    || erro == SpeechRecognizer.ERROR_SPEECH_TIMEOUT
                    || erro == SpeechRecognizer.ERROR_CLIENT;
            avisar(silencio ? "silencio" : "erro", "");
        }

        @Override public void onReadyForSpeech(Bundle b) { }
        @Override public void onBeginningOfSpeech() { }
        @Override public void onRmsChanged(float v) { }
        @Override public void onBufferReceived(byte[] b) { }
        @Override public void onEndOfSpeech() { }
        @Override public void onEvent(int t, Bundle b) { }
    }

    /* ---------- O que a página pode pedir ao Android ---------- */

    private class Ponte {
        @JavascriptInterface
        public void ouvir() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (podeGravar()) MainActivity.this.ouvir();
                    else requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, PEDIR_DITAR);
                }
            });
        }

        @JavascriptInterface
        public void parar() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (ouvido != null) ouvido.stopListening();
                }
            });
        }

        @JavascriptInterface
        public void copiar(final String t) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    ClipboardManager c = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    c.setPrimaryClip(ClipData.newPlainText("Breve", t));
                }
            });
        }

        /** Vibração curta ao segurar uma nota. Respeita o ajuste do celular e não pede permissão. */
        @JavascriptInterface
        public void toque() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    web.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                }
            });
        }

        @JavascriptInterface
        public void telaAcesa(final boolean sim) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (sim) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                    else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                }
            });
        }

        @JavascriptInterface
        public void barras(final boolean escuro) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    int fundo = Color.parseColor(escuro ? "#121212" : "#ffffff");
                    web.setBackgroundColor(fundo);
                    getWindow().setStatusBarColor(fundo);
                    int claro = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                    if (Build.VERSION.SDK_INT >= 26) {
                        claro |= 0x10; // SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR
                        getWindow().setNavigationBarColor(fundo);
                    } else {
                        getWindow().setNavigationBarColor(Color.BLACK);
                    }
                    getWindow().getDecorView().setSystemUiVisibility(escuro ? 0 : claro);
                }
            });
        }
    }
}
