# FitnessApp B

Aquesta aplicació mòbil de Fitness s'ha desenvolupat com a projecte conjunt per a les assignatures de Programació multimèdia i dispositius mòbils i Desenvolupament d'interfícies.

## AEA2 - Lazy Column

La pantalla d'entrenament mostra els exercicis en una `LazyColumn` i demana pàgines noves a mesura que la persona s'acosta al final de la llista. Les imatges GIF es carreguen amb Coil; si l'URL és buida o la càrrega falla, es mostra el recurs `exercise_placeholder`.

La demostració de llistat infinit, càrrega progressiva, imatges i imatge de reserva es troba a [docs/AAE2_LazyColumn_Demo.mp4](docs/AAE2_LazyColumn_Demo.mp4).

## Proves

Les proves cobreixen el càlcul de l'IMC, la integració amb `SharedPreferences` i la interacció de la pantalla de seguiment del pes amb el càlcul de l'IMC.

Des de Windows es poden compilar i executar les proves unitàries amb:

```powershell
.\gradlew.bat testDebugUnitTest
```

Les proves instrumentades s'executen en un dispositiu o emulador Android connectat:

```powershell
.\gradlew.bat connectedDebugAndroidTest
```

Per compilar les proves instrumentades sense executar-les en un dispositiu:

```powershell
.\gradlew.bat compileDebugAndroidTestKotlin
```

La memòria de l'activitat es troba a [docs/AA3_Testing_Android_Memoria.pdf](docs/AA3_Testing_Android_Memoria.pdf).
