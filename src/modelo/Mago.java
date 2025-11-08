package src.modelo;

// Mago.java
// Paquete: modelo

/**
 * Clase Mago - Personaje especializado en magia
 * 
 * CARACTERÍSTICAS:
 * - Vida: 80 HP (baja)
 * - Ataque: 25 (alto)
 * - Defensa: 5 (muy baja)
 * 
 * ESTRATEGIA:
 * El mago es frágil pero tiene un gran poder ofensivo.
 * Su baja defensa lo hace vulnerable a ataques físicos,
 * pero compensa con daño mágico devastador.
 * 
 * ATAQUE ESPECIAL: Bola de Fuego
 * - Inflige 45 de daño fijo
 * - Ignora completamente la defensa del enemigo
 * - Ideal para romper defensas altas
 */
 class Mago extends Personaje {
    
    /**
     * Constructor del Mago
     * Inicializa al mago con sus estadísticas base
     * 
     * @param nombre Nombre que se le dará al mago
     */
    public Mago(String nombre) {
        // Llamar al constructor de la clase padre (Personaje)
        // Parámetros: nombre, vida, ataque, defensa
        super(nombre, 80, 25, 5);
        
        // Establecer el tipo de personaje
        this.tipo = "Mago";
    }
    
    /**
     * Implementación del ataque especial del Mago
     * 
     * BOLA DE FUEGO:
     * Este ataque lanza una poderosa esfera de fuego mágico
     * que causa daño fijo de 45 puntos, ignorando por completo
     * la defensa del objetivo.
     * 
     * Es especialmente efectivo contra enemigos con alta defensa,
     * como el Guerrero, ya que el daño mágico puro no puede
     * ser bloqueado.
     * 
     * @param objetivo Personaje que recibirá el ataque mágico
     * @return ResultadoAtaque con el daño infligido y nombre del ataque
     */
    @Override
    public ResultadoAtaque ataqueEspecial(Personaje objetivo) {
        // El mago canaliza su poder mágico
        // Daño fijo de 45 que ignora toda defensa
        int danioMagico = 45;
        
        // Aplicar el daño directamente (sin calcular defensa)
        objetivo.recibirDanio(danioMagico);
        
        // Retornar el resultado del ataque
        return new ResultadoAtaque(danioMagico, "Bola de Fuego");
    }
    
    /**
     * Obtiene el icono representativo del Mago
     * 
     * @return String con emoji de bola de cristal 🔮
     */
    @Override
    public String getIcono() {
        return "🔮";
    }
    
    /**
     * Método toString para representación en texto
     * Útil para debugging y logs
     * 
     * @return Descripción del mago
     */
    @Override
    public String toString() {
        return String.format("%s %s - Vida: %d/%d, Ataque: %d, Defensa: %d",
            getIcono(), getNombre(), getVidaActual(), getVidaMaxima(), 
            getAtaque(), getDefensa());
    }
}