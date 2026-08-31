# 🍽️ FOOD RANK CHALLENGE — FASE 1: ESTRATEGIA DE PRODUCTO

> **Versión:** 1.0  
> **Fecha:** 14 de abril de 2026  
> **Rol activo:** Product Strategist Agent  
> **Estado:** Aprobado

---

## 1. REDEFINICIÓN PROFESIONAL DEL PRODUCTO

### 1.1 Reformulación de la idea

La idea original describe una app donde usuarios suben fotos de comidas y otros las puntúan. Sin embargo, al analizar el briefing completo, **la app es mucho más que eso**: es una plataforma de bienestar integral que combina nutrición social, seguimiento corporal y registro de síntomas.

**Reformulación propuesta:**

> **Food Rank Challenge** es una app Android de bienestar nutricional colaborativo, diseñada para pequeños grupos de personas (parejas, familias, amigos, compañeros de piso) que quieren mejorar sus hábitos alimenticios de forma divertida, medible y sostenida. La app combina la evaluación social de comidas con el seguimiento corporal y un registro de bienestar personal, todo envuelto en una experiencia gamificada que motiva sin presionar.

### 1.2 Problema real que resuelve

| Problema | Cómo lo resuelve la app |
|---|---|
| Comer mal por inercia, sin conciencia | La evaluación por otros obliga a prestar atención a lo que comes |
| Falta de motivación para mantener hábitos | La gamificación y los rankings crean compromiso recurrente |
| No saber si la alimentación afecta a tu cuerpo | El módulo de síntomas permite detectar patrones a medio plazo |
| Sentir que mejorar la dieta es un esfuerzo solitario | El componente social y colaborativo lo convierte en un juego compartido |
| No llevar un seguimiento corporal constante | El módulo de evolución corporal centraliza y visualiza el progreso |

### 1.3 Para qué tipo de usuarios tiene sentido

- **Parejas** que conviven y buscan mejorar juntos su alimentación.
- **Grupos de amigos** que disfrutan de retos y competiciones sanas.
- **Familias** con interés en crear conciencia alimentaria entre sus miembros.
- **Compañeros de piso** que comparten cocina y quieren motivarse mutuamente.
- **Pequeñas comunidades** de salud o nutrición (máximo 10-15 personas).

> **IMPORTANTE:** La app **no tiene sentido como red social masiva**. Su valor está en los grupos pequeños con relaciones reales. Diseñar para millones de usuarios desconocidos destruiría la propuesta de valor. El modelo correcto es **grupos cerrados y confianza mutua**.

### 1.4 Contradicciones, debilidades y riesgos detectados

| # | Problema detectado | Explicación | Solución recomendada |
|---|---|---|---|
| 1 | **Demasiados módulos para un MVP** | Evaluación + rankings + evolución corporal + síntomas + gamificación + notificaciones = demasiado para una v1 | Priorizar estrictamente. El MVP debe tener máximo 3 módulos core |
| 2 | **El módulo de síntomas no encaja con la mecánica social** | Subir comidas y puntuarlas es social y divertido. Registrar hinchazón o acné es privado y personal. Mezclar ambos en la misma experiencia puede crear fricción | Separar el módulo de síntomas como sección independiente, con acceso individual y privado |
| 3 | **Riesgo de que la evaluación genere conflicto** | Si alguien siempre puntúa bajo a otro, puede generar tensión en la pareja/grupo | Implementar sistema donde las puntuaciones individuales no se ven, solo las medias. Opcionalmente, mostrar solo la propia evolución |
| 4 | **Parámetros dinámicos complican el MVP** | Crear/editar/reordenar/activar/desactivar/asignar peso a parámetros es una funcionalidad de administración compleja | Para el MVP: parámetros fijos editables solo por un admin. La dinamización completa va a Fase 2 |
| 5 | **Correlaciones síntomas-alimentación** | El usuario espera "magia" (que la app le diga "el gluten te sienta mal"), pero eso requiere análisis estadístico avanzado o ML | En Fase 1 solo registrar datos. En Fase 2, visualizar timelines cruzadas. En Fase 3, analizar correlaciones |
| 6 | **Gestión de usuarios sin backend claro** | Con solo 2 usuarios iniciales, un sistema completo de auth es over-engineering. Pero hay que pensar en escalabilidad | Empezar con autenticación simple (Firebase Auth), perfiles locales, y preparar la estructura para grupos |
| 7 | **"Adecuación del plato" como parámetro** | No es claro qué mide. ¿Adecuación a qué? ¿A la hora del día? ¿Al objetivo nutricional? ¿A la dieta? | Renombrar a "Equilibrio del plato" (si se refiere a macronutrientes) o "Coherencia con el plan" (si hay objetivos). Definir claramente qué evalúa cada parámetro |

---

