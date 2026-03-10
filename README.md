# 📚 EvaluationSystem - Sistema de Evaluación Docente

Sistema web desarrollado con Spring Boot para gestionar evaluaciones de docentes por parte de estudiantes universitarios.

## 🎯 Descripción

Este sistema permite que los estudiantes (evaluadores) califiquen a los docentes (evaluados) mediante cuestionarios de desempeño académico. Cada evaluación genera un puntaje final calculado automáticamente basado en las respuestas.

## 🛠️ Stack Tecnológico

| Tecnología | Versión | Descripción |
|------------|---------|-------------|
| Java | 21 | Lenguaje de programación |
| Spring Boot | 3.4.5 | Framework principal |
| Spring Data JPA | 3.4.5 | Persistencia de datos |
| MySQL | 8.0+ | Base de datos |
| MapStruct | 1.6.3 | Mapeo Entity ↔ DTO |
| Lombok | 1.18.36 | Reducción de código boilerplate |
| Swagger/OpenAPI | 2.8.6 | Documentación de API |

## 📁 Estructura del Proyecto

src/main/java/edu/utvt/evaluationsystem/
├── controller/ # Controladores REST
│ ├── EstudianteController.java
│ ├── DocenteController.java
│ ├── CuestionarioController.java
│ └── EvaluacionController.java
├── service/ # Lógica de negocio
│ ├── EstudianteService.java
│ ├── DocenteService.java
│ ├── CuestionarioService.java
│ └── EvaluacionService.java
├── mapper/ # Mappers MapStruct
│ ├── EstudianteMapper.java
│ ├── DocenteMapper.java
│ ├── CuestionarioMapper.java
│ └── EvaluacionMapper.java
├── dto/
│ ├── request/ # DTOs de entrada
│ └── response/ # DTOs de salida
└── data/
├── entities/ # Entidades JPA
└── repositories/ # Repositorios Spring Data



## 🗃️ Modelo de Datos

### Entidades y Relaciones

| Entidad | Relación | Con |
|---------|----------|-----|
| Estudiante | OneToMany | Evaluación |
| Docente | OneToMany | Evaluación |
| Cuestionario | OneToMany | Pregunta |
| Cuestionario | OneToMany | Evaluación |
| Evaluación | OneToMany | Respuesta |
| Pregunta | OneToMany | Respuesta |

### Diagrama ER

![Diagrama ER](docs/modelo-er.png)

## 🚀 Instalación y Configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/EvaluationSystem.git
cd EvaluationSystem