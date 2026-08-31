<h1 align="center">Food Rank Challenge</h1>

<p align="center">
  <b>App de bienestar nutricional para grupos pequeños:<br>
  subes lo que comes, el grupo lo puntúa y el ranking hace el resto.</b>
</p>

<p align="center">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-7F52FF?style=flat-square&logo=kotlin&logoColor=white">
  <img alt="Jetpack Compose" src="https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white">
  <img alt="Firebase" src="https://img.shields.io/badge/Firebase-FFCA28?style=flat-square&logo=firebase&logoColor=black">
  <img alt="Prototipo web" src="https://img.shields.io/badge/prototipo-HTML%20%2B%20JS-E34F26?style=flat-square&logo=html5&logoColor=white">
  <img alt="Licencia MIT" src="https://img.shields.io/badge/licencia-MIT-blue?style=flat-square">
</p>

---

## La idea

Comer mal casi nunca es un problema de información: es un problema de **inercia**. Sabes lo
que deberías comer y aun así abres la nevera y coges lo de siempre, porque nadie lo ve y no
pasa nada.

Food Rank Challenge le pone testigos. Cada comida se fotografía y **el resto del grupo la
puntúa**: pareja, familia, compañeros de piso, un grupo de amigos. Saber que alguien va a
puntuar el plato cambia la decisión *antes* de cocinarlo, que es justo donde se decide todo.

No es una red social. Está pensada para **grupos cerrados de 2 a 15 personas** con relación
real entre ellas. Diseñarla para desconocidos destruiría lo único que la hace funcionar: que
te importe lo que opine quien puntúa.

## Qué hay en este repositorio

| | |
|---|---|
| 🧭 **[Estrategia de producto](docs/01-estrategia-de-producto.md)** | Para quién es, qué problema resuelve, qué entra en el MVP y —sobre todo— **qué se deja fuera y por qué** |
| 🏗️ **[Arquitectura técnica](docs/02-arquitectura-tecnica.md)** | Stack, modelo de datos, estructura del proyecto, reglas de seguridad de Firestore, notificaciones y plan por sprints |
| 📱 **[Prototipo web](prototipo-web/)** | Prototipo funcional del flujo completo, en un solo HTML. Se abre con doble clic |

## El prototipo

Un HTML autocontenido, sin dependencias ni servidor: guarda en `localStorage`, así que basta
con abrir [`prototipo-web/index.html`](prototipo-web/index.html) en cualquier navegador para
recorrer el circuito entero —subir comida, puntuar la de otro, ver el ranking del día—.

<table>
  <tr>
    <td align="center"><b>Feed del grupo</b></td>
    <td align="center"><b>Subir comida</b></td>
    <td align="center"><b>Ranking del día</b></td>
  </tr>
  <tr>
    <td valign="top"><img src="docs/img/feed.png" alt="Feed con las comidas del grupo"></td>
    <td valign="top"><img src="docs/img/upload.png" alt="Pantalla de subir comida"></td>
    <td valign="top"><img src="docs/img/ranking.png" alt="Ranking diario del grupo"></td>
  </tr>
</table>

<details>
<summary><b>Entrada y perfil</b> (pulsa para ver)</summary>
<br>
<table>
  <tr>
    <td valign="top" width="50%"><img src="docs/img/login.png" alt="Pantalla de entrada"></td>
    <td valign="top" width="50%"><img src="docs/img/profile.png" alt="Perfil con estadísticas"></td>
  </tr>
</table>
</details>

## Cómo funciona

```mermaid
flowchart TD
    A["Subes la comida<br/>foto + tipo + comentario"] --> B["Queda pendiente<br/>para el resto del grupo"]
    B --> C["Cada miembro la puntúa<br/>sobre varios parámetros"]
    C --> D["Media de la comida"]
    D --> E["Ranking del día<br/>y de la semana"]
    E --> F["Perfil: histórico,<br/>media y mejor plato"]
    B -.->|"push"| G["Aviso: tienes<br/>comidas por puntuar"]
```

Dos reglas sostienen el diseño:

- **No puedes puntuarte a ti mismo.** Sin eso el ranking no vale nada.
- **Lo pendiente se ve.** Las comidas que el grupo aún no ha puntuado salen destacadas y
  generan aviso, porque un ranking a medio votar no dice nada.

## La app Android

La versión que está en uso es una app nativa. Stack real, tal y como está construida:

| Capa | Tecnología |
|---|---|
| Lenguaje y UI | Kotlin · Jetpack Compose · Material 3 |
| Arquitectura | MVVM + Clean Architecture en tres capas, repositorios e inyección con Hilt |
| Autenticación | Firebase Auth con Google Sign-In (Credential Manager) |
| Datos | Cloud Firestore, en tiempo real |
| Fotos | Firebase Storage, con compresión antes de subir |
| Avisos | Firebase Cloud Messaging + recordatorios locales con `AlarmManager` |
| Mínimo | Android 8.0 (API 26) |

> **Sobre el código fuente.** El proyecto Android **no está en este repositorio**: se perdió
> y solo se conserva la APK compilada. Lo que sí se conserva íntegro es el diseño —los dos
> documentos de `docs/` bastan para reconstruirlo— y el prototipo, que es la referencia
> funcional de todas las pantallas. Reconstruirlo sobre esa base es trabajo pendiente, no una
> incógnita.

## Decisiones de producto

Lo interesante del proyecto no es lo que hace, sino lo que se decidió **no** hacer:

| Decisión | Por qué |
|---|---|
| Grupos cerrados de 2 a 15 personas | Con desconocidos las puntuaciones dejan de importar. El valor está en la relación previa |
| El registro de síntomas sale del MVP | Subir un plato es social y divertido; anotar hinchazón o acné es privado. Mezclarlos en la misma pantalla estropea las dos cosas |
| Gamificación aplazada a la fase 2 | Medallas, rachas y logros añaden complejidad sin tocar el núcleo. Primero tiene que funcionar el circuito de subir, puntuar y comparar |
| Sin conteo de calorías | Existen veinte apps que lo hacen mejor y ninguna consigue que las uses tres meses seguidos |
| Fotos comprimidas antes de subir | El plan gratuito de Firebase Storage es finito y una foto de 4 MB por comida lo agota en semanas |

El detalle de cada una, con las alternativas descartadas, está en la
[estrategia de producto](docs/01-estrategia-de-producto.md).

## Licencia

[MIT](LICENSE) · Alejandro Valero Collante