## 2. PROPUESTA DE VALOR PRINCIPAL

### 2.1 Propuesta de valor central

> **"Mejora lo que comes, jugando con quienes te importan."**

Food Rank Challenge transforma la mejora de hábitos alimenticios en un juego social entre personas cercanas. No es una app de dieta. No es un contador de calorías. Es una herramienta de motivación mutua donde ver, evaluar y comparar lo que comes se convierte en un hábito positivo que genera compromiso, conciencia y progreso sin la presión de los métodos de nutrición tradicionales.

### 2.2 Identidad del producto

La app es **una combinación de tres conceptos**, con un foco principal claro:

- 🥇 **FOCO PRINCIPAL (70%)** — App de evaluación social de comidas → Subir, puntuar, competir, mejorar
- 🥈 **COMPLEMENTO ESTRATÉGICO (20%)** — App de seguimiento corporal y bienestar → Peso, medidas, evolución
- 🥉 **DIFERENCIADOR A MEDIO PLAZO (10%)** — App de registro de síntomas y patrones → Notas, correlaciones, salud integral

### 2.3 Foco del MVP

> El MVP debe construirse alrededor de la **evaluación social de comidas**: subir → puntuar → rankear. Es la mecánica más atractiva, la que genera engagement inmediato y la que define la identidad del producto. Todo lo demás es valioso, pero secundario para v1.

---

## 3. OBJETIVOS DEL PRODUCTO

### 3.1 Objetivo principal

**Crear un hábito de conciencia alimentaria** a través de la evaluación mutua en un grupo pequeño, de forma divertida y sostenida en el tiempo.

### 3.2 Objetivos secundarios

| Objetivo | Horizonte |
|---|---|
| Generar competitividad sana que motive a comer mejor | Corto plazo (semana 1) |
| Crear un registro visual histórico de todas las comidas | Corto plazo (semana 1) |
| Permitir medir evolución objetiva en rankings y estadísticas | Medio plazo (mes 1) |
| Facilitar el seguimiento corporal como complemento | Medio plazo (mes 2) |
| Detectar patrones entre alimentación y bienestar personal | Largo plazo (mes 3+) |

### 3.3 Beneficios concretos para el usuario

- 🎯 **Accountability**: Saber que alguien verá y evaluará tu comida te motiva a esforzarte más.
- 📊 **Feedback objetivo**: No es tu opinión sobre tu dieta, es la de otros.
- 🏆 **Progreso visible**: Rankings y gráficas que muestran si vas a mejor o a peor.
- 😄 **Diversión**: La mecánica de puntuación y competición genera engagement natural.
- 🔍 **Autoconocimiento**: A medio plazo, entender cómo tu alimentación afecta tu cuerpo y bienestar.

---

## 4. TIPOS DE USUARIO Y CASOS DE USO

### 4.1 Perfiles de usuario iniciales

#### Perfil A: "El Competitivo" (Alex)
- Motivación principal: **ganar el ranking**, demostrar que come bien.
- Uso esperado: sube comidas con frecuencia, puntúa rápido, consulta rankings a menudo.
- Riesgo: si pierde interés en la competición, abandona la app.
- Retención: necesita variedad, retos y targets que le mantengan enganchado.

#### Perfil B: "La Consciente" (Lucía)
- Motivación principal: **mejorar su salud**, entender cómo le afecta lo que come.
- Uso esperado: registra comidas metódicamente, usa el módulo de síntomas, revisa su evolución corporal.
- Riesgo: si la parte social le resulta invasiva o estresante, abandonará.
- Retención: necesita que la experiencia se sienta cuidada, privada en lo personal y motivante sin presión.

#### Perfil C (futuro): "El Observador"
- Motivación: curiosidad, participar puntualmente sin ser el más activo.
- Uso esperado: puntúa comidas de otros, consulta rankings, sube fotos ocasionalmente.
- Riesgo: engagement esporádico y bajo. No debe diseñarse el producto para este perfil.

### 4.2 Casos de uso principales

| # | Caso de uso | Actor | Frecuencia esperada |
|---|---|---|---|
| CU-01 | Subir mi comida con foto y tipo | Cualquier usuario | 2-4 veces al día |
| CU-02 | Evaluar la comida de otro usuario | Cualquier usuario | 2-4 veces al día |
| CU-03 | Ver el ranking del día/semana/mes | Cualquier usuario | 1-2 veces al día |
| CU-04 | Consultar mi historial de comidas | Cualquier usuario | 1-3 veces por semana |
| CU-05 | Registrar mi peso/medidas | Cualquier usuario | 1-2 veces por semana |
| CU-06 | Anotar síntomas del día | Perfil B principalmente | 1 vez al día |
| CU-07 | Consultar estadísticas comparativas | Cualquier usuario | 1-2 veces por semana |
| CU-08 | Gestionar parámetros de evaluación | Admin/avanzado | Ocasional |
| CU-09 | Recibir recordatorio de evaluaciones pendientes | Pasivo (notificación) | Automático |
| CU-10 | Ver mi evolución corporal en gráfica | Cualquier usuario | 1 vez por semana |

