# POCO MONOCHROME

Personalização minimalista em preto, branco e cinza para **POCO X3 Pro / MIUI**.

> **Seu papel de parede não será alterado.** O pack não baixa, troca, edita nem aplica wallpaper.

## Comece pelo assistente web

Abra o [ASSISTENTE INTERATIVO](https://miguelvelosopc-beep.github.io/POCO-MONOCHROME/) depois da publicação do GitHub Pages. Ele tem checklist com progresso salvo no navegador, links oficiais da Play Store, tutoriais e suporte offline após o primeiro carregamento.

Se ainda não abrir:
1. Abra a aba [Actions](https://github.com/miguelvelosopc-beep/POCO-MONOCHROME/actions).
2. Veja se **Publish POCO MONOCHROME** concluiu.
3. Se o GitHub pedir configuração, vá em Settings → Pages e escolha **GitHub Actions** como fonte.

## Aplicativo Android (APK)

Também há um projeto Android nativo em `android/`. Ele apresenta um checklist escuro, guarda o progresso no aparelho e abre os links oficiais da Play Store. Não solicita permissões especiais e não altera configurações do sistema.

O workflow **Build Android APK** compila o APK de teste automaticamente. Quando a execução terminar:
1. Abra [Actions](https://github.com/miguelvelosopc-beep/POCO-MONOCHROME/actions).
2. Entre na execução **Build Android APK** mais recente.
3. Na seção **Artifacts**, baixe `POCO-MONOCHROME-debug-apk`.
4. Extraia o ZIP e instale `app-debug.apk` no seu POCO. O Android pode pedir que você autorize a instalação para esse arquivo; só prossiga se o arquivo veio deste repositório.

O APK é um assistente, não um instalador silencioso. Android exige confirmação para instalar apps, trocar launcher e alterar configurações protegidas.

## Instalação rápida do visual

1. Instale [Niagara Launcher](https://play.google.com/store/apps/details?id=bitpit.launcher) pela Play Store.
2. Abra e defina-o como tela inicial padrão.
3. Escolha de 4 a 6 apps favoritos e deixe os demais na lista.
4. Ative aparência escura e texto claro, se disponível.
5. Opcional: instale [Whicons](https://play.google.com/store/apps/details?id=com.whicons.iconpack) e [KWGT](https://play.google.com/store/apps/details?id=org.kustom.widget).

## Documentação

- [Checklist](CHECKLIST.md)
- [Configuração do Niagara](launcher/niagara.md)
- [Ajustes seguros da MIUI](miui/ajustes.md)
- [Widget KWGT](widgets/kwgt.md)

## Reverter

Para voltar ao launcher anterior, abra Configurações → Apps → Apps padrão → Launcher/Tela inicial. Whicons e KWGT podem ser removidos como qualquer aplicativo. As alterações opcionais de animação podem ser revertidas para 1x.

## Compatibilidade

Pensado para POCO X3 Pro com MIUI. A tela do aparelho é **IPS LCD**, não AMOLED; o tema escuro é visual e não proporciona a economia típica de um painel OLED.
