# Instalar o Breve no celular

## Android, pelo APK

1. No celular, abra a página de [versões](https://github.com/luanasoaresac/breve/releases/latest) e baixe o arquivo `Breve.apk`
2. Toque no arquivo baixado. O Android vai avisar que ele não vem da Play Store. Toque em **Configurações** e permita a instalação por esse aplicativo (o navegador ou o gerenciador de arquivos)
3. Volte e toque em **Instalar**. Se o Play Protect mostrar um aviso, ele aparece porque o app não foi publicado na loja
4. Abra o Breve e, na primeira gravação, permita o uso do microfone

Precisa do Android 7 ou mais novo, com o Android System WebView atualizado pela Play Store (versão 123 ou superior). Se as cores aparecerem erradas, atualize o WebView.

Depois de instalar, vale desligar de novo a permissão de instalar apps desconhecidos.

Se o celular não abrir o download, baixe no computador e envie o arquivo para você mesmo pelo WhatsApp ou pelo Google Drive. Instale só o arquivo que veio da página de versões deste repositório.

### Conferir se o arquivo é o original

Cada versão publicada traz o código SHA-256 do APK. No computador, compare com o do arquivo que você baixou:

```
certutil -hashfile Breve.apk SHA256    (Windows)
shasum -a 256 Breve.apk                (Mac)
sha256sum Breve.apk                    (Linux)
```

Se os códigos forem diferentes, não instale.

## Android ou iPhone, pelo navegador

1. Abra [luanasoaresac.github.io/breve](https://luanasoaresac.github.io/breve/)
2. No Chrome, toque nos três pontos e em **Adicionar à tela inicial** ou **Instalar app**. No Safari, toque em **Compartilhar** e em **Adicionar à Tela de Início**
3. Abra pelo ícone que apareceu

As notas do APK e as do navegador ficam separadas.

## Primeira transcrição

Ao tocar em **Transcrever**, o app pede para baixar o transcritor, cerca de 100 MB. Use o Wi-Fi e deixe o app aberto até terminar.

## Atualizar

Baixe o `Breve.apk` novo e instale por cima, sem desinstalar. As notas continuam no lugar. Na 1.1, o app baixa o transcritor mais uma vez, na primeira transcrição.

## Montar o APK

Só é necessário para quem quer mudar o código. No Ubuntu 24.04 ou no WSL do Windows:

```
sudo apt install default-jdk-headless aapt apksigner zipalign dalvik-exchange libandroid-23-java
./android/montar.sh
```

O arquivo sai em `android/saida/Breve.apk`.

O script assina o app com a chave `android/breve.keystore` e cria uma nova se ela não existir. **O Android só atualiza um app instalado se a nova versão tiver a mesma chave.** Com outra chave, é preciso desinstalar, e as notas se perdem. Guarde esse arquivo em um lugar seguro e não o publique: o `.gitignore` já o deixa de fora.

Para uma versão nova, aumente `versionCode` e `versionName` em `android/AndroidManifest.xml`.
