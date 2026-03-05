package model.personajes;

import model.interfaces.Movilizable;
import model.interfaces.Sigiloso;
import model.personajes.model.Personaje;
import model.personajes.model.PersonajeFisico;

/**
 * Clase concreta que representa a un Arquero.
 * Arquero es un personaje físico que se especializa en ataques a distancia,
 * tiene alta movilidad y capacidad de sigilo.
 * 
 * Implementa dos interfaces: Movilizable y Sigiloso.
 * Esta clase demuestra que una clase puede implementar múltiples interfaces.
 */
public class Arquero extends PersonajeFisico implements Movilizable, Sigiloso {
    
    private int agilidad;
    private boolean oculto;
    private int velocidadBase;
    
    /**
     * Constructor completo del Arquero.
     */
    public Arquero(String id, String nombre, int nivel, int salud, int saludMaxima,int fuerza, int armadura, int agilidad, boolean oculto, int velocidadBase) {
        super(id, nombre, nivel, salud, saludMaxima, fuerza, armadura);
        this.agilidad = agilidad;
        this.oculto = oculto;
        this.velocidadBase = velocidadBase;
    }
    
    /**
     * Constructor que genera UUID automáticamente.
     */
    public Arquero(String nombre, int nivel, int fuerza, int armadura, int agilidad, boolean oculto, int velocidadBase) {
        super(nombre, nivel, 100, 100, fuerza, armadura);
        this.agilidad = agilidad;
        this.oculto = oculto;
        this.velocidadBase = velocidadBase;
    }
    
    // Getters y Setters
    
    public int getAgilidad() {
        return agilidad;
    }
    
    public void setAgilidad(int agilidad) {
        if (agilidad >= 0) {
            this.agilidad = agilidad;
        }
    }
    
    // Implementación de la interfaz Movilizable
    
    @Override
    public boolean moverse() {
        int distancia = calcularDistancia();
        System.out.println(nombre + " se mueve rápidamente por el campo de batalla!");
        System.out.println("Distancia recorrida: " + distancia + " metros");
        return true;
    }
    
    @Override
    public int getVelocidad() {
        return velocidadBase + (agilidad / 2);
    }
    
    // Implementación de la interfaz Sigiloso
    
    @Override
    public boolean ocultar() {
        if (agilidad >= 10) {
            this.oculto = true;
            System.out.println(nombre + " se oculta entre las sombras!");
            System.out.println("Nivel de sigilo: " + getSigilo());
            return true;
        } else {
            System.out.println(nombre + " no tiene suficiente agilidad para ocultarse.");
            return false;
        }
    }
    
    @Override
    public int getSigilo() {
        return agilidad + (oculto ? 20 : 0);
    }
    
    @Override
    public boolean isOculto() {
        return oculto;
    }
    
    @Override
    public void salirDeSigilo() {
        this.oculto = false;
        System.out.println(nombre + " sale de las sombras y se muestra.");
    }
    
    // Métodos propios adicionales
    
    /**
     * Método propio del Arquero: dispararFlecha.
     * Dispara una flecha a un objetivo con posibilidad de crítico.
     * @param objetivo Personaje que recibe la flecha
     */
    public void dispararFlecha(Personaje objetivo) {
        System.out.println("\n" + nombre + " prepara su arco...");
        
        // Calcular si es un golpe crítico
        boolean esCritico = (agilidad * 2) > (50 + (objetivo.getNivel() * 5));
        int dañoBase = fuerza + (agilidad / 2);
        
        if (esCritico) {
            System.out.println("¡GOLPE CRÍTICO! ¡La flecha encuentra un punto vital!");
            dañoBase *= 2;
        }
        
        int dañoFinal = calcularDañoFisico(dañoBase);
        
        // Si está oculto, bonus de daño
        if (oculto) {
            System.out.println("¡Ataque desde las sombras! Daño aumentado.");
            dañoFinal = (int) (dañoFinal * 1.5);
        }
        
        System.out.println(nombre + " dispara una flecha a " + objetivo.getNombre() + "!");
        objetivo.recibirDaño(dañoFinal);
        
        // Sale de sigilo después de atacar
        if (oculto) {
            salirDeSigilo();
        }
    }
    
    /**
     * Método propio del Arquero: lluviaDeFlechas.
     * Llueva de flechas que afecta a múltiples enemigos.
     * @return Daño causado por la lluvia de flechas
     */
    public int lluviaDeFlechas() {
        int daño = (fuerza + agilidad) / 2;
        System.out.println(nombre + " dispara una LLUVIA DE FLECHAS!");
        System.out.println("Daño causado a todos los enemigos: " + daño);
        return daño;
    }
    
    // Implementación del método abstracto
    
    @Override
    public void atacar(Personaje objetivo) {
        System.out.println("\n=== TURNO DE " + nombre.toUpperCase() + " ===");
        
        // Si está oculto, mantenerse oculto
        if (oculto) {
            System.out.println(nombre + " permanece oculto, preparándose para atacar...");
        }
        
        // Carga su ataque
        cargarAtaque();
        
        // Ejecuta disparar flecha
        dispararFlecha(objetivo);
    }
    
    @Override
    public String toString() {
        return "Arquero{" + "Personaje";
    }
}
