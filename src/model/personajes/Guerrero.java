package model.personajes;

import model.interfaces.Defendible;
import model.personajes.model.Personaje;
import model.personajes.model.PersonajeFisico;

/**
 * Clase concreta que representa a un Guerrero.
 */
public class Guerrero extends PersonajeFisico implements Defendible {
    private boolean escudoEquipado;
    private int puntosDeDefensa;

    /**
     * Constructor completo del Guerrero.
     */
    public Guerrero(String id, String nombre, int nivel, int salud, int saludMaxima,
                    int fuerza, int armadura, boolean escudoEquipado, int puntosDeDefensa) {
        super(id, nombre, nivel, salud, saludMaxima, fuerza, armadura);
        this.escudoEquipado = escudoEquipado;
        this.puntosDeDefensa = puntosDeDefensa;
    }

    /**
     * Constructor que genera UUID automáticamente.
     */
    public Guerrero(String nombre, int nivel, int fuerza, int armadura,
                    boolean escudoEquipado, int puntosDeDefensa) {
        super(nombre, nivel, 150, 150, fuerza, armadura);
        this.escudoEquipado = escudoEquipado;
        this.puntosDeDefensa = puntosDeDefensa;
    }

    /**
     * Constructor para clonar/demo de equals
     */
    public Guerrero(String id, String nombre, int nivel, int fuerza, int armadura,
                    boolean escudoEquipado, int puntosDeDefensa) {
        super(id, nombre, nivel, 150, 150, fuerza, armadura);
        this.escudoEquipado = escudoEquipado;
        this.puntosDeDefensa = puntosDeDefensa;
    }

    public boolean isEscudoEquipado() {
        return escudoEquipado;
    }

    public void setEscudoEquipado(boolean escudoEquipado) {
        this.escudoEquipado = escudoEquipado;
    }

    @Override
    public int getDefensa() {
        return puntosDeDefensa + (escudoEquipado ? 10 : 0) + (armadura / 2);
    }

    public void ejecutarGolpeEscudo(Personaje objetivo) {
        if (escudoEquipado) {
            int daño = calcularDañoFisico(fuerza + 5);
            System.out.println(nombre + " ejecuta un GOLPE DE ESCUDO contra " + objetivo.getNombre() + "!");
            objetivo.recibirDaño(daño);
            System.out.println("¡El enemigo ha sido aturdido!");
        } else {
            System.out.println(nombre + " no tiene un escudo equipado para ejecutar esta habilidad.");
        }
    }

    public int postaDeCombate() {
        int bonus = fuerza / 2;
        System.out.println(nombre + " entra en POSTA DE COMBATE. Ataque aumentado en +" + bonus);
        return bonus;
    }

    @Override
    public void atacar(Personaje objetivo) {
        System.out.println("\n=== TURNO DE " + nombre.toUpperCase() + " ===");
        cargarAtaque();
        int dañoBase = golpeBasico();
        if (nivel >= 5) {
            dañoBase += postaDeCombate();
        }
        int dañoFinal = calcularReducción(dañoBase);
        System.out.println(nombre + " ataca a " + objetivo.getNombre() + " con su espada!");
        objetivo.recibirDaño(dañoFinal);
    }

    @Override
    public boolean defender() {
        System.out.println(nombre + " se pone en posición defensiva!");
        System.out.println("Defensa total: " + getDefensa());
        return true;
    }

    @Override
    public String toString() {
        return "Guerrero{" +
                "nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", salud=" + salud + "/" + saludMaxima +
                ", fuerza=" + fuerza +
                ", armadura=" + armadura +
                ", escudo=" + escudoEquipado +
                ", defensa=" + getDefensa() +
                '}';
    }
}