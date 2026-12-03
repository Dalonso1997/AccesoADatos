# Taller Hibernate (JPA): respuestas

## Parte 1
**P1.** `Long` → `bigint` (con `auto_increment`), `String` con length 100 → `varchar(100)`, `BigDecimal(10,2)` → `decimal(10,2)`, `int` → `integer`, `LocalDate` → `date`. `stock` es `not null` porque un `int` primitivo no puede valer null; `precio` es un objeto (`BigDecimal`) y sí puede.

**P2.** Antes de `persist` el objeto es nuevo y no existe en la base de datos. El valor lo genera MySQL (`AUTO_INCREMENT`) al insertar, e Hibernate lo recupera y lo asigna al objeto.

**P3.** Con JDBC habría que crear la tabla, abrir la conexión, escribir el `INSERT`, asignar cada `?` del `PreparedStatement`, ejecutarlo y leer las claves generadas. Hibernate genera el SQL, mapea los atributos a columnas y recupera el id.

**P4.** `create` borra las tablas y las vuelve a crear en cada arranque: tras repetir la ejecución sigue habiendo 3 productos. `update` conserva los datos y solo ajusta el esquema: tras dos ejecuciones más hay 9. Se repiten porque cada ejecución crea objetos nuevos sin id, y cada `persist` inserta una fila.

**P5.** No: `create` borraría los datos de los clientes. En producción pondría `validate` o `none`.

## Parte 2
**P6.** El objeto devuelto por `find` está gestionado. Al hacer `commit`, Hibernate detecta que ha cambiado (*dirty checking*) y lanza el `update`.

**P7.** `p` está separado porque su `EntityManager` está cerrado, así que `setStock(0)` solo cambia la memoria. `merge()` copia su estado en un objeto gestionado, y el `commit` lo guarda.

**P8.** `buscarPorId(999L)` devuelve `null` y `eliminar(999L)` devuelve `false`. No hay error.

**P9.** `persist` asigna el id al mismo objeto que recibe, y `temporal` es una referencia a ese objeto.

**P10.** Con `FROM productos` sale `UnknownEntityException: Could not resolve root entity 'productos'`: JPQL usa nombres de clases y atributos, no de tablas. Sin constructor vacío sale `InstantiationException: No default constructor for entity`: JPA crea el objeto vacío y después rellena sus atributos.

## Parte 3
**P11.** La clave foránea está en `productos` (el lado "muchos"). `@JoinColumn` va en `Producto` porque es el lado propietario. `mappedBy = "categoria"` indica que la relación ya la define ese atributo y que `Categoria` es el lado inverso, sin columnas propias.

**P12.** Hibernate ha generado él mismo el `join` entre `productos` y `categorias` y filtra por el nombre de la categoría.

**P13.** `ConstraintViolationException: Duplicate entry 'Periféricos'`: el nombre de la categoría es `unique` y con `update` los datos anteriores siguen ahí.

**P14.** El teclado queda con `categoria_id = NULL`. Solo se añadió a la lista (lado inverso). Lo que se guarda lo decide el lado propietario, `Producto.categoria`. Por eso `addProducto` actualiza los dos lados.

**P15.** *Lazy* significa que los productos no se cargan al buscar la categoría, sino la primera vez que se accede a la colección. Con el `EntityManager` cerrado ya no hay sesión para lanzar esa consulta: `LazyInitializationException`.
