package src.modelo;

// Arquero.java
// Paquete: modelo

/**
 * Clase Arquero - Personaje especializado en ataques a distancia
 * 
 * CARACTERÍSTICAS:
 * - Vida: 90 HP (media)
 * - Ataque: 30 (muy alto)
 * - Defensa: 8 (baja)
 * 
 * ESTRATEGIA:
 * El arquero es un maestro del combate a distancia.
 * Tiene el ataque base más alto de todos los personajes,
 * pero su baja defensa lo hace vulnerable en combate directo.
 * 
 * ATAQUE ESPECIAL: Flecha Múltiple
 * - Dispara 3 flechas consecutivas
 * - Cada flecha hace daño normal (ataque - defensa)
 * - Daño total = 3 × (ataque - defensa del enemigo)
 * - Efectivo para acumulación rápida de daño
 */
 class Arquero extends Personaje {
    
    // Constante para el número de flechas en el ataque especial
    private static final int NUM_FLECHAS = 3;
    
    /**
     * Constructor del Arquero
     * Inicializa al arquero con sus estadísticas base
     * 
     * @param nombre Nombre que se le dará al arquero
     */
    public Arquero(String nombre) {
        // Llamar al constructor de la clase padre (Personaje)
        // Parámetros: nombre, vida, ataque, defensa
        super(nombre, 90, 30, 8);
        
        // Establecer el tipo de personaje
        this.tipo = "Arquero";
    }
    
    /**
     * Implementación del ataque especial del Arquero
     * 
     * FLECHA MÚLTIPLE:
     * El arquero dispara una ráfaga de 3 flechas en rápida sucesión.
     * Cada flecha causa daño normal (ataque - defensa del enemigo).
     * 
     * Este ataque es devastador contra enemigos con baja defensa,
     * pero menos efectivo contra tanques como el Guerrero.
     * 
     * Ejemplo de cálculo:
     * - Ataque del Arquero: 30
     * - Defensa del enemigo: 5
     * - Daño por flecha: 30 - 5 = 25
     * - Daño total: 25 × 3 = 75
     * 
     * @param objetivo Personaje que recibirá las flechas
     * @return ResultadoAtaque con el daño total y nombre del ataque
     */
    @Override
    public ResultadoAtaque ataqueEspecial(Personaje objetivo) {
        int danioTotal = 0;
        
        // Disparar múltiples flechas en secuencia
        for (int i = 0; i < NUM_FLECHAS; i++) {
            // Calcular daño de cada flecha
            // (ataque del arquero - defensa del objetivo)
            int danioPorFlecha = Math.max(0, this.ataque - objetivo.getDefensa());
            
            // Aplicar el daño de esta flecha
            objetivo.recibirDanio(danioPorFlecha);
            
            // Acumular el daño total
            danioTotal += danioPorFlecha;
        }
        
        // Retornar el resultado con el daño acumulado
        return new ResultadoAtaque(danioTotal, "Flecha Múltiple");
    }
    
    /**
     * Obtiene el icono representativo del Arquero
     * 
     * @return String con emoji de arco y flecha 🏹
     */
    @Override
    public String getIcono() {
        return "🏹";
    }
    
    /**
     * Obtiene el número de flechas del ataque especial
     * Útil para mostrar información en la interfaz
     * 
     * @return Número de flechas que dispara
     */
    public int getNumeroFlechas() {
        return NUM_FLECHAS;
    }
    
    /**
     * Método toString para representación en texto
     * Útil para debugging y logs
     * 
     * @return Descripción del arquero
     */
    @Override
    public String toString() {
        return String.format("%s %s - Vida: %d/%d, Ataque: %d, Defensa: %d",
            getIcono(), getNombre(), getVidaActual(), getVidaMaxima(), 
            getAtaque(), getDefensa());
    }
}