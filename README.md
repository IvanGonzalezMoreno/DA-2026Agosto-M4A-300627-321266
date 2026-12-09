# ⚓ Batalla Naval

Juego de **Batalla Naval** para un jugador contra la máquina, con interfaz web y backend en Java / Spring Boot. Se puede configurar el tamaño del océano, la flota y la táctica del oponente, y las pantallas se actualizan en tiempo real.

Proyecto desarrollado para el obligatorio de Diseño de Aplicaciones en la Universidad ORT Uruguay.

<img width="2533" height="576" alt="{5FD38B1D-11D9-4435-9D77-A35CFEAC0718}" src="https://github.com/user-attachments/assets/b2826434-beec-44a3-bc44-d608b0968ef5" />

<img width="2560" height="820" alt="{97552EEB-39D4-44C7-977D-DCDC247C4C84}" src="https://github.com/user-attachments/assets/d524c7a8-3fe0-442f-a64c-55a4ce8a80cc" />

<img width="2560" height="865" alt="{213A919C-04E7-4B4F-85FF-A3D5AF7F6AA3}" src="https://github.com/user-attachments/assets/597b7c58-23d7-4acc-b099-ce3069a31684" />


## Características

- **Sala de operaciones** con el listado de batallas, su estado y estadísticas (ganadas, perdidas y porcentaje de victorias).
- **Océano y flota configurables**: tamaño del tablero y cantidad de cada tipo de barco (portaaviones, acorazado, crucero, submarino y destructor).
- **Despliegue de la flota** haciendo clic en el tablero, en horizontal o vertical.
- **Tres tácticas para el oponente**:
  - `Secuencial`: dispara celda por celda en orden.
  - `Espiral`: parte del centro y avanza hacia afuera.
  - `Caza y ataque`: después de un impacto intenta continuar en línea o disparar a una celda adyacente; si no hay objetivos identificados, dispara al azar.
- **Actualizaciones en tiempo real** con Server-Sent Events.
- **Datos precargados**: cuatro batallas de ejemplo al iniciar.

## Tecnologías

Java 21 · Spring Boot · Maven · Lombok · HTML, CSS y JavaScript sin frameworks · Server-Sent Events

## Ejecución

Requisitos: JDK 21 o superior (Maven viene incluido con el wrapper).

```bash
git clone <URL-DEL-REPOSITORIO>
cd <NOMBRE-DEL-REPOSITORIO>

# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

Después abrí [http://localhost:8080](http://localhost:8080).

## Arquitectura

```
src/main/java/uy/edu/ort/battleshipdemo/
├── modelo/        # Dominio: Batalla, Oceano, Barco, Jugador, tácticas, estados, Fachada
├── presentador/   # Presentadores (controladores REST), DTOs y comandos hacia la vista
├── observador/    # Patrón Observer
└── config/        # Configuración y manejo global de excepciones

src/main/resources/static/   # Vistas HTML/JS: sala de operaciones, preparación y batalla
```

Patrones de diseño utilizados:

| Patrón | Dónde |
| --- | --- |
| Fachada (Singleton) | `Fachada`, único punto de acceso al dominio |
| State | `EstadoBatalla`: `EnPreparacion`, `EnCombate`, `Ganada`, `Perdida` |
| Strategy | `TacticaDeJuego`: `Secuencial`, `Espiral`, `CazaYAtaque` |
| Observer | `Observable` / `Observador` entre el modelo y los presentadores |
| Command | `Command` / `Commands`, instrucciones del servidor hacia la vista |
| Presenter (MVP) | Un presentador por pantalla |

## Autores

- Iván González Moreno
- Emmanuel Moyano
