/* Guarda o app no aparelho para abrir sem internet.
   Arquivos do app: tenta a rede primeiro, para pegar atualizações. Biblioteca do transcritor: usa a cópia guardada. */
const CACHE = 'breve-2';
const APP = ['./', 'index.html', 'transcrever.js', 'exemplo.mp3', 'manifest.webmanifest', 'fontes/inter-tight-latin-wght-normal.woff2', 'fontes/inter-tight-latin-wght-italic.woff2', 'icones/icone-192.png'];

self.addEventListener('install', e => e.waitUntil(caches.open(CACHE).then(c => c.addAll(APP)).then(() => self.skipWaiting())));
self.addEventListener('activate', e => e.waitUntil(
  caches.keys().then(ks => Promise.all(ks.filter(k => k.startsWith('breve-') && k !== CACHE).map(k => caches.delete(k)))).then(() => self.clients.claim())
));
self.addEventListener('fetch', e => {
  const r = e.request, u = new URL(r.url);
  if (r.method !== 'GET' || r.headers.has('range')) return;
  const guardar = x => { if (x.ok) { const c = x.clone(); e.waitUntil(caches.open(CACHE).then(k => k.put(r, c))); } return x; };
  if (u.hostname === 'cdn.jsdelivr.net') e.respondWith(caches.match(r).then(x => x || fetch(r).then(guardar)));
  else if (u.origin === location.origin) e.respondWith(fetch(r).then(guardar).catch(() => caches.match(r, { ignoreSearch: true }).then(x => x || Response.error())));
});
