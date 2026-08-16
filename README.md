# Cotidiana

App personal simple y minimalista: frase diaria de autores latinoamericanos, checklist, recordatorios, notas, gastos y racha de ahorro.

Este código ya está completo y listo para compilarse. Seguí esta guía para obtener el `.apk` en tu teléfono **sin instalar Android Studio**.

---

## Paso 1 — Crear tu cuenta de GitHub

1. Entrá a https://github.com/signup
2. Creá tu cuenta (correo, usuario, contraseña). Es gratis.
3. Confirmá tu correo cuando te lo pidan.

## Paso 2 — Crear un repositorio nuevo

1. Ya con sesión iniciada, andá a https://github.com/new
2. En "Repository name" escribí, por ejemplo, `cotidiana`
3. Dejalo en **Public** (o Private, cualquiera funciona)
4. NO marques ninguna casilla de "Add a README" (ya tenemos uno)
5. Hacé clic en **Create repository**

## Paso 3 — Subir el código (sin usar consola ni Git)

GitHub permite subir archivos directo desde el navegador:

1. En la página de tu repositorio recién creado, buscá el enlace que dice **"uploading an existing file"**
2. Arrastrá **todos** los archivos y carpetas de este proyecto (respetando la estructura de carpetas) a esa página
   - Importante: la carpeta `.github/workflows/build-apk.yml` también tiene que subirse — es la que hace la magia de compilar el APK
3. Bajá al final de la página, escribí un mensaje como "Primera versión" y hacé clic en **Commit changes**

> Consejo: si te resulta más fácil, podés comprimir el proyecto en un `.zip`, y luego usar la opción "Upload files" arrastrando el zip descomprimido (GitHub sube archivo por archivo, no acepta subir un `.zip` como tal — primero descomprimilo en tu computadora).

## Paso 4 — Ver cómo se compila el APK automáticamente

1. En tu repositorio, hacé clic en la pestaña **Actions** (arriba)
2. Vas a ver un flujo llamado **"Compilar APK"** ejecutándose automáticamente (empieza solo en cuanto subís el código)
3. Esperá unos 3-5 minutos a que termine (verás un ✔️ verde cuando esté listo)

## Paso 5 — Descargar el APK

1. Hacé clic sobre la ejecución que terminó con el ✔️ verde
2. Al final de esa página vas a ver la sección **Artifacts**
3. Descargá el archivo llamado **cotidiana-apk** (se baja como un `.zip` que contiene el `app-debug.apk` adentro)
4. Descomprimilo, vas a tener el archivo `app-debug.apk`

## Paso 6 — Instalar el APK en tu teléfono

1. Pasá el archivo `app-debug.apk` a tu teléfono (por correo, Drive, cable USB, etc.)
2. Abrilo desde el teléfono. Android te va a pedir permiso para "instalar apps de fuentes desconocidas" — aceptalo solo para este archivo
3. ¡Listo! Ya tenés Cotidiana instalada.

---

## Qué incluye esta primera versión

- **Inicio**: frase diaria de un autor latinoamericano (cambia cada 24h), resumen de tareas pendientes y progreso de tu meta de ahorro
- **Checklist**: lista de tareas editable (agregar, marcar, eliminar)
- **Notas**: notas con título, contenido y carpetas
- **Gastos**: registro de monto, categoría, fecha y nota
- **Más**: recordatorios con notificación programada, definición de tu meta de ahorro y registro de ahorros (la racha sube cada 5% de la meta alcanzada)

**Todavía no incluida** (la dejamos para la siguiente etapa, según lo que definimos): sincronización con Google Calendar y Gmail — eso requiere configurar credenciales en Google Cloud Console, lo vemos en el próximo paso.

Todos los datos se guardan **localmente en el teléfono** (base de datos Room), no se suben a ningún servidor.
