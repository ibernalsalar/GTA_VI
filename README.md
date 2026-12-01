# GTA VI

Práctica de Acceso a datos (DAM) hecha con Java, Maven, Hibernate y MySQL.

Simula la base de datos de un juego: jugadores, NPC e ítems. Un jugador puede tener muchos ítems y un ítem lo pueden tener muchos jugadores, así que se relacionan con una tabla intermedia (`JugadorItem`) que guarda también la fecha en la que se consigue el ítem.

## Qué hace

- Al empezar muestra el listado de jugadores y el de ítems.
- Permite dar un ítem a un jugador indicando el id del jugador y el id del ítem (se guarda en la base de datos).
- Permite escribir el nombre de un jugador y ver todos los ítems que tiene.


## Tecnologías

- Java
- Maven
- Hibernate (JPA)
- MySQL
- Lombok
- JOptionPane para pedir los datos


## Estructura

- `Jugador`, `Item` y `JugadorItem`: las entidades (tablas).
- `JugadorDAO`, `ItemDAO` y `JugadorItemDAO`: las consultas a la base de datos.
- `HibernateUtil`: crea la `SessionFactory`.
- `App`: el programa principal con el menú.


## Cómo ejecutarlo

1. Crear una base de datos MySQL llamada `AADD`.
2. Poner tu usuario y contraseña en `src/main/resources/hibernate.cfg.xml`.
3. Ejecutar la clase `App`. Las tablas se crean solas la primera vez.
