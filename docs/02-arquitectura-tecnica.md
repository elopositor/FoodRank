# 🏗️ FOOD RANK CHALLENGE — FASE 2: ARQUITECTURA TÉCNICA Y DISEÑO DEL SISTEMA

> **Versión:** 1.0  
> **Fecha:** 14 de abril de 2026  
> **Rol activo:** Software Architect Agent  
> **Prerrequisito:** Fase 1 (Product Strategy) — Aprobada  
> **Alcance:** Arquitectura técnica completa para el MVP definido en Fase 1

---

## ÍNDICE

1. [Decisiones Tecnológicas](#1-decisiones-tecnológicas)
2. [Stack Tecnológico Completo](#2-stack-tecnológico-completo)
3. [Arquitectura de la Aplicación](#3-arquitectura-de-la-aplicación)
4. [Modelo de Datos](#4-modelo-de-datos)
5. [Estructura del Proyecto Android](#5-estructura-del-proyecto-android)
6. [Diseño de Pantallas y Navegación](#6-diseño-de-pantallas-y-navegación)
7. [Lógica de Negocio por Módulo](#7-lógica-de-negocio-por-módulo)
8. [Gestión de Imágenes](#8-gestión-de-imágenes)
9. [Sistema de Notificaciones](#9-sistema-de-notificaciones)
10. [Seguridad y Reglas de Acceso](#10-seguridad-y-reglas-de-acceso)
11. [Plan de Implementación por Sprints](#11-plan-de-implementación-por-sprints)
12. [Decisiones Técnicas Críticas](#12-decisiones-técnicas-críticas)

---

## 1. DECISIONES TECNOLÓGICAS

### 1.1 ¿Por qué Kotlin + Jetpack Compose?

| Criterio | Decisión | Justificación |
|---|---|---|
| **Lenguaje** | Kotlin | Lenguaje oficial de Android, null-safety, coroutines nativas, conciso |
| **UI Framework** | Jetpack Compose | UI declarativa moderna, menos boilerplate que XML, mejor mantenibilidad |
| **Mínimo API** | API 26 (Android 8.0) | Cubre el 95%+ de dispositivos activos, permite usar APIs modernas |
| **Target API** | API 35 (Android 15) | Cumplimiento con requisitos de Google Play Store |

### 1.2 ¿Por qué Firebase como backend?

Para un MVP con 2 usuarios iniciales y potencial de crecimiento moderado, un Backend-as-a-Service es la decisión correcta:

| Alternativa | Pros | Contras | Decisión |
|---|---|---|---|
| **Firebase** | Sin servidor propio, auth integrada, real-time, storage incluido, free tier generoso | Vendor lock-in, consultas limitadas | ✅ **Elegido** |
| Backend propio (Spring/Node) | Control total, flexibilidad | Over-engineering para 2 usuarios, coste de hosting, mantenimiento | ❌ |
| Supabase | Open source, PostgreSQL | Menos integración nativa con Android, comunidad más pequeña | ❌ |
| SQLite local only | Sin servidor, offline | Sin sincronización entre usuarios, imposible el feed social | ❌ |

### 1.3 ¿Por qué MVVM + Clean Architecture?

| Patrón | Razón |
|---|---|
| **MVVM** | Patrón recomendado por Google para Android, separación clara UI/lógica |
| **Clean Architecture (simplificada)** | 3 capas (UI → Domain → Data) permiten testear, mantener y escalar |
| **Repository Pattern** | Abstrae la fuente de datos (Firebase hoy, API propia mañana) |
| **Use Cases** | Encapsulan lógica de negocio, reutilizables, testeables |

---

## 2. STACK TECNOLÓGICO COMPLETO

### 2.1 Core Android

| Componente | Tecnología | Versión |
|---|---|---|
| Lenguaje | Kotlin | 2.0+ |
| UI | Jetpack Compose + Material 3 | BOM latest |
| Navegación | Compose Navigation (type-safe) | 2.8+ |
| Gestión de estado | ViewModel + StateFlow | Jetpack |
| Inyección de dependencias | Hilt (Dagger) | 2.51+ |
| Asincronía | Kotlin Coroutines + Flow | 1.8+ |
| Imágenes | Coil (Compose) | 2.6+ |

### 2.2 Backend (Firebase)

| Servicio | Uso en la app |
|---|---|
| **Firebase Authentication** | Login email/password + Google Sign-In |
| **Cloud Firestore** | Base de datos principal (NoSQL, real-time) |
| **Firebase Storage** | Almacenamiento de fotos de comidas y perfil |
| **Firebase Cloud Messaging** | Notificaciones push (Fase 2, preparado en v1) |
| **Firebase Analytics** | Métricas de uso básicas |

### 2.3 Librerías complementarias

| Librería | Propósito |
|---|---|
| **Accompanist** | Permisos de cámara/galería en Compose |
| **Lottie Compose** | Animaciones para gamificación futura y UX premium |
| **MPAndroidChart** o **Vico** | Gráficas (rankings, estadísticas) — Fase 2 preparado |
| **Timber** | Logging estructurado |
| **DataStore** | Preferencias locales (settings, caché de sesión) |

### 2.4 Build & CI

| Herramienta | Uso |
|---|---|
| Gradle (Kotlin DSL) | Build system |
| Version Catalog (libs.versions.toml) | Gestión centralizada de dependencias |
| ProGuard / R8 | Minificación y ofuscación (release) |

---

## 3. ARQUITECTURA DE LA APLICACIÓN

### 3.1 Diagrama de capas

```
┌─────────────────────────────────────────────────────────────┐
│                      PRESENTATION LAYER                      │
│                                                              │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐    │
│  │  Screens │  │Composable│  │ ViewModels│  │  UI State│    │
│  │ (Compose)│  │Components│  │  (Hilt)  │  │  Classes │    │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘    │
│                                                              │
├──────────────────────────────────────────────────────────────┤
│                       DOMAIN LAYER                           │
│                                                              │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐                  │
│  │ Use Cases│  │  Models  │  │Repository│                   │
│  │          │  │ (Domain) │  │Interfaces│                   │
│  └──────────┘  └──────────┘  └──────────┘                  │
│                                                              │
├──────────────────────────────────────────────────────────────┤
│                        DATA LAYER                            │
│                                                              │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐    │
│  │Repository│  │ Firebase │  │  DTOs /  │  │  Local   │    │
│  │  Impls   │  │ Sources  │  │ Mappers  │  │DataStore │    │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘    │
│                                                              │
├──────────────────────────────────────────────────────────────┤
│                    EXTERNAL SERVICES                         │
│                                                              │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐    │
│  │ Firestore│  │ Firebase │  │ Firebase │  │  FCM     │    │
│  │          │  │  Auth    │  │ Storage  │  │(prepared)│    │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘    │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

### 3.2 Flujo de datos

```
Usuario → UI (Compose Screen)
           ↓ evento (click, submit)
         ViewModel
           ↓ llama
         UseCase (lógica de negocio)
           ↓ llama
         Repository (interfaz)
           ↓ implementa
         RepositoryImpl
           ↓ accede a
         Firebase (Firestore / Storage / Auth)
           ↓ responde
         RepositoryImpl (mapea DTO → Domain Model)
           ↓ devuelve Flow<>
         UseCase (aplica reglas)
           ↓ devuelve
         ViewModel (actualiza StateFlow)
           ↓ recompone
         UI (muestra nuevo estado)
```

---

## 4. MODELO DE DATOS

### 4.1 Diseño de Firestore (NoSQL)

Firestore organiza datos en colecciones y documentos. El diseño debe optimizar las lecturas más frecuentes.

#### Colección: `users`

```
users/{userId}
├── displayName: String
├── email: String
├── photoUrl: String? (URL en Firebase Storage)
├── createdAt: Timestamp
├── updatedAt: Timestamp
└── stats: Map
    ├── totalMeals: Number
    ├── totalRatingsGiven: Number
    ├── totalRatingsReceived: Number
    └── averageScore: Number
```

#### Colección: `meals`

```
meals/{mealId}
├── userId: String (referencia al autor)
├── userName: String (desnormalizado para evitar joins)
├── userPhotoUrl: String? (desnormalizado)
├── photoUrl: String (URL en Firebase Storage)
├── type: String ("breakfast" | "lunch" | "dinner" | "snack")
├── comment: String?
├── createdAt: Timestamp
├── date: String (formato "YYYY-MM-DD" para queries por día)
├── weekYear: String (formato "2026-W16" para queries por semana)
├── averageScore: Number? (calculado, actualizado al recibir ratings)
├── totalRatings: Number (número de evaluaciones recibidas)
├── ratedBy: Array<String> (userIds que ya han evaluado — control de duplicados)
└── parameterScores: Map (medias por parámetro)
    ├── quantity: Number?
    ├── quality: Number?
    ├── presentation: Number?
    └── balance: Number?
```

#### Colección: `ratings`

```
ratings/{ratingId}
├── mealId: String (referencia a la comida evaluada)
├── mealOwnerId: String (autor de la comida — para queries)
├── raterId: String (quien evalúa)
├── raterName: String (desnormalizado)
├── createdAt: Timestamp
├── date: String ("YYYY-MM-DD")
└── scores: Map
    ├── quantity: Number (1-10)
    ├── quality: Number (1-10)
    ├── presentation: Number (1-10)
    └── balance: Number (1-10)
```

#### Colección: `parameters`

```
parameters/{parameterId}
├── name: String
├── key: String (identificador único: "quantity", "quality", etc.)
├── description: String?
├── order: Number (posición en el formulario)
├── isActive: Boolean
├── minValue: Number (siempre 1)
├── maxValue: Number (siempre 10)
├── weight: Number (1.0 por defecto — peso relativo, Fase 2)
├── createdAt: Timestamp
└── updatedAt: Timestamp
```

#### Colección: `dailyNotes`

```
dailyNotes/{noteId}
├── userId: String
├── date: String ("YYYY-MM-DD")
├── mood: String ("great" | "good" | "neutral" | "bad" | "terrible")
├── note: String? (texto libre)
├── createdAt: Timestamp
└── updatedAt: Timestamp
```

### 4.2 Índices de Firestore necesarios

| Colección | Campos indexados | Tipo de query |
|---|---|---|
| `meals` | `date` DESC, `createdAt` DESC | Feed del día |
| `meals` | `userId`, `createdAt` DESC | Historial personal |
| `meals` | `weekYear`, `averageScore` DESC | Ranking semanal |
| `meals` | `date`, `averageScore` DESC | Ranking diario |
| `ratings` | `raterId`, `mealId` | Verificar si ya evaluó |
| `ratings` | `mealOwnerId`, `date` | Stats por usuario/día |
| `dailyNotes` | `userId`, `date` DESC | Notas del usuario |

### 4.3 Reglas de desnormalización

En Firestore (NoSQL), la desnormalización es necesaria para evitar múltiples lecturas:

| Dato desnormalizado | Dónde se copia | Por qué |
|---|---|---|
| `userName` | En `meals` y `ratings` | Evita leer `users/` para mostrar nombre en feed y evaluaciones |
| `userPhotoUrl` | En `meals` | Evita leer `users/` para mostrar avatar en feed |
| `averageScore` | En `meals` | Evita calcular media en cada lectura del ranking |
| `ratedBy` | En `meals` | Verificación rápida de si un usuario ya evaluó sin leer `ratings/` |

> **IMPORTANTE:** Cuando un usuario cambia su nombre o foto, debe actualizarse en todos los documentos `meals` donde aparezca. Para el MVP con 2 usuarios esto es asumible. Para escalar, usar Cloud Functions.

### 4.4 Preparación para Fase 2 (sin implementar ahora)

El modelo de datos ya contempla extensiones futuras:

| Módulo futuro | Colección preparada | Estado |
|---|---|---|
| Síntomas completo | `dailyNotes` → se extenderá con subcategorías | Solo `mood` + `note` en v1 |
| Evolución corporal | Nueva colección `bodyRecords` | No crear hasta Fase 2 |
| Gamificación | Nueva colección `achievements` | No crear hasta Fase 2/3 |
| Grupos | Campo `groupId` en `meals`, `users` | No implementar hasta Fase 3 |

---

## 5. ESTRUCTURA DEL PROYECTO ANDROID

### 5.1 Estructura de paquetes

```
com.foodrankchallenge/
│
├── FoodRankApp.kt                    # Application class (Hilt)
├── MainActivity.kt                   # Single Activity
│
├── di/                               # Inyección de dependencias
│   ├── AppModule.kt                  # Firebase instances, DataStore
│   └── RepositoryModule.kt           # Binds de repositorios
│
├── navigation/                       # Navegación
│   ├── NavGraph.kt                   # Grafo de navegación principal
│   ├── Screen.kt                     # Sealed class con rutas
│   └── BottomNavBar.kt               # Barra de navegación inferior
│
├── domain/                           # Capa de dominio
│   ├── model/                        # Modelos de dominio
│   │   ├── User.kt
│   │   ├── Meal.kt
│   │   ├── MealType.kt               # Enum: Breakfast, Lunch, Dinner, Snack
│   │   ├── Rating.kt
│   │   ├── Parameter.kt
│   │   ├── DailyNote.kt
│   │   ├── Mood.kt                   # Enum: Great, Good, Neutral, Bad, Terrible
│   │   └── RankingEntry.kt
│   │
│   ├── repository/                   # Interfaces de repositorio
│   │   ├── AuthRepository.kt
│   │   ├── UserRepository.kt
│   │   ├── MealRepository.kt
│   │   ├── RatingRepository.kt
│   │   ├── ParameterRepository.kt
│   │   └── DailyNoteRepository.kt
│   │
│   └── usecase/                      # Casos de uso
│       ├── auth/
│       │   ├── SignInUseCase.kt
│       │   ├── SignUpUseCase.kt
│       │   ├── SignOutUseCase.kt
│       │   └── GetCurrentUserUseCase.kt
│       ├── meal/
│       │   ├── UploadMealUseCase.kt
│       │   ├── GetFeedMealsUseCase.kt
│       │   ├── GetUserMealsUseCase.kt
│       │   └── GetPendingRatingsUseCase.kt
│       ├── rating/
│       │   ├── RateMealUseCase.kt
│       │   ├── HasUserRatedUseCase.kt
│       │   └── GetMealRatingsUseCase.kt
│       ├── ranking/
│       │   ├── GetDailyRankingUseCase.kt
│       │   └── GetWeeklyRankingUseCase.kt
│       └── note/
│           ├── SaveDailyNoteUseCase.kt
│           └── GetDailyNoteUseCase.kt
│
├── data/                             # Capa de datos
│   ├── dto/                          # Data Transfer Objects (Firestore)
│   │   ├── UserDto.kt
│   │   ├── MealDto.kt
│   │   ├── RatingDto.kt
│   │   ├── ParameterDto.kt
│   │   └── DailyNoteDto.kt
│   │
│   ├── mapper/                       # Mappers DTO ↔ Domain
│   │   ├── UserMapper.kt
│   │   ├── MealMapper.kt
│   │   ├── RatingMapper.kt
│   │   └── DailyNoteMapper.kt
│   │
│   └── repository/                   # Implementaciones
│       ├── AuthRepositoryImpl.kt
│       ├── UserRepositoryImpl.kt
│       ├── MealRepositoryImpl.kt
│       ├── RatingRepositoryImpl.kt
│       ├── ParameterRepositoryImpl.kt
│       └── DailyNoteRepositoryImpl.kt
│
├── ui/                               # Capa de presentación
│   ├── theme/                        # Material 3 Theme
│   │   ├── Color.kt
│   │   ├── Type.kt
│   │   ├── Shape.kt
│   │   └── Theme.kt
│   │
│   ├── components/                   # Componentes reutilizables
│   │   ├── MealCard.kt               # Tarjeta de comida en el feed
│   │   ├── RatingSlider.kt           # Slider de puntuación 1-10
│   │   ├── MealTypeChip.kt           # Chip selector de tipo de comida
│   │   ├── RankingItem.kt            # Fila del ranking
│   │   ├── MoodSelector.kt           # Selector de emoji de estado
│   │   ├── PhotoPicker.kt            # Componente cámara/galería
│   │   ├── ScoreDisplay.kt           # Visualización de puntuación
│   │   ├── LoadingOverlay.kt         # Estado de carga
│   │   ├── EmptyState.kt             # Estado vacío con ilustración
│   │   └── ErrorDialog.kt            # Diálogo de error reutilizable
│   │
│   ├── screens/                      # Pantallas
│   │   ├── auth/
│   │   │   ├── LoginScreen.kt
│   │   │   ├── RegisterScreen.kt
│   │   │   └── AuthViewModel.kt
│   │   │
│   │   ├── feed/
│   │   │   ├── FeedScreen.kt
│   │   │   └── FeedViewModel.kt
│   │   │
│   │   ├── upload/
│   │   │   ├── UploadMealScreen.kt
│   │   │   └── UploadMealViewModel.kt
│   │   │
│   │   ├── rate/
│   │   │   ├── RateMealScreen.kt
│   │   │   └── RateMealViewModel.kt
│   │   │
│   │   ├── ranking/
│   │   │   ├── RankingScreen.kt
│   │   │   └── RankingViewModel.kt
│   │   │
│   │   ├── profile/
│   │   │   ├── ProfileScreen.kt
│   │   │   └── ProfileViewModel.kt
│   │   │
│   │   └── settings/
│   │       ├── SettingsScreen.kt
│   │       └── SettingsViewModel.kt
│   │
│   └── util/                         # Utilidades UI
│       ├── DateFormatter.kt
│       └── ScoreFormatter.kt
│
└── util/                             # Utilidades generales
    ├── Constants.kt
    ├── Resource.kt                   # Sealed class: Success/Error/Loading
    └── Extensions.kt
```

### 5.2 Archivos de configuración

```
app/
├── build.gradle.kts                  # Configuración del módulo app
├── google-services.json              # Config de Firebase (no commitear)
├── proguard-rules.pro                # Reglas de ofuscación
│
gradle/
├── libs.versions.toml                # Version Catalog centralizado
└── wrapper/
    └── gradle-wrapper.properties
│
build.gradle.kts                      # Configuración raíz
settings.gradle.kts                   # Settings del proyecto
```

---

## 6. DISEÑO DE PANTALLAS Y NAVEGACIÓN

### 6.1 Grafo de navegación

```
                    ┌─────────────┐
                    │   SPLASH    │
                    │  (auto-login│
                    │   check)    │
                    └──────┬──────┘
                           │
              ┌────────────┴────────────┐
              ▼                         ▼
     ┌─────────────┐          ┌─────────────┐
     │    LOGIN     │          │             │
     │              │◄────────▶│  REGISTER   │
     └──────┬──────┘          └─────────────┘
            │
            ▼
  ┌──────────────────────────────────────────────┐
  │              MAIN (Bottom Nav)                │
  │                                               │
  │  ┌─────┐  ┌─────┐  ┌─────┐  ┌─────┐         │
  │  │Feed │  │ + 📷│  │Rank │  │ 👤  │         │
  │  │Home │  │Upload│  │     │  │Prof.│         │
  │  └──┬──┘  └──┬──┘  └─────┘  └──┬──┘         │
  │     │        │                   │            │
  │     ▼        │                   ▼            │
  │ ┌───────┐    │            ┌──────────┐        │
  │ │ Rate  │    │            │ Settings │        │
  │ │ Meal  │    │            └──────────┘        │
  │ └───────┘    │                                │
  │              │                                │
  └──────────────────────────────────────────────┘
```

### 6.2 Bottom Navigation

| Posición | Icono | Label | Pantalla |
|---|---|---|---|
| 1 | 🏠 | Home | Feed con comidas del grupo |
| 2 | ➕ | Subir | Upload de comida (acción principal, destacada) |
| 3 | 🏆 | Ranking | Rankings diario/semanal |
| 4 | 👤 | Perfil | Mi perfil, historial, nota del día |

### 6.3 Detalle de cada pantalla

#### 📱 Feed / Home Screen

```
┌────────────────────────────┐
│  Food Rank Challenge   ⚙️  │  ← TopBar con nombre + settings
├────────────────────────────┤
│ ⚠️ 2 comidas pendientes    │  ← Banner de pendientes (si hay)
│    de evaluar → VER        │
├────────────────────────────┤
│ ┌────────────────────────┐ │
│ │ 👤 Lucía    12:35    │ │  ← Tarjeta de comida
│ │ 🍽️ Comida              │ │
│ │ ┌────────────────────┐ │ │
│ │ │                    │ │ │
│ │ │    📷 FOTO         │ │ │
│ │ │                    │ │ │
│ │ └────────────────────┘ │ │
│ │ "Pollo al horno con    │ │
│ │  verduras asadas"      │ │
│ │ ⭐ 8.2  (1 evaluación) │ │
│ │ [EVALUAR]              │ │  ← Botón si no has evaluado
│ └────────────────────────┘ │
│                            │
│ ┌────────────────────────┐ │
│ │ 👤 Alex       08:15    │ │
│ │ 🥣 Desayuno            │ │
│ │ ┌────────────────────┐ │ │
│ │ │    📷 FOTO         │ │ │
│ │ └────────────────────┘ │ │
│ │ ⭐ 7.5  ✅ Ya evaluada │ │
│ └────────────────────────┘ │
│                            │
├────────────────────────────┤
│  🏠    ➕     🏆     👤   │  ← Bottom Nav
└────────────────────────────┘
```

#### 📷 Upload Meal Screen

```
┌────────────────────────────┐
│  ← Subir Comida            │
├────────────────────────────┤
│                            │
│  ┌────────────────────────┐│
│  │                        ││
│  │    📷 Toca para        ││
│  │    hacer foto o        ││
│  │    elegir de galería   ││
│  │                        ││
│  └────────────────────────┘│
│                            │
│  Tipo de comida:           │
│  ┌──────┐┌──────┐┌──────┐ │
│  │🥣Des.││🍽️Com.││🌙Cena│ │
│  └──────┘└──────┘└──────┘ │
│  ┌──────┐                  │
│  │🍿Pic.│                  │
│  └──────┘                  │
│                            │
│  Comentario (opcional):    │
│  ┌────────────────────────┐│
│  │                        ││
│  │                        ││
│  └────────────────────────┘│
│                            │
│  ┌────────────────────────┐│
│  │    📤 SUBIR COMIDA     ││
│  └────────────────────────┘│
│                            │
└────────────────────────────┘
```

#### ⭐ Rate Meal Screen

```
┌────────────────────────────┐
│  ← Evaluar Comida          │
├────────────────────────────┤
│                            │
│  👤 Lucía — Comida       │
│  ┌────────────────────────┐│
│  │    📷 FOTO             ││
│  └────────────────────────┘│
│  "Pollo al horno..."      │
│                            │
│  ─────────────────────────  │
│                            │
│  Cantidad          7 / 10  │
│  ○─────────────●────────○  │
│                            │
│  Calidad nutritiva 8 / 10  │
│  ○──────────────●───────○  │
│                            │
│  Presentación      6 / 10  │
│  ○────────────●─────────○  │
│                            │
│  Equilibrio        8 / 10  │
│  ○──────────────●───────○  │
│                            │
│  Media: 7.3                │
│                            │
│  ┌────────────────────────┐│
│  │   ✅ ENVIAR EVALUACIÓN ││
│  └────────────────────────┘│
│                            │
└────────────────────────────┘
```

#### 🏆 Ranking Screen

```
┌────────────────────────────┐
│  Rankings                  │
├────────────────────────────┤
│  ┌──────────┬──────────┐   │
│  │   HOY    │ SEMANA   │   │  ← Tabs
│  └──────────┴──────────┘   │
│                            │
│  📅 Lunes 14 de abril      │
│                            │
│  🥇 1. Lucía             │
│     ⭐ 8.4  (3 comidas)    │
│     Mejor: Comida (9.1)    │
│                            │
│  🥈 2. Alex                │
│     ⭐ 7.2  (3 comidas)    │
│     Mejor: Cena (8.0)      │
│                            │
│  ─────────────────────────  │
│                            │
│  🍽️ Top del día:           │
│  ┌────────────────────────┐│
│  │ 👤 Lucía — Comida    ││
│  │ ⭐ 9.1                 ││
│  │ "Salmón con quinoa..." ││
│  └────────────────────────┘│
│                            │
├────────────────────────────┤
│  🏠    ➕     🏆     👤   │
└────────────────────────────┘
```

#### 👤 Profile Screen

```
┌────────────────────────────┐
│  Mi Perfil             ✏️  │
├────────────────────────────┤
│                            │
│        ┌──────┐            │
│        │ 👤📷 │            │
│        └──────┘            │
│         Alex               │
│   Miembro desde abr 2026   │
│                            │
│  ┌──────┬──────┬──────┐    │
│  │  32  │ 8.1  │  28  │    │
│  │comid.│media │eval. │    │
│  └──────┴──────┴──────┘    │
│                            │
│  ── Nota del día ────────  │
│  ┌────────────────────────┐│
│  │ 😊 ¿Cómo te sientes?  ││
│  │ "Hoy me siento bien,  ││
│  │  sin hinchazón"        ││
│  └────────────────────────┘│
│                            │
│  ── Historial ───────────  │
│  ┌────────────────────────┐│
│  │ 📷 Comida    ⭐ 8.5    ││
│  │ 📷 Desayuno  ⭐ 7.2    ││
│  │ 📷 Cena      ⭐ 9.0    ││
│  │        ver todo →       ││
│  └────────────────────────┘│
│                            │
├────────────────────────────┤
│  🏠    ➕     🏆     👤   │
└────────────────────────────┘
```

---

## 7. LÓGICA DE NEGOCIO POR MÓDULO

### 7.1 Módulo: Subir Comida

| Regla | Detalle |
|---|---|
| Foto obligatoria | No se puede subir sin imagen |
| Tipo obligatorio | Uno de: breakfast, lunch, dinner, snack |
| Comentario opcional | Máximo 280 caracteres |
| Compresión de imagen | Redimensionar a max 1024px de ancho, calidad 80% JPEG |
| Almacenamiento | Firebase Storage: `meals/{userId}/{mealId}.jpg` |
| Timestamp | Usar timestamp del servidor, no del dispositivo |
| Límite por tipo/día | Sin límite en MVP (un usuario puede subir 2 desayunos) |

### 7.2 Módulo: Evaluación

| Regla | Detalle |
|---|---|
| No autoevaluación | `rating.raterId != meal.userId` — Validar en cliente y en Firestore Rules |
| No duplicados | Verificar que `userId` no está en `meal.ratedBy` antes de mostrar botón |
| Escala fija | 1 a 10, valores enteros |
| Parámetros fijos v1 | 4 parámetros: cantidad, calidad, presentación, equilibrio |
| Cálculo de media | Al guardar rating: recalcular `meal.averageScore` como media de todos los ratings |
| Actualizar meal | Usar transacción de Firestore para actualizar `averageScore`, `totalRatings` y `ratedBy` atómicamente |

**Fórmula de puntuación media de una comida:**

```
averageScore = Σ (media de los 4 parámetros de cada evaluador) / número de evaluadores

Para cada evaluador:
  score_evaluador = (cantidad + calidad + presentación + equilibrio) / 4

averageScore = Σ score_evaluador / totalRatings
```

### 7.3 Módulo: Rankings

| Ranking | Query Firestore | Cálculo |
|---|---|---|
| **Diario** | `meals` WHERE `date` == hoy, GROUP BY `userId` | Media de `averageScore` de todas las comidas del usuario ese día |
| **Semanal** | `meals` WHERE `weekYear` == semana actual, GROUP BY `userId` | Media de `averageScore` de todas las comidas del usuario esa semana |
| **Top del día** | `meals` WHERE `date` == hoy, ORDER BY `averageScore` DESC, LIMIT 1 | La comida con mayor media del día |

> **Nota técnica:** Firestore no soporta GROUP BY nativamente. Los rankings se calcularán en el cliente recuperando las comidas del período y agrupando en el UseCase. Para el MVP con 2 usuarios y ~8 comidas/día, esto es eficiente. Para escalar, se usarían Cloud Functions que pre-calculen rankings.

### 7.4 Módulo: Nota del día

| Regla | Detalle |
|---|---|
| Una nota por día por usuario | Si ya existe, se actualiza (upsert) |
| Mood obligatorio | Debe seleccionarse un emoji de estado |
| Texto opcional | Máximo 500 caracteres |
| Privacidad | Solo visible por el propio usuario |
| Editable | Se puede modificar la nota del día actual en cualquier momento |

### 7.5 Módulo: Notificaciones (locales en v1)

| Notificación | Trigger | Frecuencia |
|---|---|---|
| Comidas pendientes | Al abrir la app, si hay comidas sin evaluar | Cada vez que se abre la app |
| Recordatorio diario | WorkManager programado | 1 vez al día (configurable: 20:00h por defecto) |
| Nueva comida subida | En Fase 2 (requiere FCM) | — |

---

## 8. GESTIÓN DE IMÁGENES

### 8.1 Flujo de subida de fotos

```
1. Usuario selecciona: cámara 📷 o galería 🖼️
2. App captura/selecciona imagen
3. Compresión local:
   - Redimensionar a max 1024px de ancho (mantener ratio)
   - Calidad JPEG: 80%
   - Resultado: ~100-300KB por imagen
4. Mostrar preview al usuario
5. Al confirmar subida:
   a. Subir imagen a Firebase Storage
   b. Obtener URL de descarga
   c. Crear documento en Firestore con la URL
6. Mostrar en feed usando Coil (con caché)
```

### 8.2 Estructura en Firebase Storage

```
storage/
├── users/
│   ├── {userId}/
│   │   └── profile.jpg           # Foto de perfil
│
├── meals/
│   ├── {userId}/
│   │   ├── {mealId}.jpg          # Foto de comida
│   │   ├── {mealId}_thumb.jpg    # Thumbnail (Fase 2)
```

### 8.3 Optimización

| Estrategia | Implementación |
|---|---|
| Caché local | Coil cachea automáticamente imágenes descargadas |
| Compresión previa a subida | Bitmap.compress() con calidad 80% |
| Lazy loading | Feed usa LazyColumn de Compose, solo carga imágenes visibles |
| Placeholder | Mostrar shimmer/skeleton mientras carga la imagen |

---

## 9. SISTEMA DE NOTIFICACIONES

### 9.1 MVP: Notificaciones locales con WorkManager

```
┌─────────────────────────────────────────────────────┐
│                 WorkManager                          │
│                                                      │
│  ┌──────────────────────┐                            │
│  │ DailyReminderWorker  │  → Cada día a las 20:00h  │
│  │                      │  → "¿Has subido tu cena?" │
│  └──────────────────────┘                            │
│                                                      │
│  ┌──────────────────────┐                            │
│  │ PendingRatingsWorker │  → Cada 4 horas            │
│  │                      │  → "Tienes X pendientes"  │
│  └──────────────────────┘                            │
│                                                      │
└─────────────────────────────────────────────────────┘
```

### 9.2 Fase 2: Notificaciones push con FCM

Preparar la infraestructura desde v1 (registrar token FCM), pero no activar hasta Fase 2:
- "Lucía ha subido una nueva cena"
- "Tu comida ha recibido una nueva evaluación"

---

## 10. SEGURIDAD Y REGLAS DE ACCESO

### 10.1 Firestore Security Rules

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {

    // Usuarios: solo el propio usuario puede escribir su perfil
    match /users/{userId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == userId;
    }

    // Comidas: cualquier autenticado puede leer, solo el autor puede crear
    match /meals/{mealId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null
                    && request.resource.data.userId == request.auth.uid;
      allow update: if request.auth != null;  // Para actualizar averageScore
      allow delete: if false;  // No se pueden borrar comidas en v1
    }

    // Ratings: cualquier autenticado puede leer y crear
    match /ratings/{ratingId} {
      allow read: if request.auth != null;
      allow create: if request.auth != null
                    && request.resource.data.raterId == request.auth.uid
                    && request.resource.data.mealOwnerId != request.auth.uid;
      allow update, delete: if false;  // Las evaluaciones son inmutables
    }

    // Parámetros: solo lectura para todos
    match /parameters/{parameterId} {
      allow read: if request.auth != null;
      allow write: if false;  // Solo admin (consola Firebase) en v1
    }

    // Notas diarias: solo el propio usuario
    match /dailyNotes/{noteId} {
      allow read, write: if request.auth != null
                         && resource.data.userId == request.auth.uid;
      allow create: if request.auth != null
                    && request.resource.data.userId == request.auth.uid;
    }
  }
}
```

### 10.2 Firebase Storage Rules

```javascript
rules_version = '2';
service firebase.storage {
  match /b/{bucket}/o {
    // Fotos de perfil: solo el propio usuario
    match /users/{userId}/profile.jpg {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == userId
                   && request.resource.size < 5 * 1024 * 1024  // Max 5MB
                   && request.resource.contentType.matches('image/.*');
    }

    // Fotos de comidas: solo el autor puede subir, todos pueden leer
    match /meals/{userId}/{mealId} {
      allow read: if request.auth != null;
      allow write: if request.auth != null && request.auth.uid == userId
                   && request.resource.size < 10 * 1024 * 1024  // Max 10MB
                   && request.resource.contentType.matches('image/.*');
    }
  }
}
```

---

## 11. PLAN DE IMPLEMENTACIÓN POR SPRINTS

### Sprint 0: Setup (2-3 días)

| Tarea | Detalle |
|---|---|
| Crear proyecto Android con Compose | Template Empty Compose Activity |
| Configurar Gradle con Version Catalog | libs.versions.toml con todas las dependencias |
| Configurar Firebase | Crear proyecto, descargar google-services.json |
| Configurar Hilt | Application class, módulos DI |
| Configurar tema Material 3 | Colores, tipografía, shapes |
| Crear estructura de paquetes | Según sección 5.1 |
| Configurar navegación básica | NavGraph + Bottom Nav Bar |
| Configurar Firestore rules | Según sección 10.1 |

### Sprint 1: Autenticación y Perfiles (3-4 días)

| Tarea | Detalle |
|---|---|
| Pantalla de Login | Email + contraseña, botón Google Sign-In |
| Pantalla de Registro | Nombre + email + contraseña |
| AuthRepository + AuthViewModel | Firebase Auth integration |
| Creación automática de perfil | Al registrarse, crear doc en `users/` |
| Persistencia de sesión | Auto-login si hay sesión activa |
| Splash screen | Check de auth y redirección |

### Sprint 2: Subir Comida (3-4 días)

| Tarea | Detalle |
|---|---|
| PhotoPicker component | Cámara + galería con permisos |
| Compresión de imagen | Redimensionar y comprimir antes de subir |
| Upload a Firebase Storage | Con indicador de progreso |
| Formulario de comida | Tipo (chips) + comentario |
| MealRepository + UploadMealUseCase | Crear doc en Firestore con URL de imagen |
| UploadMealViewModel + Screen | UI completa con validación |

### Sprint 3: Feed y Evaluación (4-5 días)

| Tarea | Detalle |
|---|---|
| FeedScreen | LazyColumn con MealCards, listener real-time |
| MealCard component | Foto + avatar + nombre + tipo + comentario + score |
| Indicador de pendientes | Banner "X comidas pendientes" |
| RateMealScreen | 4 sliders + preview de comida + botón enviar |
| RatingRepository | Crear rating + actualizar meal (transacción) |
| Control de duplicados | Verificar ratedBy antes de mostrar opción |
| Control de autoevaluación | Ocultar botón si es comida propia |

### Sprint 4: Rankings (2-3 días)

| Tarea | Detalle |
|---|---|
| RankingScreen | Tabs (Hoy / Semana) + lista ordenada |
| RankingItem component | Posición + avatar + nombre + score + mejor plato |
| GetDailyRankingUseCase | Query + agrupación + ordenación |
| GetWeeklyRankingUseCase | Query por weekYear + agrupación |
| Top del día | Destacar la comida mejor puntuada |

### Sprint 5: Perfil, Historial y Nota del día (3-4 días)

| Tarea | Detalle |
|---|---|
| ProfileScreen | Foto + nombre + stats + historial + nota |
| Historial de comidas | Lista personal con puntuaciones |
| MoodSelector component | 5 emojis seleccionables |
| Nota del día | Campo de texto + mood + guardar/actualizar |
| Stats básicas | Total comidas, media, evaluaciones dadas |

### Sprint 6: Notificaciones y Polish (3-4 días)

| Tarea | Detalle |
|---|---|
| WorkManager setup | DailyReminderWorker + PendingRatingsWorker |
| SettingsScreen | Toggle notificaciones + hora de recordatorio |
| Animaciones y transiciones | Enter/exit transitions, shimmer loading |
| Estados vacíos | Ilustraciones cuando no hay datos |
| Manejo de errores | Errores de red, permisos, etc. |
| Testing manual | Flujo completo con 2 usuarios reales |

### Resumen de timeline

| Sprint | Duración | Acumulado |
|---|---|---|
| Sprint 0: Setup | 2-3 días | 3 días |
| Sprint 1: Auth | 3-4 días | 7 días |
| Sprint 2: Upload | 3-4 días | 11 días |
| Sprint 3: Feed + Eval | 4-5 días | 16 días |
| Sprint 4: Rankings | 2-3 días | 19 días |
| Sprint 5: Perfil | 3-4 días | 23 días |
| Sprint 6: Polish | 3-4 días | 27 días |
| **TOTAL** | **~4-5 semanas** | **~27 días laborables** |

---

## 12. DECISIONES TÉCNICAS CRÍTICAS

### 12.1 Resumen de decisiones tomadas

| Decisión | Opción elegida | Alternativa descartada | Razón |
|---|---|---|---|
| Lenguaje | Kotlin | Java | Oficial, moderno, null-safe |
| UI | Jetpack Compose | XML + View Binding | Declarativo, menos código, futuro de Android |
| Backend | Firebase | Backend propio | Sin servidor que mantener, ideal para MVP |
| Base de datos | Cloud Firestore | Realtime Database | Queries más potentes, mejor escalabilidad |
| Auth | Firebase Auth | Custom auth | Integración nativa, Google Sign-In out-of-box |
| Imágenes | Coil | Glide/Picasso | Nativo de Kotlin, soporte Compose first-class |
| DI | Hilt | Koin / Manual | Oficial de Google, compile-time safety |
| Arquitectura | MVVM + Clean (simplificada) | MVI / MVP | Recomendado por Google, buen balance complejidad/beneficio |
| Notificaciones v1 | WorkManager (locales) | FCM desde v1 | Menor complejidad, sin servidor para envío |
| Parámetros v1 | 4 fijos (seed en Firestore) | CRUD completo | Reducir scope del MVP drásticamente |

### 12.2 Riesgos técnicos identificados

| Riesgo | Probabilidad | Impacto | Mitigación |
|---|---|---|---|
| Firestore free tier insuficiente | Baja (2 usuarios) | Bajo | Monitizar uso, optimizar queries |
| Imágenes pesan demasiado | Media | Medio | Compresión agresiva, limits en Storage Rules |
| Conflictos en transacciones Firestore | Baja | Medio | Retry automático de Firestore + UI de error |
| Permisos de cámara rechazados | Media | Alto | Flujo alternativo solo galería + explicación clara |
| Pérdida de conectividad | Media | Medio | Firestore offline persistence (habilitado por defecto) |

### 12.3 Lo que NO se implementa en esta fase técnica

Para mantener claridad, esto queda explícitamente fuera:

- ❌ Cloud Functions
- ❌ Firebase Cloud Messaging (push remoto)
- ❌ Gráficas (MPAndroidChart / Vico)
- ❌ CRUD de parámetros
- ❌ Módulo de síntomas con categorías
- ❌ Evolución corporal
- ❌ Gamificación
- ❌ Tests automatizados (se harán en sprint de QA post-MVP)
- ❌ CI/CD pipeline

---

## RESUMEN EJECUTIVO

| Aspecto | Decisión |
|---|---|
| **Stack** | Kotlin + Jetpack Compose + Firebase (Auth + Firestore + Storage) |
| **Arquitectura** | MVVM + Clean Architecture simplificada (3 capas) |
| **Base de datos** | Cloud Firestore (NoSQL) con datos desnormalizados |
| **Pantallas MVP** | 6 pantallas + auth (Login/Register) |
| **Sprints** | 7 sprints (0-6), ~27 días laborables |
| **Modelo de datos** | 5 colecciones: users, meals, ratings, parameters, dailyNotes |
| **Imágenes** | Firebase Storage + Coil con compresión local |
| **Notificaciones** | WorkManager (locales) en v1, FCM preparado para v2 |

> **Siguiente paso:** Aprobación de esta arquitectura para proceder con la implementación (Sprint 0: Setup del proyecto).
