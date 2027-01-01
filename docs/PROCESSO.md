# Processo

## Ponto de partida

Um aplicativo de celular para textos curtos, minimalista, que também gravasse áudio e transcrevesse. O objetivo do projeto é estudar como um app assim é feito, da ideia ao arquivo instalado no aparelho.

## Referências

- **Tweek:** data em negrito sobre uma linha grossa e linhas finas de agenda. A lista de notas segue essa lógica e agrupa tudo por dia
- **Dieter Rams:** só o necessário, com a cor reservada para o que pede atenção. No gravador, a grade de furos segue a do rádio-toca-discos dele, e os furos abrem conforme o volume da voz
- **Bauhaus:** as três cores primárias, vermelho, azul e amarelo, como opções de destaque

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
| Notas em pastas continuam na lista geral, com o nome da pasta ao lado | Nada parece ter sumido depois de ser organizado |
| Mover não pede confirmação, só oferece "Desfazer" | É uma ação fácil de reverter. Perguntar toda vez atrasa |
| Excluir pede confirmação, e o Cancelar tem mais destaque | É a única ação sem volta do app |
| Mover também aparece dentro da nota | Nem todo mundo descobre que dá para segurar |
| No modo claro, o amarelo fica em linhas e botões, nunca em texto | Texto amarelo sobre branco não se lê |

## O que mudou no caminho

1. **Criar nota:** a primeira versão tinha uma barra fixa embaixo com Texto, Áudio e Lista. Ela incomodava e tomava espaço das notas. Virou um botão de mais flutuante, que abre os três tipos
2. **Cor:** começou com um laranja único. Passou para três opções, com o vermelho como padrão
3. **Modo claro e escuro:** antes seguia só o celular. Agora a pessoa também pode escolher
4. **Segurança:** antes de publicar, o app passou por uma revisão. A cópia automática das notas para a nuvem foi desligada, a página foi impedida de se comunicar com outros sites e a versão do transcritor foi fixada
5. **Transcrição:** no celular, o microfone não atende a gravação e o ditado ao mesmo tempo. A solução foi transcrever depois, a partir do áudio salvo

## O que mudou na versão 1.1

1. **Grade do gravador:** os furos estavam em linhas e colunas, e a borda parecia irregular. A nova grade foi medida a partir de uma foto do aparelho: um furo no centro e anéis de 6, 12, 20, 24, 32 e 36
2. **Animação:** cada furo obedecia direto ao volume do microfone, que chega em blocos, e o resultado parecia um stop motion. Agora cada anel persegue o volume com um pequeno atraso, sobe rápido e desce devagar. A onda corre do centro para fora
3. **Cores:** o verde deu lugar ao amarelo. Três tons foram comparados nas telas. O escolhido fica entre o amarelo puro, que some no branco, e o alaranjado, que perde a referência
4. **Ícone:** a grade completa virava uma textura em tamanho pequeno. Ficou só com o centro e dois anéis
5. **Áudio que vira texto:** antes criava uma segunda nota. Agora é a mesma nota, com a gravação guardada nela
6. **Botões de formatação:** eram quadrados arredondados e destoavam dos outros. Viraram círculos

### Um erro que ensinou

A revisão de segurança da versão 1.0.1 bloqueou a comunicação da página com outros sites. Isso também impediu o transcritor de carregar, e o teste não pegou porque usava um transcritor simulado. A correção manteve a proteção e mudou a forma de carregar a biblioteca. O teste passou a usar a biblioteca real.

## Estilo

| Elemento | Claro | Escuro |
| --- | --- | --- |
| Fundo | `#ffffff` | `#121212` |
| Texto | `#000000` | `#f3f3f1` |
| Apoio | `#6b6b68` | `#a09f9b` |
| Linhas | `#e3e3e0` | `#2d2d2c` |
| Vermelho, em textos | `#d40511` | `#ff5c54` |
| Azul, em textos | `#0b43e6` | `#7ba4ff` |
| Amarelo, em textos | `#000000` | `#ffd400` |
| Vermelho, em botões | `#e30613` | `#e30613` |
| Azul, em botões | `#0b4bff` | `#0b4bff` |
| Amarelo, em botões | `#ffb800` | `#ffd400` |

- **Fonte:** Inter Tight, em pesos 400 a 700
- **Área de toque:** 44 px ou mais nos botões
- **Movimento:** até 0,3 segundo, só para mostrar de onde algo veio. Quem reduz as animações no aparelho não as vê

## Testes

As telas e os fluxos foram testados em uma simulação de celular no Chrome, nas larguras de 320 e 375 px, com microfone simulado. A passagem da versão 1.0.1 para a 1.1 foi testada com notas e áudio já gravados. O APK foi instalado em um celular Android. A transcrição foi testada no navegador com um áudio público em inglês, pedindo a resposta em português.
