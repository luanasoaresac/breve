# Segurança

## Como avisar sobre um problema

Encontrou uma falha? Não abra uma issue pública. Na aba **Security** deste repositório, use **Report a vulnerability**. O aviso chega só para quem mantém o projeto.

Conte o que acontece, como repetir e em qual aparelho. Este é um projeto pessoal, mantido por uma pessoa, então a resposta pode levar alguns dias.

## Versão com suporte

Só a versão mais recente recebe correções.

## O que o app faz para proteger quem usa

- **Notas no aparelho:** textos e áudios ficam no espaço reservado do app ou do navegador. O APK não os inclui na cópia de segurança do Google
- **Comunicação restrita:** a tela do app só pode acessar os próprios arquivos. Qualquer outra conexão feita por ela é bloqueada
- **Conteúdo local:** o APK carrega apenas arquivos guardados dentro dele. Links externos abrem no navegador
- **Poucas permissões:** microfone, ajuste de áudio e internet
- **Texto colado sem código:** o que a pessoa cola entra como texto puro
- **Versões fixas:** a biblioteca e o modelo do transcritor têm versão definida no código, para que uma mudança na origem não chegue ao app sem revisão
- **APK assinado:** o Android recusa uma atualização que não tenha a mesma assinatura do app instalado

## O que ele não protege

- As notas não têm senha nem criptografia própria. Quem desbloqueia o celular consegue abri-las
- Excluir uma nota é definitivo. Não existe lixeira nem cópia
- O transcritor é código de terceiros, baixado do jsDelivr e do Hugging Face. Ele roda separado da tela, mas na mesma área do app onde ficam as notas. Quem nunca usa a transcrição de áudio gravado não o baixa
- O ditado depende do serviço de voz do Android ou do navegador, que pode processar a fala na internet
- Na versão do navegador, outras páginas publicadas no mesmo endereço (`luanasoaresac.github.io`) compartilham o espaço de armazenamento
- Um celular com vírus ou com acesso de administrador liberado pode expor qualquer app, inclusive este

O projeto não passou por uma auditoria de segurança independente.
