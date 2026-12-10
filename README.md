Parqueo con espacio limitado — Simulador

Autor: Iriarte Sánchez Eugendo David
Asignatura: Estructuras de Datos
Lenguaje: Java 17+

Descripción

Simulación de un parqueo estrecho de una sola entrada. Los autos entran en una pila (LIFO), los que llegan cuando el parqueo está lleno esperan en una cola (FIFO) y, para sacar un auto concreto, se usa una pila auxiliar que mueve temporalmente los autos que lo bloquean. Cada salida se registra en una lista enlazada histórica con chapa, marca, color, hora y monto. El programa incluye tres funciones recursivas: suma de lo recaudado en el día y conteo de autos por marca o color en el historial de salidas.

Estructuras de datos usadas

- Pila (estructuras.Pila): el parqueo en sí y la pila auxiliar para mover autos al sacar uno concreto.
- Cola (estructuras.Cola): autos en espera cuando el parqueo está lleno.
- Lista enlazada (estructuras.ListaEnlazada): historial de entradas/salidas.
- Recursividad (logica.Recursividad): sumaRecaudado, contarPorMarca, contarPorColor.

Estructura del repositorio

parqueo-espacio-limitado/
├── README.md
├── informe/
│   └── informe.pdf
├── presentacion/
│   └── presentacion.pptx
└── src/
    ├── main/
    │   └── Main.java
    ├── modelo/
    │   ├── Auto.java
    │   └── Registro.java
    ├── estructuras/
    │   ├── ListaEnlazada.java
    │   ├── Pila.java
    │   ├── Cola.java
    │   └── Nodo.java
    └── logica/
        ├── Parqueo.java
        └── Recursividad.java

Cómo compilar y ejecutar (Windows, PowerShell)

Desde la raíz del proyecto:
```
javac -d out src\main\Main.java src\modelo\*.java src\estructuras\*.java src\logica\*.java
java -cp out main.Main
```
Requiere JDK 17 o superior. Verifica con javac -version.

Funcionalidades del menú

1. Registrar entrada de auto
2. Registrar salida de auto (por chapa)
3. Ver estado del parqueo
4. Ver cola de espera
5. Ver historial de entradas/salidas
6. Total recaudado (recursivo)
7. Contar autos por marca en el historial de salidas (recursivo)
8. Contar autos por color en el historial de salidas (recursivo)
0. Salir

Para el desarrollo de este proyecto se utilizaron herramientas de Inteligencia Artificial (como ChatGPT/DeepSeek) como apoyo en la generación de código base, estructuración de la lógica y redacción de la documentación. Todo el código fue revisado, compilado y probado por el autor.
