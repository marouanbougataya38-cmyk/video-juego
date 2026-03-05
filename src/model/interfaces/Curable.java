package model.interfaces;

import model.personajes.model.Personaje;

/**
 * Interfaz para personajes que pueden curar a otros.
 * Representa la capacidad de sanación del personaje.
 */
public interface Curable {
    
    /**
     * Cura a un personaje objetivo.
     * @param objetivo Personaje a curar
     * @return true si la curación fue exitosa
     */
    boolean curar(Personaje objetivo);
    
    /**
     * Obtiene el poder de curación del personaje.
     * @return Valor de poder de curación
     */
    int getPoderCuracion();
}

