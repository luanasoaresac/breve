/* Transcreve um áudio já gravado, no próprio aparelho, com o modelo Whisper.
   Roda separado da tela para o app não travar. O áudio nunca é enviado:
   só o programa e o modelo são baixados, uma vez, e ficam guardados.
   A biblioteca entra com import() dentro daqui, e não no topo do arquivo: um import no topo
   obedece à proteção da página (Content-Security-Policy), que bloqueia qualquer outro site. */
const BIBLIOTECA = 'https://cdn.jsdelivr.net/npm/@huggingface/transformers@3.8.1';
const MODELO = 'onnx-community/whisper-base';
const REVISAO = '27a07b4b52b3a4c5886134bb4320e93e1a4bbc7c'; // versão fixa: uma mudança na origem não entra sozinha no app

let modelo = null, Fluxo = null;
const baixado = {};

async function carregar() {
  const { pipeline, env, TextStreamer } = await import(BIBLIOTECA);
  env.allowLocalModels = false;
  Fluxo = TextStreamer;
  return pipeline('automatic-speech-recognition', MODELO, {
    revision: REVISAO,
    dtype: 'q8',
    device: 'wasm',
    progress_callback: p => {
      if (!p.total || !/\.onnx$/.test(p.file || '')) return;
      baixado[p.file] = p.loaded || 0;
      const soma = Object.values(baixado).reduce((a, b) => a + b, 0);
      postMessage({ tipo: 'baixando', parte: Math.min(1, soma / 76.9e6) });
    }
  });
}

onmessage = async ({ data: { id, som } }) => {
  try {
    modelo ??= await carregar();
    postMessage({ tipo: 'transcrevendo' });
    // As palavras aparecem na tela conforme saem. O texto final substitui este rascunho
    let parcial = '';
    const streamer = new Fluxo(modelo.tokenizer, {
      skip_prompt: true,
      skip_special_tokens: true,
      callback_function: t => { parcial += t; postMessage({ tipo: 'parcial', texto: parcial }); }
    });
    const r = await modelo(som, {
      language: 'portuguese', task: 'transcribe', chunk_length_s: 30, stride_length_s: 5,
      no_repeat_ngram_size: 8, // impede que o modelo entre em laço e repita a mesma frase sem parar
      streamer
    });
    postMessage({ tipo: 'pronto', id, texto: (r.text || '').trim() });
  } catch (e) {
    postMessage({ tipo: 'erro', id, motivo: String(e && e.message || e) });
  }
};
