
# Proyecto Integrador - Biblioteca

## Descripción

Sistema de biblioteca que permite consultar libros, buscar libros por ID, consultar autores con sus libros y registrar nuevos libros mediante un bot de Telegram.

Cuenta con un servicio auxiliar que calcula multas dependiendo de la sección del libro y los días de atraso.

## Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Security
- MySQL
- Maven
- Telegram
- Render
- GitHub
- Postman

## Servicios

- Servicio principal: https://integradorabiblioteca-production.up.railway.app
- Servicio auxiliar: https://multas-0lty.onrender.com
- Bot de Telegram: @BibliotecaJim_bot

## Endpoints del servicio principal

| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api/libros | Consultar todos los libros |
| GET | /api/libros/{id} | Buscar un libro |
| GET | /api/autores | Consultar autores |
| GET | /api/autores/{id}/libros | Consultar libros de un autor |
| POST | /api/libros | Registrar un libro |

## Servicio auxiliar

GET /api/multas/{seccion}/{dias}

Calcula la multa por día y la multa total de acuerdo con la sección y los días de atraso.

## Tarifas de multas

| Sección | Multa por día |
|---|---:|
| Juvenil | $20 |
| Romance | $30 |
| General | $10 |

## Credenciales de prueba de Basic Auth

- Usuario: biblioteca
- Contraseña: jimenitabot

Las peticiones GET son públicas. Las peticiones POST requieren autenticación mediante Basic Auth.

## Cómo ejecutar el bot

1. Descargar o clonar el repositorio.
2. Abrir la carpeta bot-telegram en Visual Studio Code.
3. Crear el archivo token.txt junto al pom.xml.
4. Colocar el token proporcionado por BotFather.
5. Crear el archivo credenciales.txt junto al pom.xml.
6. Colocar las credenciales de Basic Auth con el formato usuario:contraseña.
7. Verificar que el servicio principal esté ejecutándose.
8. Ejecutar la clase Main.java.
9. Buscar @BibliotecaJim_bot en Telegram.
10. Enviar el comando /start.

Los archivos token.txt y credenciales.txt no se incluyen en el repositorio por seguridad.

## Comandos del bot

| Comando | Descripción |
|---|---|
| /start | Mostrar el menú principal |
| listar | Consultar todos los libros |
| buscar 1 | Buscar un libro por ID |
| autores | Consultar autores con sus libros |
| agregar | Mostrar instrucciones para registrar un libro |

Ejemplo para registrar un libro:

agregar Heist;Juvenil;1

## Desarrollado por

Jimena Hernández Bautista

UTEZ - Desarrollo de Software
