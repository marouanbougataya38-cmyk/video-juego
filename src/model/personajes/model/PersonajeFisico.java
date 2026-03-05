package model.personajes.model;

/**
 * Clase abstracta intermedia para personajes de tipo físico.
 * Agrupa comportamiento común relacionado con ataques físicos.
 * Extiende de Personaje.
 */
public abstract class PersonajeFisico extends Personaje {
    
    protected int fuerza;
    protected int armadura;
    
    /**
     * Constructor completo.
     */
    public PersonajeFisico(String id, String nombre, int nivel, int salud, int saludMaxima, int fuerza, int armadura) {
        super(id, nombre, nivel, salud, saludMaxima);
        this.fuerza = fuerza;
        this.armadura = armadura;
    }
    
    /**
     * Constructor que genera UUID automáticamente.
     */
    public PersonajeFisico(String nombre, int nivel, int salud, int saludMaxima, int fuerza, int armadura) {
        super(nombre, nivel, salud, saludMaxima);
        this.fuerza = fuerza;
        this.armadura = armadura;
    }
    
    // Getters y Setters
    
    public int getFuerza() {
        return fuerza;
    }
    
    public void setFuerza(int fuerza) {
        if (fuerza >= 0) {
            this.fuerza = fuerza;
        }
    }
    
    public int getArmadura() {
        return armadura;
    }
    
    public void setArmadura(int armadura) {
        if (armadura >= 0) {
            this.armadura = armadura;
        }
    }
    
    /**
     * Método NO abstracto propio de PersonajeFisico.
     * Simula cargar energía para un ataque especial.
     * @return Integer que representa la carga acumulada
     */
    public int cargarAtaque() {
        int carga = fuerza * 2;
        System.out.println(nombre + " carga energía para el siguiente ataque. Carga: " + carga);
        return carga;
    }
    
    /**
     * Método NO abstracto propio de PersonajeFisico.
     * Realiza un golpe básico físico.
     * @return Daño causado por el golpe básico
     */
    public int golpeBasico() {
        int daño = Math.max(1, fuerza - (armadura / 4));
        System.out.println(nombre + " realiza un golpe básico. Daño: " + daño);
        return daño;
    }
    
    /**
     * Método para calcular el daño físico reducible por armadura.
     * @param dañoBase Daño base del ataque
     * @return Daño real después de aplicar armadura
     */
    protected int calcularDañoFisico(int dañoBase) {
        int reducción = armadura / 3;
        return Math.max(1, dañoBase - reducción);
    }
    
    @Override
    public String toString() {
        return super.toString() + ", fuerza=" + fuerza + ", armadura=" + armadura + '}';
    }
}

