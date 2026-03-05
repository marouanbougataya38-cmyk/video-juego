package model.interfaces;

/**
 * Interfaz para personajes que pueden ocultarse.
 * Representa la capacidad de sigilo del personaje.
 */
public interface Sigiloso {
    
    /**
     * El personaje se oculta para pasar desapercibido.
     * @return true si la ocultación fue exitosa
     */
    boolean ocultar();
    
    /**
     * Obtiene el nivel de sigilo del personaje.
     * @return Valor de sigilo
     */
    int getSigilo();
    
    /**
     * Verifica si el personaje está actualmente oculto.
     * @return true si está oculto
     */
    boolean isOculto();
    
    /**
     * Sale del modo sigilo.
     */
    default void salirDeSigilo() {
        System.out.println("El personaje sale del modo sigilo.");
    }
}