---

## 5. ANÁLISIS CRÍTICO DEL ALCANCE

### 5.1 Lo que tiene sentido para el MVP ✅

| Funcionalidad | Justificación |
|---|---|
| Subir comida con foto + tipo + comentario | Es el core absoluto del producto |
| Evaluación por otros usuarios | Es la mecánica central que genera valor |
| Parámetros de evaluación (fijos en v1, 4 iniciales) | Necesarios para la puntuación, pero simplificados |
| Rankings básicos (diario, semanal) | Dan sentido a la evaluación, cierran el ciclo de feedback |
| Historial de comidas | Permite revisar y dar contexto |
| Perfil de usuario básico (nombre, foto) | Mínimo para identificar a cada persona |
| Notificaciones básicas | Imprescindible para el engagement |

### 5.2 Lo que es demasiado ambicioso para v1 ⚠️

| Funcionalidad | Por qué es demasiado para v1 |
|---|---|
| Parámetros totalmente dinámicos (CRUD completo + peso + orden + activar/desactivar) | Requiere un módulo de administración completo |
| Correlaciones síntomas ↔ alimentación | Requiere análisis de datos que no tiene sentido hasta acumular meses de registros |
| Estadísticas avanzadas y gráficas comparativas | Las gráficas elaboradas requieren librerías y esfuerzo de UI significativo |
| Gamificación completa (medallas, rachas, logros) | Añade complejidad sin aportar al core en las primeras semanas |

### 5.3 Lo que debería posponerse a Fase 2 📋

| Funcionalidad | Fase recomendada |
|---|---|
| Módulo de síntomas y notas de salud | Fase 2 temprana |
| Evolución corporal con gráficas | Fase 2 |
| Parámetros dinámicos completos | Fase 2 |
| Ranking mensual e histórico global | Fase 2 |
| Métricas avanzadas (por parámetro, comparativa) | Fase 2 |
| Gamificación selectiva | Fase 2/3 |
| Correlaciones y patrones | Fase 3 |

---

## 6. DEFINICIÓN DEL MVP REALISTA

### 6.1 MVP estricto y coherente

El MVP debe responder a **una sola pregunta**: *"¿Puedo subir mi comida, que otros la puntúen y ver quién come mejor?"*

### 6.2 Clasificación por prioridad

#### 🔴 IMPRESCINDIBLE para v1

| # | Funcionalidad | Detalle |
|---|---|---|
| 1 | Autenticación básica | Login simple (email/contraseña o Google Sign-In) |
| 2 | Perfil de usuario | Nombre + foto de perfil opcional |
| 3 | Subir comida | Foto + tipo (desayuno/comida/cena/picoteo) + comentario opcional |
| 4 | Feed de comidas | Ver las comidas subidas por todos los usuarios del grupo |
| 5 | Evaluar comida | Puntuar del 1 al 10 en 4 parámetros fijos. Sin autoevaluación. Sin repetir |
| 6 | Ranking básico | Ranking diario y semanal por puntuación media |
| 7 | Historial personal | Lista de mis comidas con sus puntuaciones recibidas |
| 8 | Notificaciones locales | "Tienes X comidas pendientes de evaluar" |

#### 🟡 RECOMENDABLE pero no imprescindible

| # | Funcionalidad | Detalle |
|---|---|---|
| 9 | Estadísticas básicas | Media personal, mejor plato, peor plato |
| 10 | Dashboard Home | Resumen visual del día |
| 11 | Notificaciones push | Requiere Firebase Cloud Messaging |
| 12 | Editar perfil | Cambiar nombre y foto |

#### 🟢 MEJOR DEJAR PARA DESPUÉS

| # | Funcionalidad | Fase |
|---|---|---|
| 13 | Registro de peso y medidas | Fase 2 |
| 14 | Gráficas de evolución corporal | Fase 2 |
| 15 | Módulo de síntomas y notas | Fase 2 |
| 16 | Parámetros dinámicos (CRUD completo) | Fase 2 |
| 17 | Rankings mensuales e históricos | Fase 2 |
| 18 | Estadísticas comparativas avanzadas | Fase 2 |
| 19 | Gamificación (medallas, rachas) | Fase 2/3 |
| 20 | Correlaciones síntomas-alimentación | Fase 3 |
| 21 | Objetivos corporales y metas | Fase 3 |
| 22 | Grupos múltiples | Fase 3 |

---

## 7. PRIORIZACIÓN FUNCIONAL

