package src;
// Main.java
// Clase principal del programa

import javax.swing.SwingUtilities;

import src.modelo.Personaje;
import src.modelo.PersonajeFactory;
import src.vista.VentanaJuego;

/**
 * Clase Main - Punto de entrada del programa
 * Demuestra el uso del Patrón Factory en un juego de combate
 */
public class Main {
    
    /**
     * Método principal
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        // Mostrar información en consola
        System.out.println("===========================================");
        System.out.println("  PATRÓN FACTORY - JUEGO DE COMBATE");
        System.out.println("===========================================");
        System.out.println();
        System.out.println("📚 DEMOSTRACIÓN DEL PATRÓN FACTORY");
        System.out.println();
        System.out.println("El patrón Factory permite crear objetos sin");
        System.out.println("especificar la clase exacta del objeto.");
        System.out.println();
        
        // Ejemplo de uso del patrón Factory en consola
        demostrarPatternFactory();
        
        System.out.println();
        System.out.println("🎮 Iniciando interfaz gráfica...");
        System.out.println();
        
        // Iniciar la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            VentanaJuego ventana = new VentanaJuego();
            ventana.setVisible(true);
        });
    }
    
    /**
     * Demuestra el uso del Patrón Factory en consola
     */
    private static void demostrarPatternFactory() {
        System.out.println("--- EJEMPLO DE USO DEL FACTORY ---");
        System.out.println();
        
        // USAR LA FACTORY PARA CREAR PERSONAJES
        System.out.println("Creando personajes usando PersonajeFactory:");
        System.out.println();
        
        // Crear diferentes tipos de personajes
        Personaje guerrero = PersonajeFactory.crearPersonaje("guerrero", "Arthas");
        Personaje mago = PersonajeFactory.crearPersonaje("mago", "Merlin");
        Personaje arquero = PersonajeFactory.crearPersonaje("arquero", "Legolas");
        
        // Mostrar información de cada personaje
        mostrarInfoPersonaje(guerrero);
        mostrarInfoPersonaje(mago);
        mostrarInfoPersonaje(arquero);
        
        // Crear un enemigo aleatorio
        System.out.println("Creando enemigo aleatorio:");
        Personaje enemigo = PersonajeFactory.crearEnemigoAleatorio();
        mostrarInfoPersonaje(enemigo);
        
        System.out.println();
        System.out.println("✅ Factory Pattern demostrado exitosamente");
        System.out.println();
        System.out.println("VENTAJAS DEL PATRÓN:");
        System.out.println("  ✓ Código cliente no conoce clases concretas");
        System.out.println("  ✓ Una línea crea cualquier tipo de personaje");
        System.out.println("  ✓ Fácil agregar nuevos tipos de personajes");
        System.out.println("  ✓ Mantenimiento centralizado en la Factory");
        System.out.println();
    }
    
    /**
     * Muestra información de un personaje
     * @param p Personaje a mostrar
     */
    private static void mostrarInfoPersonaje(Personaje p) {
        System.out.println("  " + p.getIcono() + " " + p.getNombre() + " (" + p.getTipo() + ")");
        System.out.println("     Vida: " + p.getVidaMaxima());
        System.out.println("     Ataque: " + p.getAtaque());
        System.out.println("     Defensa: " + p.getDefensa());
        System.out.println();
    }
}


/*
 * ============================================
 * COMPARACIÓN: SIN FACTORY vs CON FACTORY
 * ============================================
 * 
 * ❌ SIN FACTORY (Código malo):
 * ------------------------------
 * 
 * public static Personaje crearPersonaje(String tipo, String nombre) {
 *     Personaje personaje = null;
 *     
 *     if (tipo.equals("guerrero")) {
 *         personaje = new Guerrero(nombre);
 *     } else if (tipo.equals("mago")) {
 *         personaje = new Mago(nombre);
 *     } else if (tipo.equals("arquero")) {
 *         personaje = new Arquero(nombre);
 *     }
 *     
 *     return personaje;
 * }
 * 
 * PROBLEMAS:
 * - Este código se repetiría en muchos lugares
 * - Difícil de mantener
 * - El código cliente conoce todas las clases
 * - Si agregamos un nuevo personaje, debemos modificar muchos archivos
 * 
 * 
 * ✅ CON FACTORY (Código bueno):
 * -------------------------------
 * 
 * Personaje p = PersonajeFactory.crearPersonaje("guerrero", "Héroe");
 * 
 * VENTAJAS:
 * - Una sola línea de código
 * - No necesitamos conocer las clases concretas
 * - Cambios centralizados en PersonajeFactory
 * - Fácil agregar nuevos tipos de personajes
 * - Código limpio y profesional
 * 
 * 
 * ============================================
 * PARA TU EXPOSICIÓN:
 * ============================================
 * 
 * 1. Explica el problema que resuelve el Factory
 * 2. Muestra el código sin Factory (Main.java comentarios)
 * 3. Muestra PersonajeFactory.java
 * 4. Demuestra el juego funcionando
 * 5. Explica las ventajas del patrón
 * 
 */