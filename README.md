# Sistema de Personajes de Videojuego (POO Avanzada)

## Descripción del Proyecto

Este proyecto implementa un sistema de personajes para un videojuego de rol utilizando los conceptos de Programación Orientada a Objetos avanzada:

- **Herencia**: Jerarquía de clases bien estructurada
- **Polimorfismo**: Comportamiento diferente según el tipo de personaje
- **Abstracción**: Clases base abstractas que no se instancian
- **Interfaces**: Capacidades múltiples que pueden implementarse independientemente

## Estructura del Proyecto

```
src/
├── app/
│   └── Main.java              # Punto de entrada del programa
├── model/
│   ├── Personaje.java         # Clase abstracta base
│   ├── PersonajeFisico.java  # Clase abstracta intermedia (físico)
│   ├── PersonajeMagico.java   # Clase abstracta intermedia (mágico)
│   ├── interfaces/
│   │   ├── Curable.java       # Capacidad de curación
│   │   ├── Defendible.java    # Capacidad de defensa
│   │   ├── Magico.java        # Capacidad mágica
│   │   ├── Movilizable.java   # Capacidad de movimiento
│   │   └── Sigiloso.java      # Capacidad de sigilo
│   └── personajes/
│       ├── Guerrero.java      # Personaje físico con defensa
│       ├── Arquero.java       # Personaje físico con movilidad y sigilo
│       ├── Mago.java          # Personaje mágico lanzador de hechizos
│       └── Clerigo.java       # Personaje mágico con curación y defensa
└── controller/
    └── JuegoGestor.java       # Gestor del juego con ArrayList<Personaje>
```

## Cómo Ejecutar el Programa

### Requisitos
- JDK 8 o superior
- Compilador Java (javac)

### Compilación
```bash
cd "ruta/al/proyecto"
javac -d bin -sourcepath src src/app/Main.java
```

### Ejecución
```bash
java -cp bin app.Main
```

## Diagrama de Jerarquía

```
                    ┌─────────────────┐
                    │   <<abstract>> │
                    │   Personaje    │
                    ├─────────────────┤
                    │ - id: String   │
                    │ - nombre       │
                    │ - nivel        │
                    │ - salud        │
                    ├─────────────────┤
                    │ + atacar()     │ <<abstract>>
                    └────────┬────────┘
                             │
           ┌─────────────────┴─────────────────┐
           │                                   │
┌──────────▼──────────┐           ┌────────────▼────────────┐
│ <<abstract>>        │           │ <<abstract>>             │
│ PersonajeFisico    │           │ PersonajeMagico           │
├─────────────────────┤           ├──────────────────────────┤
│ - fuerza            │           │ - mana                   │
│ - armadura          │           │ - manaMaximo             │
├─────────────────────┤           │ - inteligencia           │
│ + cargarAtaque()   │           ├──────────────────────────┤
│ + golpeBasico()     │           │ + regenerarMana()        │
└──────────┬──────────┘           │ + concentrarse()         │
           │                      └────────────┬────────────┘
           │                                   │
     ┌─────┴─────┐                       ┌────┴────┐
     │           │                       │          │
┌────▼────┐ ┌───▼──────┐          ┌─────▼───┐ ┌──▼──────┐
│Guerrero │ │ Arquero  │          │  Mago   │ │ Clerigo │
├─────────┤ ├──────────┤          ├─────────┤ ├─────────┤
│+Defendib.│ │+Moviliz.│          │ +Magico │ │+Curable │
│         │ │+Sigiloso │          │         │ │+Defendib│
└─────────┘ └──────────┘          └─────────┘ └─────────┘
```

## Interfaces (Capacidades)

| Interfaz | Descripción | Implementado por |
|----------|-------------|------------------|
| Curable | Capacidad de curar otros personajes | Clerigo |
| Defendible | Capacidad de defensa | Guerrero, Clerigo |
| Magico | Capacidad de lanzar hechizos | Mago |
| Movilizable | Capacidad de movimiento rápido | Arquero |
| Sigiloso | Capacidad de ocultarse | Arquero |

## Reparto de Tareas

### Desarrollo Individual

| Tarea | Responsable |
|-------|-------------|
| Diseño de clases abstractas (Personaje, PersonajeFisico, PersonajeMagico) | Estudiante |
| Implementación de interfaces | Estudiante |
| Clases concretas (Guerrero, Arquero, Mago, Clerigo) | Estudiante |
| Gestor del juego (JuegoGestor) | Estudiante |
| Main con demostraciones | Estudiante |
| Documentación README.md | Estudiante |

## Conceptos POO Demonstrados

- ✅ **Herencia**: Personaje → PersonajeFisico/PersonajeMagico → Clases concretas
- ✅ **Polimorfismo**: Bucle de ataques con comportamiento diferente por clase
- ✅ **Abstracción**: Clase abstracta Personaje con método abstracto atacar()
- ✅ **Interfaces**: 5 interfaces (Curable, Defendible, Magico, Movilizable, Sigiloso)
- ✅ **@Override**: Todos los métodos atacar() en clases concretas
- ✅ **Colecciones**: ArrayList<Personaje> en JuegoGestor
- ✅ **instanceof**: Uso puntual para verificar capacidades
- ✅ **equals()/hashCode()**: Implementados por ID único
- ✅ **toString()**: Sobrescrito en todas las clases
- ✅ **Validaciones**: Salud no negativa, nivel válido, mana no negativo

## Ejemplo de Ejecución

```
Juego creado: Aventura Épica
✓ Guerrero creado: Arturo
✓ Arquero creado: Legolas
✓ Mago creado: Gandalf
✓ Clerigo creado: Lina

--- Agregando personajes al juego ---
Personaje 'Arturo' agregado al juego.
Personaje 'Legolas' agregado al juego.
Personaje 'Gandalf' agregado al juego.
Personaje 'Lina' agregado al juego.

========================================
LISTA DE PERSONAJES DEL JUEGO
========================================

--- Personaje #1 ---
Guerrero{nombre='Arturo', nivel=10, salud=150/150, fuerza=25, armadura=15, escudoEquipado=true, puntosDeDefensa=20, defensaTotal=37}

--- Personaje #2 ---
Arquero{nombre='Legolas', nivel=8, salud=100/100, fuerza=15, armadura=8, agilidad=20, oculto=false, velocidad=35, sigilo=20}

--- Personaje #3 ---
Mago{nombre='Gandalf', nivel=12, salud=80/80, mana=100/100, inteligencia=20, elemento='Fuego', poderMagico=40}

--- Personaje #4 ---
Clerigo{nombre='Lina', nivel=9, salud=100/100, mana=80/80, inteligencia=15, dios='Athena', poderCuracion=35, fe=10, defensa=12}
```

## Notas

- El proyecto cumple con todos los requisitos mínimos de la actividad UT4
- El sistema permite demostrar claramente los conceptos de POO avanzada
- El código está organizado en paquetes lógicos (model, view, controller)
- Se utiliza UUID para IDs únicos de personajes
- Las validaciones evitan valores inconsistentes (salud negativa, nivel < 1, etc.)

