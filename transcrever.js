/* Transcreve um áudio já gravado, no próprio aparelho, com o modelo Whisper.
   Roda separado da tela para o app não travar. O áudio nunca é enviado:
   só o programa e o modelo são baixados, uma vez, e ficam guardados. */
import { pipeline, env } from 'https://cdn.jsdelivr.net/npm/@huggingface/transformers@3.8.1';
env.allowLocalModels = false;

let modelo = null;
const baixado = {};

const carregar = () => pipeline('automatic-speech-recognition', 'onnx-community/whisper-base', {
  revision: '27a07b4b52b3a4c5886134bb4320e93e1a4bbc7c', // versão fixa: uma mudança na origem não entra sozinha no app
  dtype: 'q8',
  device: 'wasm',
  progress_callback: p => {
    if (!p.total || !/\.onnx$/.test(p.file || '')) return;
    baixado[p.file] = p.loaded || 0;
    const soma = Object.values(baixado).reduce((a, b) => a + b, 0);
    postMessage({ tipo: 'baixando', parte: Math.min(1, soma / 76.9e6) });
  }
});

onmessage = async ({ data: { id, som } }) => {
  try {
    modelo ??= await carregar();
    postMessage({ tipo: 'transcrevendo' });
    const r = await modelo(som, { language: 'portuguese', task: 'transcribe', chunk_length_s: 30, stride_length_s: 5 });
    postMessage({ tipo: 'pronto', id, texto: (r.text || '').trim() });
  } catch (e) {
    postMessage({ tipo: 'erro', id, motivo: String(e && e.message || e) });
  }
};
