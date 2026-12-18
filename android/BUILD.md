# Compilação do APK

O workflow `.github/workflows/android-apk.yml` executa `gradle assembleDebug` em um runner GitHub com JDK 17 e Gradle 8.9.

O APK de depuração é publicado como artifact chamado **POCO-MONOCHROME-debug-apk**. Ele é assinado com a chave de depuração temporária do ambiente de CI e serve para instalação/teste pessoal, não para publicação na Play Store.

Não compartilhe APKs de builds que não sejam deste repositório.
