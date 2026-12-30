# Processo

## Ponto de partida

Um aplicativo de celular para textos curtos, minimalista, que também gravasse áudio e transcrevesse. O objetivo do projeto é estudar como um app assim é feito, da ideia ao arquivo instalado no aparelho.

## Referências

- **Tweek:** data em negrito sobre uma linha grossa e linhas finas de agenda. A lista de notas segue essa lógica e agrupa tudo por dia
- **Dieter Rams:** só o necessário, com a cor reservada para o que pede atenção. No gravador, a grade de furos lembra um alto-falante, e os furos abrem conforme o volume da voz

## Decisões

| Decisão | Motivo |
| --- | --- |
| Três tipos de nota: texto, áudio e lista | Cobrem o uso rápido sem abrir um menu longo |
| A nota de texto não tem campo de título | A primeira linha já cumpre esse papel, e a pessoa começa a escrever direto |
| Áudio e lista têm título | Sem ele, seria difícil reconhecer a nota depois |
| Contador de caracteres sempre visível, sem tempo de leitura | Em textos curtos, o tamanho informa mais que o tempo |
| Formatação no topo da nota | O teclado do celular cobre a parte de baixo da tela |
| Transcrição só quando a pessoa pede | O áudio é a nota. O texto é um complemento |
| Sem anexo de imagem | Fora do foco do app |

## O que mudou no caminho

1. **Criar nota:** a primeira versão tinha uma barra fixa embaixo com Texto, Áudio e Lista. Ela incomodava e tomava espaço das notas. Virou um botão de mais flutuante, que abre os três tipos
2. **Cor:** começou com um laranja único. Passou para três opções, com o vermelho como padrão
3. **Modo claro e escuro:** antes seguia só o celular. Agora a pessoa também pode escolher
4. **Segurança:** antes de publicar, o app passou por uma revisão. A cópia automática das notas para a nuvem foi desligada, a página foi impedida de se comunicar com outros sites e a versão do transcritor foi fixada
5. **Transcrição:** no celular, o microfone não atende a gravação e o ditado ao mesmo tempo. A solução foi transcrever depois, a partir do áudio salvo

## Estilo

| Elemento | Claro | Escuro |
| --- | --- | --- |
| Fundo | `#ffffff` | `#121212` |
| Texto | `#000000` | `#f3f3f1` |
| Apoio | `#6b6b68` | `#a09f9b` |
| Linhas | `#e3e3e0` | `#2d2d2c` |
| Vermelho, em textos | `#c4161c` | `#ff7067` |
| Azul, em textos | `#1d4ed8` | `#82aaff` |
| Verde, em textos | `#0b7440` | `#4fc684` |

Nos botões, cada cor tem um tom único para os dois modos: `#d9201f`, `#1f55e6` e `#0d8445`.

- **Fonte:** Inter Tight, em pesos 400 a 700
- **Área de toque:** 44 px ou mais nos botões
- **Movimento:** até 0,3 segundo, só para mostrar de onde algo veio. Quem reduz as animações no aparelho não as vê

## Testes

As telas e os fluxos foram testados em uma simulação de celular no Chrome, nas larguras de 320 e 375 px, com microfone simulado. O APK foi instalado em um celular Android. A transcrição foi testada no navegador com um áudio público em inglês, pedindo a resposta em português.
