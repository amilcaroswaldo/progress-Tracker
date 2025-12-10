# Arquitectura y Estructura del Proyecto Progress Tracker

Este documento detalla la arquitectura, el stack tecnológico y la metodología de trabajo para el proyecto **Progress Tracker**.

## 1. 🌳 Estructura del Proyecto (Clean Architecture / Modular)

Para asegurar la escalabilidad, la separación de intereses y la facilidad de prueba, utilizaremos una arquitectura basada en capas (**Clean Architecture** / **MVVM**).

Se crearán paquetes/módulos para separar la UI de la Lógica de Negocio y la Lógica de Datos.

| Paquete/Módulo | Contenido Principal | Responsabilidad |
| :--- | :--- | :--- |
| `ui` | Actividades, Fragmentos, Composables/Vistas. | Manejar la interacción con el usuario y mostrar datos. |
| `data` | **Implementación de la DB (Room)**, Repositorios (con lógica *offline*). | Manejar la fuente de datos (lectura/escritura en DB local). |
| `domain` | Clases de modelo, **Lógica de Progresión (CORE)**, Casos de Uso. | **Contiene la lógica de negocio central de la aplicación (Sobrecarga Progresiva).** |
| `utils` | Helpers, validadores, constantes, y la implementación de la **Fórmula de Epley**. | Funciones auxiliares genéricas. |

## 2. 🛠️ Stack Tecnológico (Versiones Estables)

El proyecto será **100% Offline** y **Mobile-First**. Utilizaremos las versiones estables más recientes de las siguientes tecnologías para Android Nativo:

| Componente | Tecnología | Requisito/Uso |
| :--- | :--- | :--- |
| **Lenguaje** | **Kotlin** | Lenguaje primario recomendado para Android. |
| **Arquitectura** | MVVM/Clean Architecture (Layers) | Escalabilidad y testeo fácil. |
| **Persistencia** | **Room (sobre SQLite)** | Requisito *100% Offline*. Proporciona un ORM robusto. |
| **Asincronía** | Kotlin Coroutines & Flow | Gestión eficiente de las operaciones de la DB en *background*. |
| **Inyección de Dependencias** | Hilt | Simplifica la gestión de instancias de Repositorios y DAOs. |

> **Directriz de Instalación:** Todas las dependencias (como las bibliotecas de Room, Coroutines, etc.) deben ser descargadas y configuradas dentro del ambiente establecido.

## 3. 🔄 Metodología de Desarrollo y Control de Versiones (Git)

1.  **Modelo Git:** Usaremos **Git Flow simple** (Main/Master, Development, Feature Branches).
2.  **Ramas de Feature:** Todo desarrollo nuevo debe realizarse en una rama dedicada (`feature/nombre-del-modulo`).
    *   **Ejemplo:** `feature/profile-setup`, `feature/architecture-setup`.
3.  **Pull Requests (PRs):** Nunca se fusionará directamente a la rama principal. Se utilizarán **Pull Requests** para la revisión de código y la aprobación antes de fusionar.
4.  **Commits:** Los mensajes de *commit* deben ser descriptivos (Conventional Commits).
    *   Ejemplo: `feat: implement logic for 1RM calculation`
    *   Ejemplo: `fix: update UI for set input`
