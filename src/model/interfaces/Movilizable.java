package model.interfaces;

/**
 * Interfaz para personajes que pueden moverse.
 * Representa la capacidad de movimiento del personaje.
 */
public interface Movilizable {
    
    /**
     * El personaje se mueve a una nueva posición.
     * @return true si el movimiento fue exitoso
     */
    boolean moverse();
    
    /**
     * Obtiene la velocidad de movimiento del personaje.
     * @return Valor de velocidad
     */
    int getVelocidad();
    
    /**
     * Calcula la distancia que puede recorrer el personaje.
     * @return Distancia máxima de movimiento
     */
    default int calcularDistancia() {
        return getVelocidad() * 2;
    }
}

