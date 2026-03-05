package controller;

import model.interfaces.Curable;
import model.interfaces.Defendible;
import model.interfaces.Magico;
import model.interfaces.Movilizable;
import model.interfaces.Sigiloso;
import model.personajes.model.Personaje;
import  model.personajes.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase gestora del juego que administra todos los personajes.
 */
public class JuegoGestor {
    private String nombreJuego;
    private ArrayList<Personaje> personajes;
    private int turnoActual;

    public JuegoGestor(String nombreJuego) {
        this.nombreJuego = nombreJuego;
        this.personajes = new ArrayList<>();
        this.turnoActual = 1;
    }

    public String getNombreJuego() {
        return nombreJuego;
    }

    public void setNombreJuego(String nombreJuego) {
        this.nombreJuego = nombreJuego;
    }

    public List<Personaje> getPersonajes() {
        return personajes;
    }

    public int getTurnoActual() {
        return turnoActual;
    }

    public void setTurnoActual(int turnoActual) {
        this.turnoActual = turnoActual;
    }

    public boolean agregarPersonaje(Personaje p) {
        if (p != null) {
            personajes.add(p);
            System.out.println("Personaje '" + p.getNombre() + "' agregado al juego.");
            return true;
        }
        return false;
    }

    public boolean eliminarPersonaje(Personaje p) {
        return personajes.remove(p);
    }

    public void listarPersonajes() {
        System.out.println("LISTA DE PERSONAJES DEL JUEGO");
        if (personajes.isEmpty()) {
            System.out.println("No hay personajes en el juego.");
            return;
        }
        for (int i = 0; i < personajes.size(); i++) {
            Personaje p = personajes.get(i);
            System.out.println("\n--- Personaje #" + (i + 1) + " ---");
            System.out.println(p.toString());
        }
    }

    public Personaje getPersonaje(int indice) {
        if (indice >= 0 && indice < personajes.size()) {
            return personajes.get(indice);
        }
        return null;
    }

    public Personaje getPersonajePorNombre(String nombre) {
        for (Personaje p : personajes) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public void simularTurnoAtaques() {
        System.out.println("SIMULACIÓN DE TURNO - ATAQUES");
        System.out.println("Turno: " + turnoActual);

        for (int i = 0; i < personajes.size(); i++) {
            Personaje atacante = personajes.get(i);
            for (int j = 0; j < personajes.size(); j++) {
                if (i != j && personajes.get(j).estaVivo()) {
                    atacante.atacar(personajes.get(j));
                    break;
                }
            }
        }
        turnoActual++;
    }

    public void mostrarCapacidades() {
        System.out.println("CAPACIDADES ESPECIALES DE PERSONAJES");
        for (Personaje p : personajes) {
            System.out.println("\n--- " + p.getNombre() + " ---");
            
            if (p instanceof Curable) {
                Curable curable = (Curable) p;
                System.out.println("✓ Capacidad: CURAR");
                System.out.println("  Poder de curación: " + curable.getPoderCuracion());
            }
            if (p instanceof Defendible) {
                Defendible defendible = (Defendible) p;
                System.out.println("✓ Capacidad: DEFENDER");
                System.out.println("  Valor de defensa: " + defendible.getDefensa());
            }
            if (p instanceof Magico) {
                Magico magico = (Magico) p;
                System.out.println("✓ Capacidad: LANZAR HECHIZOS");
                System.out.println("  Poder mágico: " + magico.getPoderMagico());
                System.out.println("  Costo de mana: " + magico.getCosteMana());
            }
            if (p instanceof Movilizable) {
                Movilizable movilizable = (Movilizable) p;
                System.out.println("✓ Capacidad: MOVILIDAD");
                System.out.println("  Velocidad: " + movilizable.getVelocidad());
                System.out.println("  Distancia: " + movilizable.calcularDistancia());
            }
            if (p instanceof Sigiloso) {
                Sigiloso sigiloso = (Sigiloso) p;
                System.out.println("✓ Capacidad: SIGILO");
                System.out.println("  Nivel de sigilo: " + sigiloso.getSigilo());
                System.out.println("  Estado: " + (sigiloso.isOculto() ? "Oculto" : "Visible"));
            }
        }
    }

    public void ejecutarAccionesEspeciales() {
        System.out.println("ACCIONES ESPECIALES");
        for (Personaje p : personajes) {
            if (p instanceof Guerrero) {
                Guerrero g = (Guerrero) p;
                g.ejecutarGolpeEscudo(personajes.get(0)); // Ejemplo: ataca al primero
            } else if (p instanceof Arquero) {
                Arquero a = (Arquero) p;
                a.lluviaDeFlechas();
            } else if (p instanceof Mago) {
                Mago m = (Mago) p;
                m.escudoMagico();
            } else if (p instanceof Clerigo) {
                Clerigo c = (Clerigo) p;
                c.oraciones();
            }
        }
    }

    public void mostrarEstadoFinal() {
        System.out.println("ESTADO FINAL DE PERSONAJES");
        for (Personaje p : personajes) {
            System.out.println(p.toString());
            System.out.println("  ¿Está vivo?: " + (p.estaVivo() ? "Sí" : "No"));
        }
    }

    public int contarVivos() {
        int contador = 0;
        for (Personaje p : personajes) {
            if (p.estaVivo()) {
                contador++;
            }
        }
        return contador;
    }

    public void mostrarInfo() {
        System.out.println("\n*** INFORMACIÓN DEL JUEGO ***");
        System.out.println("Nombre: " + nombreJuego);
        System.out.println("Total de personajes: " + personajes.size());
        System.out.println("Personajes vivos: " + contarVivos());
        System.out.println("Turno actual: " + turnoActual);
    }
}