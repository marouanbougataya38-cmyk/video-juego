package app;

import controller.JuegoGestor;
import model.interfaces.Curable;
import model.interfaces.Defendible;
import model.interfaces.Movilizable;
import model.interfaces.Sigiloso;
import model.personajes.*;

/**
 * Clase principal que ejecuta el programa del sistema de personajes.
 */
public class Main {
    public static void main(String[] args) {
        JuegoGestor juego = new JuegoGestor("Aventura Épica");
        System.out.println("Juego creado: " + juego.getNombreJuego());

        System.out.println("\n--- Creando personajes ---");
        
        Guerrero guerrero = new Guerrero("Arturo", 10, 25, 15, true, 20);
        System.out.println("✓ Guerrero creado: " + guerrero.getNombre());
        
        Arquero arquero = new Arquero("Legolas", 8, 15, 8, 20, false, 25);
        System.out.println("✓ Arquero creado: " + arquero.getNombre());
        
        Mago mago = new Mago("Gandalf", 12, "Fuego", 30);
        System.out.println("✓ Mago creado: " + mago.getNombre());
        
        Clerigo clerigo = new Clerigo("Lina", 9, "Athena", 25);
        System.out.println("✓ Clerigo creado: " + clerigo.getNombre());

        System.out.println("\n--- Agregando personajes al juego ---");
        juego.agregarPersonaje(guerrero);
        juego.agregarPersonaje(arquero);
        juego.agregarPersonaje(mago);
        juego.agregarPersonaje(clerigo);

        juego.listarPersonajes();

        juego.mostrarCapacidades();

        System.out.println("DEMOSTRACIÓN DE POLIMORFISMO");
        System.out.println("El siguiente bucle llama al método 'atacar()' de cada personaje.");
        System.out.println("Cada clase concreta tiene su propia implementación (override).");
        System.out.println("Java decide en tiempo de ejecución cuál ejecutar.\n");

        juego.simularTurnoAtaques();

        System.out.println("EJEMPLO DE CAPACIDADES POR INTERFAZ");

        System.out.println("\n--- EJEMPLO: Curar (Interfaz Curable) ---");
        guerrero.atacar(clerigo);
        if (clerigo instanceof Curable) {
            ((Curable) clerigo).curar(clerigo);
        }

        System.out.println("\n--- EJEMPLO: Defender (Interfaz Defendible) ---");
        if (guerrero instanceof Defendible) {
            ((Defendible) guerrero).defender();
        }

        System.out.println("\n--- EJEMPLO: Moverse (Interfaz Movilizable) ---");
        if (arquero instanceof Movilizable) {
            ((Movilizable) arquero).moverse();
        }

        System.out.println("\n--- EJEMPLO: Ocultar (Interfaz Sigiloso) ---");
        if (arquero instanceof Sigiloso) {
            ((Sigiloso) arquero).ocultar();
        }

        juego.ejecutarAccionesEspeciales();

        juego.mostrarEstadoFinal();

        juego.mostrarInfo();

        System.out.println("DEMOSTRACIÓN DE EQUALS() y hashCode()");

        Guerrero guerrero2 = new Guerrero(guerrero.getId(), "Arturo Clone", 5, 20, 10, true, 15);
        
        System.out.println("Guerrero 1: " + guerrero.getNombre() + " (ID: " + guerrero.getId() + ")");
        System.out.println("Guerrero 2: " + guerrero2.getNombre() + " (ID: " + guerrero2.getId() + ")");
        System.out.println("¿Son iguales? (equals por ID): " + guerrero.equals(guerrero2));
        System.out.println("HashCode Guerrero 1: " + guerrero.hashCode());
        System.out.println("HashCode Guerrero 2: " + guerrero2.hashCode());

        System.out.println("CONCEPTOS POO DEMOSTRADOS");
        System.out.println("✓ HERENCIA: Personaje ← PersonajeFisico/PersonajeMagico ← Clases concretas");
        System.out.println("✓ POLIMORFISMO: El bucle de ataques llama al mismo método pero comportamiento diferente");
        System.out.println("✓ ABSTRACCIÓN: Clase abstracta Personaje con método abstracto atacar()");
        System.out.println("✓ INTERFACES: Curable, Defendible, Magico, Movilizable, Sigiloso");
        System.out.println("✓ @Override: Todos los métodos atacar() en clases concretas");
        System.out.println("✓ COLECCIONES: ArrayList<Personaje> en JuegoGestor");
        System.out.println("✓ instanceof: Uso puntual para verificar capacidades (interfaces)");
        System.out.println("✓ equals()/hashCode(): Implementados por ID único");
        System.out.println("✓ toString(): Sobrescrito en todas las clases");
        System.out.println("\n PROGRAMA FINALIZADO CON ÉXITO ");
    }
}