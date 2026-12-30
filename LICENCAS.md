# Licenças de terceiros

O Breve usa só recursos gratuitos e de licença aberta. Cada um continua com a licença de quem o criou.

| Recurso | Uso no app | Licença |
| --- | --- | --- |
| [Inter Tight](https://fonts.google.com/specimen/Inter+Tight) | Fonte de toda a interface | SIL Open Font License 1.1, em [fontes/OFL.txt](fontes/OFL.txt) |
| [Lucide](https://lucide.dev) 0.469.0 | Ícones, copiados para dentro do `index.html` | ISC, texto abaixo |
| [Transformers.js](https://github.com/huggingface/transformers.js) 3.8.1 | Roda o transcritor no aparelho | Apache 2.0 |
| [ONNX Runtime](https://github.com/microsoft/onnxruntime) | Motor usado pelo Transformers.js | MIT |
| [Whisper](https://github.com/openai/whisper), da OpenAI | Modelo de transcrição, na [versão convertida](https://huggingface.co/onnx-community/whisper-base) pela comunidade ONNX | MIT no original, Apache 2.0 na versão convertida |

O transcritor não faz parte deste repositório nem do APK. Ele é baixado da origem na primeira vez que a pessoa pede uma transcrição.

O áudio de exemplo (`exemplo.mp3`) tem voz sintética, gerada com o [eSpeak NG](https://github.com/espeak-ng/espeak-ng).

## Lucide

```
ISC License

Copyright (c) for portions of Lucide are held by Cole Bemis 2013-2022 as part of Feather (MIT). All other copyright (c) for Lucide are held by Lucide Contributors 2022.

Permission to use, copy, modify, and/or distribute this software for any
purpose with or without fee is hereby granted, provided that the above
copyright notice and this permission notice appear in all copies.

THE SOFTWARE IS PROVIDED "AS IS" AND THE AUTHOR DISCLAIMS ALL WARRANTIES
WITH REGARD TO THIS SOFTWARE INCLUDING ALL IMPLIED WARRANTIES OF
MERCHANTABILITY AND FITNESS. IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR
ANY SPECIAL, DIRECT, INDIRECT, OR CONSEQUENTIAL DAMAGES OR ANY DAMAGES
WHATSOEVER RESULTING FROM LOSS OF USE, DATA OR PROFITS, WHETHER IN AN
ACTION OF CONTRACT, NEGLIGENCE OR OTHER TORTIOUS ACTION, ARISING OUT OF
OR IN CONNECTION WITH THE USE OR PERFORMANCE OF THIS SOFTWARE.
```
