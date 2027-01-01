# Breve

![Quatro telas do Breve: notas agrupadas por dia e em pastas, nota de texto, gravação de áudio em andamento e configurações no modo escuro](docs/capa.png)

[Abrir no navegador](https://luanasoaresac.github.io/breve/) · [Baixar o APK para Android](https://github.com/luanasoaresac/breve/releases/latest)

Aplicativo de notas rápidas para celular, feito para textos curtos. A pessoa escolhe entre texto, áudio e lista, e começa a escrever ou gravar.

## O problema

Aplicativos de notas costumam pedir decisões antes da primeira palavra: pasta, modelo, etiqueta, formatação. Para uma ideia curta, isso é caminho demais. O Breve reduz a escolha a uma só: que tipo de nota é esta?

## O que dá para fazer

- **Texto:** negrito, itálico, dois níveis de título, lista, checklist, ditado e contador de caracteres
- **Áudio:** gravar, dar um título, ouvir e transcrever se precisar. A nota de áudio pode virar nota de texto sem perder a gravação
- **Lista:** itens para marcar, com a contagem do que já foi feito
- **Pastas:** juntar notas de um mesmo assunto, como uma pesquisa
- **Busca:** por nome, texto, pasta ou data (`29/12`, `dezembro`, `ontem`), com botão de calendário
- **Segurar uma nota:** mover para uma pasta, com opção de desfazer, ou excluir, com confirmação
- Escolher a cor de destaque (vermelho, azul ou amarelo) e o modo claro, escuro ou igual ao do celular

## Duas referências escondidas

- **O gravador** repete a grade do rádio-toca-discos de Dieter Rams: 131 furos iguais, um no centro e seis anéis. Com a voz, os anéis se abrem do centro para fora
- **As cores** são as três primárias associadas à Bauhaus

## Como usar no celular

| Caminho | Para quem | O que oferece |
| --- | --- | --- |
| APK | Android | App instalado, com ícone e microfone |
| Navegador | Android e iPhone | Abrir o link e escolher "Adicionar à tela inicial" |

O passo a passo está em [docs/INSTALAR.md](docs/INSTALAR.md).

## Segurança e privacidade

As notas e os áudios ficam só no aparelho. Não há conta, servidor, anúncio nem estatística de uso.

**O que o app pede ao celular**

| Permissão | Para quê |
| --- | --- |
| Microfone | Gravar e ditar. O Android pergunta antes do primeiro uso |
| Ajuste de áudio | Preparar o microfone para a gravação |
| Internet | Baixar o transcritor, só quando a pessoa pede uma transcrição |

O app não pede acesso a contatos, fotos, arquivos, localização, câmera ou SMS.

**O que passa pela internet**

- **Transcrição de áudio gravado:** roda no próprio celular. Na primeira vez, o app baixa o transcritor, cerca de 100 MB. O áudio não é enviado.
- **Ditado:** usa o reconhecimento de voz do Android ou do navegador. Dependendo do aparelho, esse serviço processa a fala na internet, segundo as regras de quem o fornece.

**Para instalar com segurança**

- Baixe o APK só pela página de [versões](https://github.com/luanasoaresac/breve/releases/latest) deste repositório. Cópias recebidas de outras pessoas podem ter sido alteradas
- Confira o código SHA-256 do arquivo, como explica o [guia de instalação](docs/INSTALAR.md#conferir-se-o-arquivo-é-o-original)
- Depois de instalar, desligue de novo a permissão de instalar apps desconhecidos

As notas não têm senha nem criptografia própria: quem desbloqueia o celular consegue abri-las. Não guarde senhas, dados de cartão ou documentos no Breve.

Este é um projeto de estudo e não passou por uma auditoria de segurança independente. A lista de proteções e o canal para avisar sobre um problema estão em [SECURITY.md](SECURITY.md).

## Como funciona

A interface inteira está no `index.html`, em HTML, CSS e JavaScript, sem etapa de instalação. O APK é uma casca Android que carrega essa mesma página de dentro do aparelho.

| Arquivo | O que faz |
| --- | --- |
| `index.html` | Telas, estilos e comportamento do app |
| `transcrever.js` | Transcrição de áudio gravado, com o modelo Whisper |
| `sw.js` e `manifest.webmanifest` | Instalação pelo navegador e uso sem internet |
| `fontes/` e `icones/` | Fonte Inter Tight e ícones do app |
| `android/` | Código da casca Android e o script que monta o APK |
| `SECURITY.md` | Proteções do app e como avisar sobre uma falha |
| `docs/` | Processo, instalação e imagens |

Para testar no computador, abra um servidor local na pasta e acesse `http://localhost:8000`:

```
python3 -m http.server 8000
```

Para montar o APK, veja [docs/INSTALAR.md](docs/INSTALAR.md#montar-o-apk).

## Limites conhecidos

- As notas não passam de um aparelho para outro. Desinstalar o app ou limpar os dados apaga tudo
- Excluir uma nota é definitivo: não existe lixeira
- A gravação para e é salva quando a pessoa sai do app
- A transcrição pode errar nomes próprios e fala com ruído, ou repetir um trecho. Em celulares mais simples pode demorar mais que o próprio áudio

## Como foi feito

Definição do problema, requisitos e decisões de interface são meus. O código foi escrito com o Claude, em conversa: eu descrevia o que precisava, testava e pedia os ajustes. As decisões estão em [docs/PROCESSO.md](docs/PROCESSO.md).

## Versões

### Versão 1.1, janeiro de 2027

- Pastas, busca por data e opções ao segurar uma nota
- Gravador com a grade em anéis e animação mais fluida
- Cores vermelho, azul e amarelo. O verde saiu
- A nota de áudio vira nota de texto sem criar uma cópia
- Ícone redesenhado, com menos pontos, para funcionar em tamanho pequeno
- Correção: na 1.0.1, a transcrição de áudio gravado não funcionava

### Versão 1, dezembro de 2026

- Notas de texto, áudio e lista
- Botão de mais flutuante, que substituiu uma barra fixa com os três tipos
- Configurações de cor e modo
- Transcrição no aparelho
- Instalação por APK e pelo navegador
- Revisão de segurança antes da publicação

## Próximos passos

- Exportar e importar as notas, para ter uma cópia de segurança
- Arrastar uma nota para dentro de uma pasta
- Reordenar os itens da lista
- Testar com outras pessoas e em aparelhos diferentes

## Licença

[CC BY-NC 4.0](https://creativecommons.org/licenses/by-nc/4.0/deed.pt-br): você pode usar, compartilhar e adaptar este projeto, desde que dê o crédito e indique o que mudou. Não é permitido o uso comercial, como vender o projeto ou uma versão modificada dele. Para uso comercial, fale comigo. O texto completo está no arquivo [LICENSE](LICENSE).

Sugestão de crédito: "Baseado no [Breve](https://github.com/luanasoaresac/breve), de Luana Soares".

A fonte, os ícones e o transcritor são de terceiros e têm licenças próprias, listadas em [LICENCAS.md](LICENCAS.md).

## Créditos

Criado e mantido por [@luanasoaresac](https://github.com/luanasoaresac). Código escrito com o Claude, da Anthropic. Referências visuais: [Tweek](https://tweek.so/) o trabalho de Dieter Rams e a Bauhaus. Este projeto não tem ligação com nenhum deles.
