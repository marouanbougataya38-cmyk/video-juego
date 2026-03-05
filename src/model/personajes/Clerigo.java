package model.personajes;

import model.interfaces.Curable;
import model.interfaces.Defendible;
import model.personajes.model.Personaje;
import model.personajes.model.PersonajeMagico;

/**
 * Clase concreta que representa a un Clerigo.
 * Clerigo es un personaje mágico que se especializa en curación
 * y también puede defender.
 * 
 * Implementa dos interfaces: Curable y Defendible.
 * Esta clase demuestra que una clase puede implementar múltiples interfaces.
 */
public class Clerigo extends PersonajeMagico implements Curable, Defendible {
    
    private String dios;
    private int poderCuracion;
    private int fe;
    
    /**
     * Constructor completo del Clerigo.
     */
    public Clerigo(String id, String nombre, int nivel, int salud, int saludMaxima,int mana, int manaMaximo, int inteligencia, String dios, int poderCuracion, int fe) {
        super(id, nombre, nivel, salud, saludMaxima, mana, manaMaximo, inteligencia);
        this.dios = dios;
        this.poderCuracion = poderCuracion;
        this.fe = fe;
    }
    
    /**
     * Constructor que genera UUID automáticamente.
     */
    public Clerigo(String nombre, int nivel, String dios, int poderCuracion) {
        super(nombre, nivel, 100, 100, 80, 80, 15);
        this.dios = dios;
        this.poderCuracion = poderCuracion;
        this.fe = 10;
    }
    
    
    public String getDios() {
        return dios;
    }
    
    public void setDios(String dios) {
        this.dios = dios;
    }
    
    public int getFe() {
        return fe;
    }
    
    public void setFe(int fe) {
        if (fe >= 0) {
            this.fe = fe;
        }
    }
    
    @Override
    public int getPoderCuracion() {
        return poderCuracion + (inteligencia / 2) + (fe / 3);
    }
    
    @Override
    public int getDefensa() {
        return (inteligencia / 2) + (fe / 2);
    }
    
    
    /**
     * Método propio del Clerigo: oraciones.
     * El clerigo ora para restaurar mana y fe.
     */
    public void oraciones() {
        System.out.println("\n" + nombre + " ora a " + dios + "...");
        regenerarMana(15);
        System.out.println("La fe de " + nombre + " se fortalece. Fe: " + fe);
    }
    
    /**
     * Método propio del Clerigo: smiteDivino.
     * Un ataque especial que causa daño sagrado al enemigo.
     * @param objetivo Personaje que recibe el smite
     */
    public void smiteDivino(Personaje objetivo) {
        if (tieneMana(20)) {
            consumirMana(20);
            int daño = inteligencia + (fe * 2);
            
            System.out.println("¡" + nombre + " invoca el PODER DIVINO de " + dios + "!");
            System.out.println("¡SMITE DIVINO caerá sobre " + objetivo.getNombre() + "!");
            
            objetivo.recibirDaño(daño);
            System.out.println("El enemigo recibe " + daño + " de daño sagrado.");
        }
    }
    
    
    @Override
    public void atacar(Personaje objetivo) {
        System.out.println("\n=== TURNO DE " + nombre.toUpperCase() + " ===");
        
        oraciones();
        
        smiteDivino(objetivo);
    }
    
    
    @Override
    public boolean curar(Personaje objetivo) {
        if (tieneMana(10)) {
            consumirMana(10);
            int curacion = getPoderCuracion();
            
            System.out.println("¡" + nombre + " invoca el poder curativo de " + dios + "!");
            System.out.println("¡" + objetivo.getNombre() + " recibe " + curacion + " puntos de vida!");
            
            objetivo.curar(curacion);
            return true;
        } else {
            System.out.println(nombre + " no tiene suficiente mana para curar.");
            return false;
        }
    }
    
    
    @Override
    public boolean defender() {
        System.out.println(nombre + " se protege con la fe de " + dios + "!");
        System.out.println("Defensa total: " + getDefensa());
        return true;
    }
}
    
