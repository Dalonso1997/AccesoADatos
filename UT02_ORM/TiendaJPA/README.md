# TiendaJPA

Taller de Hibernate (JPA) con MySQL. Respuestas a P1-P15 en [RESPUESTAS.md](RESPUESTAS.md).

## Preparar un equipo nuevo
1. Crear la base de datos: `CREATE DATABASE tienda_orm;` (está en `sql/tienda_orm.sql`).
2. En `src/main/resources/META-INF/persistence.xml`, cambiar `CAMBIAR` por tu contraseña de MySQL. **No la subas al repo.**
3. Abrir el proyecto en NetBeans y hacer **Clean and Build** (necesita Internet la primera vez).

## Ejecutar (Shift+F6 sobre cada fichero, en este orden)
| Clase | Qué hace |
|---|---|
| `Parte1Insertar` | Guarda 3 productos |
| `Parte2Crud` | CRUD completo |
| `Reto2` | Buscar por nombre, contar, reponer stock |
| `Parte3Relaciones` | Productos y categorías |
| `Reto3` | `CategoriaDAO` y búsqueda por categoría |

`persistence.xml` está en `update`. Antes de la primera ejecución de `Parte3Relaciones`, ponlo en `create`, haz Clean and Build, ejecuta y vuelve a `update`.

`Categoria` ya incluye `cascade = CascadeType.PERSIST` (enunciado 3.3), por eso `Parte3Relaciones` no hace `persist` de cada producto.
