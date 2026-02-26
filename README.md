# Simulación tipo Spotify usando Cola (FIFO) desde cero — Java + Maven

Repositorio con **dos proyectos Maven**:

- `umg.edu.gt.data-structure.queue` → **librería propia** con una Cola (FIFO) implementada desde cero.
- `queueHandler` → **simulación de reproducción** (tipo Spotify) que consume la librería.

Estructura mínima solicitada:

```
/umg.edu.gt.data-structure.queue
/queueHandler
/README.md
/evidencias
```

---

## Requisitos

- Java 8 o superior
- Maven
- **NO** usar `Queue`, `LinkedList`, `ArrayDeque` ni estructuras de cola del JDK.
- **NO** usar librerías externas de logging (se usa `System.out.println` con formato `[LOG]`).

---

## A) Librería — Cola propia (FIFO)

Proyecto: `umg.edu.gt.data-structure.queue`

Implementación:

- Cola genérica `Queue<T>`
- `Node<T>` (nodo enlazado)
- Referencias privadas `head` y `tail`
- Variable interna `size`

Métodos:

- `enqueue(T item)` → O(1)
- `dequeue()` → O(1) (lanza **excepción controlada** `EmptyQueueException` si está vacía)
- `peek()` → O(1)
- `isEmpty()`
- `size()`

### Compilar e instalar en local

Desde la raíz del repo:

```bash
cd umg.edu.gt.data-structure.queue
mvn clean install
```

> Esto deja el `.jar` instalado en tu repositorio local de Maven (carpeta `.m2`).

---

## B) Handler — Simulación de reproducción

Proyecto: `queueHandler`

Modelo obligatorio:

- `Song` con `title`, `artist`, `duration (5..30)`, `priority (1 alta, 2 normal)`

Simulación realista:

- Inicia con `Starting playlist...`
- Reproduce **segundo a segundo** usando `Thread.sleep(1000)`
- Log por segundo incluyendo progreso y **barra visual**

### Compilar

```bash
cd queueHandler
mvn clean package
```

### Ejecutar desde consola

```bash
java -jar target/queueHandler-1.0.0.jar
```

---

## C) Sistema de prioridad

Implementación con **dos colas internas**:

- `highPriority` (prioridad 1)
- `normalPriority` (prioridad 2)

Regla:

- Siempre se consume primero la cola de prioridad 1.
- Dentro de cada cola se mantiene FIFO.

---

## D) Extensiones implementadas (>= 2)

Se implementaron **más de 2**:

1. `addNext(Song song)` → inserta “al frente” (se consume antes que cualquier otra) usando una tercera cola `nextUp`.
2. **Validación de duplicados** → no permite repetir la misma canción (título + artista).
3. **Contador total de canciones reproducidas**.
4. **Tiempo total acumulado reproducido**.
5. **Barra de progreso visual** por segundo.
6. **Historial** (lista en memoria) de canciones reproducidas.

---

## Evidencias

Carpeta: `evidencias/`

Ahí debes subir capturas de:

- `mvn clean install` en la librería
- `mvn clean package` en el handler
- ejecución desde consola con logs segundo a segundo
- evidencia de prioridad funcionando

---

## Explicación del diseño (sin código)

### ¿Cómo se logra O(1) en `enqueue` y `dequeue`?

- En una cola enlazada, si solo tuvieras `head`, para insertar al final tendrías que recorrer toda la lista (O(n)).
- Por eso se mantiene también un puntero `tail`.
  - **enqueue**: conectas `tail.next` al nuevo nodo y mueves `tail` → O(1).
  - **dequeue**: mueves `head` al siguiente nodo → O(1).
- Cuando al hacer `dequeue` la cola queda vacía (`head == null`), también se coloca `tail = null`.

### ¿Cómo funciona la prioridad sin romper FIFO?

- En lugar de una sola cola, usamos **2 colas**:
  - una para prioridad alta
  - otra para prioridad normal
- Al pedir la siguiente canción:
  1) si hay algo en alta, se reproduce esa
  2) si no, se usa la normal
- FIFO se mantiene **dentro de cada cola**.

### ¿Cómo se simula “real” segundo a segundo?

- Cada canción tiene una duración en segundos.
- Se hace un ciclo de `1..duración`.
- En cada iteración:
  - se imprime el log de progreso
  - se duerme 1 segundo (`Thread.sleep(1000)`)

### ¿Qué hace `addNext`?

- Para simular “reproducir lo siguiente”, se usa una tercera cola `nextUp`.
- Cuando existe contenido en `nextUp`, se consume **antes** que prioridad alta y normal.
- Así no se “rompe” la FIFO interna de las colas de prioridad.

