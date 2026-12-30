# Kata 4 | Ingeniería de Software 2 (ULPGC - EII)
## Juan Francisco Almeida Santana. Curso 2026/27

En este repositorio se encuentran los ficheros y ramas elaboradas durante la realización de
la Kata 4 de IS2, así como un enlace a un video explicativo donde se muestra la realización de
la Kata.

---

### Índice

1. [Objetivo de la entrega](#objetivo-de-la-entrega)
2. [Cómo compilar y ejecutar, dependencias y versión de JDK](#cómo-compilar-y-ejecutar-dependencias-y-versión-de-jdk)
3. [Estructura de la entrega, clases principales y flujo git](#estructura-de-la-entrega-clases-principales-y-flujo-git)
4. [Enlace al vídeo explicativo](#enlace-al-video-expliactivo)
5. [Evidencias de verificación o pruebas realizadas](#evidencias-de-verificación-o-pruebas-realizadas)

---

### Objetivo de la entrega

El objetivo de esta kata es implementar usando Javalin un servicio web pequeño, en este caso se ha implementado un 
pequeño servicio web para calcular las tablas de multiplicar de un número "n", reutilizando parte de la estructura 
desarrollada durante la sesión de prácticas dedicada a la kata 4.

### Cómo compilar y ejecutar, dependencias y versión de JDK

Este proyecto se ha desarrollado utilizando como SKD "Amazon Corretto 26.0.2" y Java Language Level 25, además, 
se ha usado Maven como gestor de dependencias.

Para poder ejecutar el proyecto es necesario compilar y ejecutar el fichero [Main.java](./src/main/java/software/ulpgc/katas/Main.java)
que se encuentra en el directorio /src/main/java/software/ulpgc/katas, el cual lanza un pequeño servicio web al cual
podemos acceder desde localhost en nuestro navegador.

### Estructura de la entrega, clases principales y flujo git

La estructura de paquetes se encuentra dentro del paquete /src/software/ulpgc/katas donde se encuentran los siguientes
paquetes organizados en la línea que sigue una arquitectura hexagonal:

- **Paquete "architecture":** Este paquete contiene la arquitectura del proyecto, donde separa en paquetes:
  - **Paquete "domain":** Contiene la definición de una clase "Series", imlementa el conepto de serie numérica
  - **Paquete "ports":** Contiene los puertos de la propia arquitectura hexagonal, se definen el Input, el Output y 
"SeriesSerializer"
  - **Interfaz UseCase:** Define como se debe comportar cada caso de uso que se implementa
  - **Paquete "useCases":** Contiene todos los casos de uso implementados, que implementan la interfaz UseCase, en este
proyecto solo se ha implementado un caso de uso: CalculateMultiplicationTableUseCase
- **Paquete "infraestructure":** Este paquete implementa la infraestructura de la aplicación, en este caso,
únicamente contiene un paquete "adapters" que contiene los adaptadores "ContextInput" (implementa Input) y
GsonSeriesSerializer (implementa SeriesSerializer)
- **Clase Main:** Ejecutable del proyecto

En las diferentes ramas y en la rama master se han realizado diferentes commits partiendo con la arquitectura ya implementada
de base, menos CalculateMultiplicationTableUseCase, y se ha seguido el siguiente flujo de commits:

1. Implementar CalculateMultiplicationTableUseCase
2. Crear el directorio /infraestructure/adapters e implementar ContextInput
3. Implementar GsonSeriesSerializer
4. Finalizar la clase Main

### Enlace al video expliactivo

El video se ha subido a YouTube y se accede mediante [este enlace]()

### Evidencias de verificación o pruebas realizadas

Al ejecutar el fichero Main.java se desplegará un servicio web usando Javalin al que podemos
acceder utilizando Localhost desde un navegador, una vez desplegado correctamente el webservice,
si por ejemplo realizamos la siguiente búsqueda en nuestro navegador:

```

```

Obtendremos el siguiente resultado:

```

```

El resultado esperado para la tabla del 7 en el servicio implementado