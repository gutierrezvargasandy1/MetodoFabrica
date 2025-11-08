package src.modelo;


public abstract class Personaje {
    protected String nombre;
    protected int vidaMaxima;
    protected int vidaActual;
    protected int ataque;
    protected int defensa;
    protected boolean defendiendo;
    protected String tipo;
    
    /**
     * @param nombre Nombre del personaje
     * @param vida Vida máxima del personaje
     * @param ataque Valor de ataque base
     * @param defensa Valor de defensa base
     */
    public Personaje(String nombre, int vida, int ataque, int defensa) {
        this.nombre = nombre;
        this.vidaMaxima = vida;
        this.vidaActual = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.defendiendo = false;
    }
    
    /**
     * Realiza un ataque básico contra un objetivo
     * @param objetivo Personaje que recibirá el ataque
     * @return Cantidad de daño infligido
     */
    public int atacar(Personaje objetivo) {
        // Si el objetivo está defendiendo, su defensa se duplica
        int defensaTotal = objetivo.defendiendo ? objetivo.defensa * 2 : objetivo.defensa;
        
        // Calcular daño (mínimo 0)
        int danio = Math.max(0, this.ataque - defensaTotal);
        
        // Aplicar daño al objetivo
        objetivo.recibirDanio(danio);
        
        return danio;
    }
    
    /**
     * Método abstracto para ataque especial
     * Cada clase hija debe implementar su propio ataque especial
     * @param objetivo Personaje que recibirá el ataque
     * @return Resultado del ataque con daño y nombre
     */
    public abstract ResultadoAtaque ataqueEspecial(Personaje objetivo);
    
    /**
     * Activa el modo defensa del personaje
     */
    public void defender() {
        this.defendiendo = true;
    }
    
    /**
     * Aplica daño al personaje
     * @param danio Cantidad de daño a recibir
     */
    public void recibirDanio(int danio) {
        this.vidaActual = Math.max(0, this.vidaActual - danio);
    }
    
    /**
     * Resetea el estado de defensa
     */
    public void resetearDefensa() {
        this.defendiendo = false;
    }
    
    /**
     * Verifica si el personaje está vivo
     * @return true si tiene vida, false si está derrotado
     */
    public boolean estaVivo() {
        return this.vidaActual > 0;
    }
    
    /**
     * Obtiene el icono del personaje (emoji)
     * @return String con el icono
     */
    public abstract String getIcono();
    
    // ========== GETTERS Y SETTERS ==========
    
    public String getNombre() {
        return nombre;
    }
    
    public int getVidaActual() {
        return vidaActual;
    }
    
    public int getVidaMaxima() {
        return vidaMaxima;
    }
    
    public int getAtaque() {
        return ataque;
    }
    
    public int getDefensa() {
        return defensa;
    }
    
    public boolean isDefendiendo() {
        return defendiendo;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    /**
     * Clase interna para representar el resultado de un ataque especial
     */
    public static class ResultadoAtaque {
        private int danio;
        private String nombreAtaque;
        
        public ResultadoAtaque(int danio, String nombreAtaque) {
            this.danio = danio;
            this.nombreAtaque = nombreAtaque;
        }
        
        public int getDanio() {
            return danio;
        }
        
        public String getNombreAtaque() {
            return nombreAtaque;
        }
    }
}