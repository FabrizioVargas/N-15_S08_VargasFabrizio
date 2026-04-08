# Sistema de Biblioteca MVC Swing

Aplicacion Java Swing con arquitectura MVC para gestionar libros, prestamos y usuarios.

## Modulos implementados
- Libros: listar, crear, editar y eliminar.
- Prestamos: listar, crear, editar y eliminar.
- Usuarios: listar, crear, editar y eliminar.

## Mejoras en la interfaz
- Paleta de colores consistente en todas las vistas.
- Encabezados claros con titulo y subtitulo.
- Mejor alineacion de formularios usando GridBagLayout.
- Tablas con cabeceras estilizadas y seleccion visual.
- Botones de accion con iconos (agregar, editar, eliminar, volver).
- Logo del instituto cargado desde data/vallegrande.jpg en la vista principal.

## Busqueda en Libros
- Se agrego campo de busqueda en la vista de Libros.
- Filtro por criterio:
	- Titulo
	- Autor
- El filtrado es en tiempo real sobre la tabla.

## Como funciona Editar Prestamo
En la vista de prestamos:
1. Seleccionar una fila de la tabla.
2. Presionar el boton Editar.
3. Se muestran tres JOptionPane con los valores actuales:
	- Libro
	- Usuario
	- Fecha
4. Se pueden modificar los datos.
5. Al confirmar, el controlador actualiza el registro y la tabla se recarga.

## Como funciona Editar Usuario
En la vista de usuarios:
1. Seleccionar una fila de la tabla.
2. Presionar el boton Editar.
3. Se muestran tres JOptionPane con los valores actuales:
	- Nombre
	- Correo
	- Telefono
4. Se pueden modificar los datos.
5. Al confirmar, el controlador actualiza el registro y la tabla se recarga.

## Validaciones implementadas
- No se permite crear registros con campos vacios.
- No se permite editar con campos vacios.
- Si no hay fila seleccionada para editar/eliminar, se muestra mensaje al usuario.
- Si se cancela un JOptionPane en edicion, no se aplican cambios.

## Opcional: busqueda o persistencia
Actualmente los datos se mantienen en memoria mientras la aplicacion esta abierta.

Uso de busqueda implementada:
- Ir al modulo Libros.
- Escribir texto en el campo Buscar.
- Elegir criterio Titulo o Autor.
- La tabla se filtra en tiempo real.

## Estructura principal
- App: src/main/java/vallegrande/edu/pe/App.java
- Vistas: src/main/java/vallegrande/edu/pe/view/
- Controladores: src/main/java/vallegrande/edu/pe/controller/
- Modelos: src/main/java/vallegrande/edu/pe/model/

## Ejecucion
Requisitos:
- Java 17+
- Maven
