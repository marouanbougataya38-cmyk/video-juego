package model.personajes;

import model.interfaces.Magico;
import model.personajes.model.Personaje;
import model.personajes.model.PersonajeMagico;

/**
 * Clase concreta que representa a un Mago.
 */
public class Mago extends PersonajeMagico implements Magico {
    private String elemento;
    private int poderMagico;

    public Mago(String id, String nombre, int nivel, int salud, int saludMaxima,
                int mana, int manaMaximo, int inteligencia, String elemento, int poderMagico) {
        super(id, nombre, nivel, salud, saludMaxima, mana, manaMaximo, inteligencia);
        this.elemento = elemento;
        this.poderMagico = poderMagico;
    }

    public Mago(String nombre, int nivel, String elemento, int poderMagico) {
        super(nombre, nivel, 80, 80, 100, 100, 20);
        this.elemento = elemento;
        this.poderMagico = poderMagico;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

    @Override
    public int getPoderMagico() {
        return poderMagico + (inteligencia / 2);
    }

    @Override
    public int getCosteMana() {
        return 15;
    }

    public void bolaDeFuego(Personaje objetivo) {
        if (tieneMana(25)) {
            consumirMana(25);
            int daño = getPoderMagico() + (inteligencia * 2);
            if ("Fuego".equalsIgnoreCase(elemento)) {
                System.out.println(nombre + " lanza una BOLA DE FUEGO de " + elemento + "!");
                daño = (int) (daño * 1.5);
            } else {
                System.out.println(nombre + " lanza una BOLA DE FUEGO!");
            }
            objetivo.recibirDaño(daño);
            System.out.println("¡" + daño + " puntos de daño mágico!");
        }
    }

    public int escudoMagico() {
        concentrarse();
        int escudo = inteligencia + (poderMagico / 2);
        System.out.println(nombre + " crea un ESCUDO MÁGICO de " + escudo + " puntos!");
        return escudo;
    }

    @Override
    public void atacar(Personaje objetivo) {
        System.out.println("\n=== TURNO DE " + nombre.toUpperCase() + " ===");
        regenerarMana(5);
        concentrarse();
        lanzarHechizo(objetivo);
    }

    @Override
    public boolean lanzarHechizo(Personaje objetivo) {
        if (tieneMana(getCosteMana())) {
            consumirMana(getCosteMana());
            int daño = getPoderMagico();
            System.out.println(nombre + " lanza un hechizo de " + elemento + " a " + objetivo.getNombre() + "!");
            System.out.println("El hechizo causa " + daño + " puntos de daño mágico.");
            objetivo.recibirDaño(daño);
            return true;
        } else {
            System.out.println(nombre + " no tiene suficiente mana para lanzar hechizos.");
            return false;
        }
    }

    @Override
    public String toString() {
        return "Mago{" +
                "nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", salud=" + salud + "/" + saludMaxima +
                ", mana=" + mana + "/" + manaMaximo +
                ", inteligencia=" + inteligencia +
                ", elemento='" + elemento + '\'' +
                ", poderMagico=" + getPoderMagico() +
                '}';
    }
}