package src.modelo;

/**
 * Clase Guerrero - Personaje con alta defensa y resistencia
 * Características: Alta vida, alta defensa, ataque medio
 * Ataque especial: Golpe Crítico (2.5x daño)
 */
 class Guerrero extends Personaje {
    
    /**
     * Constructor del Guerrero
     * @param nombre Nombre del guerrero
     */
    public Guerrero(String nombre) {
        // Llamar al constructor padre con stats específicos
        super(nombre, 120, 20, 15);
        this.tipo = "Guerrero";
    }
    
    /**
     * Implementación del ataque especial del Guerrero
     * Golpe Crítico: Ataque devastador con 2.5 veces el daño normal
     * @param objetivo Personaje que recibirá el ataque
     * @return Resultado del ataque
     */
    @Override
    public ResultadoAtaque ataqueEspecial(Personaje objetivo) {
        // Calcular daño crítico (2.5 veces el ataque)
        int critico = (int)(this.ataque * 2.5);
        int danio = Math.max(0, critico - objetivo.getDefensa());
        
        // Aplicar daño
        objetivo.recibirDanio(danio);
        
        return new ResultadoAtaque(danio, "Golpe Crítico");
    }
    
    /**
     * Obtiene el icono del Guerrero
     * @return Emoji de espada
     */
    @Override
    public String getIcono() {
        return "⚔️";
    }
}