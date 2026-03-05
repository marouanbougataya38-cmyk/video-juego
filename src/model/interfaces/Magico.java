package model.interfaces;

import model.personajes.model.Personaje;
/**
 * Interfaz para personajes que pueden lanzar hechizos.
 * Representa la capacidad mágica del personaje.
 */
public interface Magico {
    
    /**
     * Lanza un hechizo a un personaje objetivo.
     * @param objetivo Personaje que recibe el hechizo
     * @return true si el hechizo fue lanzado exitosamente
     */
    boolean lanzarHechizo(Personaje objetivo);
    
    /**
     * Obtiene el poder mágico del personaje.
     * @return Valor de poder mágico
     */
    int getPoderMagico();
    
    /**
     * Obtiene el costo de mana del hechizo más básico.
     * @return Costo de mana
     */
    int getCosteMana();
}

