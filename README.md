# Primer Parcial Programación 3 - API REST Estructura Pila en Memoria

Este proyecto es la solución al **Primer Parcial de Programación 3**. Consiste en una API REST funcional construida con **Java y Spring Boot**, la cual implementa y opera sobre una estructura de datos lineal en memoria: **La Pila (Stack)**.

## 📌 ¿Para qué sirve este proyecto?

El objetivo principal de esta API es demostrar el dominio en la construcción de estructuras de datos desde cero (sin el uso de colecciones nativas de Java como `java.util.Stack`) y exponer sus operaciones matemáticas/lógicas a través de la web mediante peticiones HTTP.

Sirve para gestionar una lista de "Tareas" en memoria aplicando la regla de negocio **LIFO (Last In, First Out / Último en Entrar, Primero en Salir)**, característica principal de las Pilas.

## 🏗️ Cómo funciona la Arquitectura por Capas

El proyecto está organizado en 4 capas obligatorias para separar responsabilidades y aplicar buenas prácticas de diseño de software:

1. **Model (`/models`)**: Contiene la entidad principal del negocio (`Tarea`) y el componente estructural de la pila (`NodoPila`). `NodoPila` es el encargado de enlazar los elementos en memoria a través de su puntero `siguiente`.
2. **Repository (`/repository`)**: La clase `PilaRepository` es el "motor" de la estructura. Administra en tiempo de ejecución el puntero principal (`tope`) y realiza las operaciones lógicas de inserción y extracción modificando los enlaces de los nodos.
3. **Service (`/services`)**: La clase `TareaService` contiene la lógica de negocio y sirve de intermediario. A través de la **Inyección de Dependencias**, manda a llamar las operaciones del repositorio.
4. **Controller (`/controllers`)**: La clase `PilaController` es la interfaz web. Atrapa las peticiones HTTP (`@PostMapping`, `@GetMapping`, `@DeleteMapping`), valida entradas, delega el trabajo al Service y formetea las respuestas JSON usando `ResponseEntity`.

## 🚀 Endpoints Funcionales (Operaciones de la Pila)

La API expone 3 endpoints correspondientes al comportamiento estricto LIFO de una pila:

### 1. Push (Insertar un elemento)
Agrega una nueva tarea a la **cima** (Tope) de la pila.
- **Ruta**: `POST /api/pila/push`
- **Cuerpo (JSON)**:
  ```json
  {
      "id": 1,
      "nombre": "Estudiar Spring Boot"
  }
  ```
- **Respuesta Esperada**: `201 Created` con el JSON de la tarea añadida.

### 2. Peek (Observar el último elemento)
Permite observar cuál es la tarea que está actualmente en la **cima** de la pila, **sin eliminarla**.
- **Ruta**: `GET /api/pila/peek`
- **Respuesta Esperada**: `200 OK` devolviendo el JSON de la última tarea ingresada (o `204 No Content` si la pila está vacía).

### 3. Pop (Extraer un elemento)
Retira y devuelve la tarea que está en el **tope** de la pila. El ítem que estaba debajo de este pasará a ser el nuevo tope.
- **Ruta**: `DELETE /api/pila/pop`
- **Respuesta Esperada**: `200 OK` devolviendo la tarea que acaba de ser eliminada de la estructura (o `204 No Content` si está vacía).

---
*Desarrollado para la evaluación del curso Programación 3.*
