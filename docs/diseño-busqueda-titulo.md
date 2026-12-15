# Diseño de búsqueda por título

## 1. Objetivo

El objetivo de esta mejora es permitir que los usuarios puedan buscar libros dentro de la biblioteca utilizando su título.

## 2. Requisitos

- El usuario podrá introducir el título completo o una parte.
- La búsqueda no distinguirá entre mayúsculas y minúsculas.
- Se mostrarán todos los libros que coincidan con la búsqueda.
- Si no se encuentra ningún libro, se mostrará un mensaje informativo.
- La búsqueda no modificará los datos de los libros.

## 3. Funcionamiento

El usuario seleccionará la opción de búsqueda en el menú principal e introducirá el título que desea encontrar.

El programa recorrerá los libros registrados y comparará sus títulos con el texto introducido.

Finalmente, mostrará los libros encontrados o un mensaje indicando que no existen coincidencias.

## 4. Archivos afectados

- `Biblioteca.java`: contendrá el método encargado de buscar libros por título.
- `Main.java`: incorporará la nueva opción en el menú.
- `BuscarTituloTest.java`: contendrá las pruebas de la funcionalidad.

## Requisitos de la búsqueda

- El usuario podrá buscar libros escribiendo el título completo.
- También podrá buscar utilizando solo una parte del título.
- La búsqueda no distinguirá entre mayúsculas y minúsculas.
- Si no hay coincidencias, se mostrará un mensaje indicando que no se encontraron libros.