# Código recuperado de la v19

El proyecto Android original se perdió. Lo que hay en [`v19-descompilada/`](v19-descompilada/)
es el código de la **v19** recuperado con [jadx](https://github.com/skylot/jadx) 1.5.6 a partir
de la APK compilada.

## Qué es y qué no es

**Es** una reconstrucción fiel de la estructura y de la lógica: se ven las 9 interfaces de
repositorio, los 38 modelos de dominio, los 14 módulos de pantalla y las 15 colecciones de
Firestore que usa la app. Sirve para entender cómo está hecha y para reconstruirla.

**No es** el código original ni compila tal cual. Es Java descompilado a partir de Kotlin, así
que aparecen artefactos del compilador: los `suspend` de las corrutinas salen como clases
`Continuation`, los nombres de métodos llevan sufijos de *value class* (`-gIAlu-s`,
`-0E7RQCE`), y las cadenas `@Metadata` son la firma de Kotlin serializada.

Se han omitido 119 ficheros sin valor de lectura: los que genera Hilt/Dagger (`*_Factory`,
`Dagger*`, `Hilt_*`), las lambdas sintéticas de Compose y los `ComposableSingletons`.

## Aviso: había una clave de API en el código

`data/repository/AiEvaluationRepositoryImpl.java` llevaba **la clave de la API de Gemini
escrita en el propio código**, y por tanto embebida en la APK. En esta copia se ha sustituido
por `CLAVE-RETIRADA-VER-LEEME`.

Que no esté aquí no la desactivaba: cualquiera que tuviera una APK de la v19 podía extraerla,
igual que se extrajo para escribir esto. Por eso el 31-08-2026 la clave se **revocó**: la que va
dentro de las APK ya no funciona, y la evaluación por IA de la v19 queda fuera de servicio. En
la reconstrucción, la clave debe llegar desde un backend propio o por Remote Config, nunca como
literal en el código.

## Cómo se regenera

```bash
jadx --no-res --no-debug-info --show-bad-code -d salida FoodRank-v19.apk
# el paquete de la app queda en salida/sources/com/foodrankchallenge
```

## Mapa rápido

| Carpeta | Qué contiene |
|---|---|
| `domain/model/` | Los 38 modelos: `Meal`, `Evaluation`, `SkinEntry`, `BowelMovementRecord`, `WellnessEntry`, `HealthWarning`… |
| `domain/repository/` | Las 9 interfaces de repositorio, que es el mejor sitio para empezar a leer |
| `data/repository/` | Implementaciones contra Firestore |
| `data/remote/` | Subida de imágenes y mensajería push |
| `data/notification/` | Recordatorios locales y avisos de comidas pendientes |
| `di/` | Módulos de Hilt |
| `ui/screens/` | 14 módulos de pantalla: `feed`, `upload`, `evaluate`, `rankings`, `wellness`, `skin`, `digestive`, `stats`, `parameters`, `history`, `profile`, `admin`, `auth`, `mealdetail` |
