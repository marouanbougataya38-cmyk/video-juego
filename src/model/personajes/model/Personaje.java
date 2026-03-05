package model.personajes.model;

import java.util.UUID;

/**
 * Clase abstracta base para todos los personajes.
 */
public abstract class Personaje {
    protected String id;
    protected String nombre;
    protected int nivel;
    protected int salud;
    protected int saludMaxima;

    /**
     * Constructor completo.
     */
    public Personaje(String id, String nombre, int nivel, int salud, int saludMaxima) {
        this.id = id;
        this.nombre = nombre;
        this.nivel = nivel;
        this.salud = salud;
        this.saludMaxima = saludMaxima;
    }

    /**
     * Constructor que genera un UUID automáticamente.
     */
    public Personaje(String nombre, int nivel, int salud, int saludMaxima) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.nivel = nivel;
        this.salud = salud;
        this.saludMaxima = saludMaxima;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        if (nivel >= 1) {
            this.nivel = nivel;
        }
    }

    public int getSalud() {
        return salud;
    }

    public void setSalud(int salud) {
        if (salud >= 0 && salud <= saludMaxima) {
            this.salud = salud;
        } else if (salud < 0) {
            this.salud = 0;
        } else {
            this.salud = saludMaxima;
        }
    }

    public int getSaludMaxima() {
        return saludMaxima;
    }

    public void setSaludMaxima(int saludMaxima) {
        if (saludMaxima > 0) {
            this.saludMaxima = saludMaxima;
        }
    }

    /**
     * Método para verificar si el personaje está vivo
     */
    public boolean estaVivo() {
        return this.salud > 0;
    }

    /**
     * Método abstracto que cada subclase debe implementar.
     */
    public abstract void atacar(Personaje objetivo);

    /**
     * Método para recibir daño.
     */
    public void recibirDaño(int daño) {
        if (daño > 0) {
            this.salud = Math.max(0, this.salud - daño);
            System.out.println(nombre + " recibe " + daño + " de daño. Salud actual: " + salud);
        }
    }

    /**
     * Método para curar al personaje.
     */
    public void curar(int cantidad) {
        if (cantidad > 0) {
            this.salud = Math.min(saludMaxima, this.salud + cantidad);
            System.out.println(nombre + " se cura " + cantidad + " puntos. Salud actual: " + salud);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Personaje personaje = (Personaje) obj;
        return id.equals(personaje.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public String toString() {
        return "Personaje{nombre='" + nombre + "', nivel=" + nivel + ", salud=" + salud + "/" + saludMaxima + "}";
    }
}