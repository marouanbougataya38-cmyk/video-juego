package model.interfaces;

/**
 * Interfaz para personajes que pueden defender.
 */
public interface Defendible {
    boolean defender();
    int getDefensa();
    
    default int calcularReducción(int daño) {
        return daño / 2;
    }
}