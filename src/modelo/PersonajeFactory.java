package src.modelo;

import java.util.Random;

/**
 * PATRÓN FACTORY
 * 
 * Esta clase implementa el patrón de diseño Factory.
 * Proporciona un método estático para crear objetos Personaje
 * sin que el código cliente necesite conocer las clases específicas.
 * 
 * VENTAJAS:
 * - Encapsulación: Oculta la lógica de creación de objetos
 * - Flexibilidad: Fácil agregar nuevos tipos de personajes
 * - Mantenibilidad: Cambios centralizados en un solo lugar
 * - Código limpio: Una línea crea cualquier personaje
 */
public class PersonajeFactory {
    
    // Random para generar enemigos aleatorios
    private static final Random random = new Random();
    
    /**
     * Método Factory principal
     * Crea un personaje del tipo especificado sin que el cliente
     * necesite conocer las clases concretas (Guerrero, Mago, Arquero)
     * 
     * @param tipo Tipo de personaje a crear ("guerrero", "mago", "arquero")
     * @param nombre Nombre del personaje
     * @return Instancia del personaje creado
     * @throws IllegalArgumentException si el tipo no es válido
     */
    public static Personaje crearPersonaje(String tipo, String nombre) {
        // Normalizar tipo a minúsculas para evitar errores
        tipo = tipo.toLowerCase().trim();
        
        // Crear el personaje apropiado según el tipo
        switch (tipo) {
            case "guerrero":
                return new Guerrero(nombre);
                
            case "mago":
                return new Mago(nombre);
                
            case "arquero":
                return new Arquero(nombre);
                
            default:
                throw new IllegalArgumentException(
                    "Tipo de personaje no válido: " + tipo + 
                    ". Tipos válidos: guerrero, mago, arquero"
                );
        }
    }
    
    /**
     * Método auxiliar para crear un enemigo aleatorio
     * Útil para modos de juego automáticos
     * 
     * @return Personaje enemigo de tipo aleatorio
     */
    public static Personaje crearEnemigoAleatorio() {
        String[] tipos = {"guerrero", "mago", "arquero"};
        String tipoAleatorio = tipos[random.nextInt(tipos.length)];
        
        return crearPersonaje(tipoAleatorio, "Enemigo");
    }
    
    /**
     * Obtiene información de todos los tipos disponibles
     * Útil para mostrar opciones en la interfaz
     * 
     * @return Array de strings con los tipos disponibles
     */
    public static String[] obtenerTiposDisponibles() {
        return new String[]{"guerrero", "mago", "arquero"};
    }
    
    /**
     * Obtiene una descripción del tipo de personaje
     * 
     * @param tipo Tipo de personaje
     * @return Descripción del personaje
     */
    public static String obtenerDescripcion(String tipo) {
        tipo = tipo.toLowerCase().trim();
        
        switch (tipo) {
            case "guerrero":
                return "Alta defensa y resistencia. Ideal para combate prolongado.";
            case "mago":
                return "Alto poder mágico. Ataques devastadores pero frágil.";
            case "arquero":
                return "Ataques múltiples a distancia. Alto daño pero baja defensa.";
            default:
                return "Tipo desconocido";
        }
    }
    
    /**
     * Obtiene el icono del tipo de personaje
     * 
     * @param tipo Tipo de personaje
     * @return Icono (emoji) del personaje
     */
    public static String obtenerIcono(String tipo) {
        tipo = tipo.toLowerCase().trim();
        
        switch (tipo) {
            case "guerrero":
                return "⚔️";
            case "mago":
                return "🔮";
            case "arquero":
                return "🏹";
            default:
                return "❓";
        }
    }
}

/*
 * EJEMPLO DE USO DEL PATRÓN FACTORY:
 * 
 * ❌ SIN Factory (código malo):
 * -----------------------------------
 * Personaje personaje;
 * if (tipo.equals("guerrero")) {
 *     personaje = new Guerrero(nombre);
 * } else if (tipo.equals("mago")) {
 *     personaje = new Mago(nombre);
 * } else if (tipo.equals("arquero")) {
 *     personaje = new Arquero(nombre);
 * }
 * 
 * Problemas:
 * - El código cliente debe conocer todas las clases
 * - Difícil de mantener si agregamos más personajes
 * - Código repetitivo en muchos lugares
 * 
 * 
 * ✅ CON Factory (código bueno):
 * -----------------------------------
 * Personaje personaje = PersonajeFactory.crearPersonaje(tipo, nombre);
 * 
 * Ventajas:
 * - Una sola línea de código
 * - No necesitamos conocer las clases concretas
 * - Fácil agregar nuevos tipos (solo modificamos la Factory)
 * - Código limpio y mantenible
 */