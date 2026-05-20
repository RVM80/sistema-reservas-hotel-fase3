# Sistema de Reservas de Hotel

Aplicación móvil Android desarrollada en Kotlin con Jetpack Compose para gestionar reservas de hotel.

## Funcionalidades

- Registro de usuarios con Firebase Authentication.
- Inicio y cierre de sesión.
- Creación de reservas.
- Consulta de reservas del usuario.
- Pantalla de detalle de reserva.
- Edición de reservas existentes.
- Eliminación/cancelación de reservas.
- Validación de campos.
- Validación de fechas.
- Persistencia remota en Firebase Firestore.

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Firebase Authentication
- Cloud Firestore
- MVVM
- Navigation Compose
- Retrofit preparado para consumo REST
- Gradle Kotlin DSL

## Arquitectura

El proyecto está organizado por paquetes:

- `data.model`: modelos de datos.
- `data.remote`: configuración Retrofit.
- `data.repository`: acceso a datos.
- `viewmodel`: lógica de negocio.
- `ui.screens`: pantallas Compose.
- `ui.navigation`: navegación de la app.

## Flujo de la aplicación

1. El usuario se registra o inicia sesión.
2. Accede al listado de sus reservas.
3. Puede crear una nueva reserva.
4. Puede consultar el detalle de una reserva.
5. Puede editar o eliminar una reserva.
6. Los datos se guardan en Firestore asociados al usuario autenticado.

## Validaciones implementadas

- Email y contraseña obligatorios.
- Contraseña mínima de 6 caracteres.
- Campos de reserva obligatorios.
- Número de huéspedes mayor que 0.
- Formato de fecha `dd/MM/yy`.
- La fecha de salida no puede ser anterior a la fecha de entrada.
- La fecha de entrada no puede ser anterior al día actual.

## Backend y persistencia

La autenticación se realiza mediante Firebase Authentication.

Las reservas se almacenan en Cloud Firestore, permitiendo operaciones CRUD reales sobre datos remotos.

## Pantallas principales

- Login / Registro
- Mis reservas
- Nueva reserva
- Detalle de reserva
- Editar reserva

## Cómo probar la aplicación

1. Registrar un nuevo usuario desde la pantalla de login.

o bien usar:

Email: prueba@test.com  
Contraseña: 123456

2. Crear, editar o eliminar reservas.
3. Verificar los cambios en Firebase Firestore.

## Autor

Proyecto realizado por Rubén para la Fase 2 del Proyecto Intermodular de DAM.