| Prioridad | Módulo | Justificación | Depende de |
|---|---|---|---|
| **P0** | Autenticación y perfiles | Sin usuarios no hay nada | — |
| **P0** | Subir comida | Es la acción core | Autenticación |
| **P0** | Feed de comidas | Sin visibilidad no hay evaluación | Subir comida |
| **P0** | Evaluar comida | Es la mecánica diferencial del producto | Feed |
| **P1** | Rankings (diario/semanal) | Cierran el ciclo: subir → puntuar → competir | Evaluación |
| **P1** | Notificaciones básicas | Sin recordatorios, el engagement cae la semana 2 | Evaluación |
| **P2** | Historial personal | Genera autoconocimiento | Subir comida |
| **P2** | Dashboard Home | Mejora la experiencia | Todos los anteriores |
| **P2** | Estadísticas básicas | Aporta profundidad | Rankings |
| **P3** | Evolución corporal | Valioso pero tangencial al core | Autenticación |
| **P3** | Módulo de síntomas | Muy valioso a medio plazo | Autenticación |
| **P3** | Parámetros dinámicos | Solo urgente con más grupos | Evaluación |
| **P4** | Gamificación | Solo si el engagement natural baja | Rankings, Estadísticas |
| **P5** | Correlaciones | Requiere volumen de datos | Síntomas + Comidas + Tiempo |

---

## 8. ENCAJE DEL MÓDULO DE SÍNTOMAS Y NOTAS

### 8.1 ¿Debe entrar en el MVP?

**No completo. Incluir versión ultra-simplificada** como "nota del día" en v1.

### 8.2 Propuesta de compromiso

Incluir una versión ultra-simplificada en el MVP:
- Un campo de texto libre asociado a la fecha.
- Un selector rápido de estado general (emoji: 😊😐😞😫🤢).
- Sin categorías de síntomas, sin análisis, sin correlaciones.

Esto permite empezar a registrar datos desde el día 1 con **cero fricción**.

### 8.3 Valor diferencial

Sin el módulo de síntomas: "Instagram de comida con puntuaciones" — divertido pero superficial.
Con el módulo de síntomas: "herramienta de autoconocimiento nutricional que detecta patrones entre lo que comes y cómo te sientes" — diferenciador real.

---

## 9. EXPERIENCIA DE USUARIO A NIVEL PRODUCTO

### 9.1 Principios UX

1. **🏎️ Velocidad ante todo**: Cada acción principal en menos de 30 segundos.
2. **🎮 Diversión primero, salud después**: Si no es divertido, nadie lo usará.
3. **🔒 Privacidad selectiva**: Evaluaciones sociales, síntomas y peso privados.
4. **📱 Mobile-first extremo**: Todo con una mano y en vertical.
5. **🧹 Menos es más**: Cada pantalla hace una cosa bien.
6. **💡 El valor se muestra, no se explica**: Sin necesidad de tutorial.

---

## 10. ESTRUCTURA FUNCIONAL DEL PRODUCTO

### Pantallas del MVP real (6 pantallas)

| # | Pantalla | Descripción |
|---|---|---|
| 1 | **Home / Feed** | Stream de comidas recientes + evaluaciones pendientes |
| 2 | **Subir Comida** | Foto + tipo + comentario → flujo lineal |
| 3 | **Evaluar Comida** | Sliders/puntuación de los 4 parámetros |
| 4 | **Ranking** | Tabs: Hoy / Esta Semana |
| 5 | **Mi Perfil** | Stats, historial, nota del día |
| 6 | **Configuración** | Ajustes básicos |

---

## 11. ROADMAP DE PRODUCTO

### Fase 1: MVP Real (4-6 semanas)
Auth + Perfiles + Comidas + Feed + Evaluación + Rankings + Notificaciones locales + Nota del día

### Fase 2: Ampliaciones (semanas 7-14)
Evolución corporal + Síntomas completo + Estadísticas + Rankings mensual/histórico + Parámetros dinámicos + Push notifications + Dashboard

### Fase 3: Evolución avanzada (semanas 15+)
Correlaciones + Patrones + Gamificación + Medidas adicionales + Objetivos + Multigrupo + Exportar datos

---

## 12. DECISIÓN RECOMENDADA DE MVP

**MVP — "FOOD RANK CHALLENGE v1.0"**

- 🎯 Propósito: Subir comidas, que otros las puntúen, y ver quién come mejor
- 👥 Usuarios: 2 iniciales (Alex, Lucía)
- 📱 Plataforma: Android
- ⏱️ Estimación: 4-6 semanas

**INCLUYE:** Login, Perfil básico, Subir comida, Feed, Evaluar (4 parámetros 1-10), Ranking diario/semanal, Historial, Notificaciones locales, Nota del día

**CRITERIO DE ÉXITO:** Alex y Lucía usan la app mínimo 1 vez al día durante 2 semanas consecutivas.
