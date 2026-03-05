package model.personajes.model;

/**
 * Clase abstracta intermedia para personajes de tipo mágico.
 * Agrupa comportamiento común relacionado con habilidades mágicas.
 * Extiende de Personaje.
 */
public abstract class PersonajeMagico extends Personaje {
    
    protected int mana;
    protected int manaMaximo;
    protected int inteligencia;
    
    /**
     * Constructor completo.
     */
    public PersonajeMagico(String id, String nombre, int nivel, int salud, int saludMaxima,int mana, int manaMaximo, int inteligencia) {
        super(id, nombre, nivel, salud, saludMaxima);
        this.mana = mana;
        this.manaMaximo = manaMaximo;
        this.inteligencia = inteligencia;
    }
    
    /**
     * Constructor que genera UUID automáticamente.
     */
    public PersonajeMagico(String nombre, int nivel, int salud, int saludMaxima,int mana, int manaMaximo, int inteligencia) {
        super(nombre, nivel, salud, saludMaxima);
        this.mana = mana;
        this.manaMaximo = manaMaximo;
        this.inteligencia = inteligencia;
    }
    
    // Getters y Setters
    
    public int getMana() {
        return mana;
    }
    
    public void setMana(int mana) {
        if (mana >= 0 && mana <= manaMaximo) {
            this.mana = mana;
        } else if (mana < 0) {
            this.mana = 0;
        } else {
            this.mana = manaMaximo;
        }
    }
    
    public int getManaMaximo() {
        return manaMaximo;
    }
    
    public void setManaMaximo(int manaMaximo) {
        if (manaMaximo > 0) {
            this.manaMaximo = manaMaximo;
        }
    }
    
    public int getInteligencia() {
        return inteligencia;
    }
    
    public void setInteligencia(int inteligencia) {
        if (inteligencia >= 0) {
            this.inteligencia = inteligencia;
        }
    }
    
    /**
     * Método NO abstracto propio de PersonajeMagico.
     * Regenera mana del personaje.
     * @param cantidad Cantidad de mana a regenerar
     */
    public void regenerarMana(int cantidad) {
        if (cantidad > 0) {
            this.mana = Math.min(manaMaximo, this.mana + cantidad);
            System.out.println(nombre + " regenera mana. Mana actual: " + mana + "/" + manaMaximo);
        }
    }
    
    /**
     * Método NO abstracto propio de PersonajeMagico.
     * El personaje se concentra para aumentar su poder mágico.
     * @return Bonus de poder mágico obtenido
     */
    public int concentrarse() {
        int bonus = inteligencia / 2;
        System.out.println(nombre + " se concentra. Bonus de poder: +" + bonus);
        return bonus;
    }
    
    /**
     * Verifica si hay suficiente mana para lanzar un hechizo.
     * @param coste Costo de mana del hechizo
     * @return true si hay suficiente mana
     */
    public boolean tieneMana(int coste) {
        return mana >= coste;
    }
    
    /**
     * Consume mana para lanzar un hechizo.
     * @param coste Costo de mana del hechizo
     */
    protected void consumirMana(int coste) {
        if (tieneMana(coste)) {
            this.mana -= coste;
            System.out.println(nombre + " consume " + coste + " de mana. Mana restante: " + mana);
        } else {
            System.out.println(nombre + " no tiene suficiente mana para lanzar el hechizo.");
        }
    }
    
    @Override
    public String toString() {
        return super.toString() + ", mana=" + mana + "/" + manaMaximo + ", inteligencia=" + inteligencia + '}';
    }
}

