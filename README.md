# API Clínica Veterinaria

API REST desarrollada con Java y Spring Boot para gestionar mascotas y sus dueños.

Este proyecto fue realizado como práctica de Spring Data JPA, arquitectura por capas, relaciones entre entidades, DTO y persistencia en MySQL.

## Funcionalidades

- Crear, listar, editar y eliminar dueños.
- Crear, listar, editar y eliminar mascotas.
- Asociar una mascota con un dueño.
- Buscar mascotas de especie perro y raza caniche.
- Obtener información combinada de mascotas y dueños mediante un DTO.

## Tecnologías utilizadas

- Java 25
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Postman

## Arquitectura

El proyecto utiliza una estructura por capas:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
JPA / Hibernate
    ↓
MySQL
Entidades
Duenio
ID
DNI
Nombre
Apellido
Celular
Mascota
ID
Nombre
Especie
Raza
Color
Dueño asociado

La relación entre Mascota y Duenio está implementada mediante @OneToOne.

DTO

El proyecto utiliza MascoDuenioDTO para devolver solamente:

Nombre de la mascota
Especie
Raza
Nombre del dueño
Apellido del dueño

El DTO no representa una tabla de la base de datos.

Endpoints de dueños
Método	Endpoint	Descripción
GET	/duenio/traer	Listar dueños
POST	/duenio/crear	Crear un dueño
PUT	/duenio/editar	Editar un dueño
DELETE	/duenio/delete/{id}	Eliminar un dueño
Endpoints de mascotas
Método	Endpoint	Descripción
GET	/mascotas/traer	Listar mascotas
POST	/mascotas/crear	Crear una mascota
PUT	/mascota/editar	Editar una mascota
DELETE	/mascotas/delete/{id}	Eliminar una mascota
GET	/mascotas/traer-caniches	Listar perros de raza caniche
GET	/mascota/traer-duenios	Obtener datos combinados mediante DTO
Ejemplo para crear un dueño
{
  "dni": "30111222",
  "nombre": "Carlos",
  "apellido": "Gomez",
  "celular": "3415559999"
}
Ejemplo para crear una mascota
{
  "nombre": "Toby",
  "especie": "perro",
  "raza": "caniche",
  "color": "blanco",
  "duenio": {
    "id_duenio": 1
  }
}
Base de datos

Crear una base de datos MySQL llamada:

CREATE DATABASE clinica_veterinaria;

Las tablas son generadas automáticamente por Hibernate mediante:

spring.jpa.hibernate.ddl-auto=update
Ejecución
Iniciar MySQL.
Crear la base de datos clinica_veterinaria.
Revisar la configuración de application.properties.
Ejecutar el proyecto.
Probar los endpoints desde Postman.
Autor

Luis Adan Grosso