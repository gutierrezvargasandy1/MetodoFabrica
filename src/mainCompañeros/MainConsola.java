package src.mainCompañeros;

// MainConsola.java
// Versión del juego completamente en consola (sin interfaz gráfica)

import java.util.Scanner;

import src.modelo.Personaje;
import src.modelo.PersonajeFactory;

import java.util.Random;

/**
 * Versión del juego para ejecutar en consola
 * Perfecta para que tus compañeros puedan jugar sin necesidad de interfaz gráfica
 */
public class MainConsola {
    
    private static Scanner scanner = new Scanner(System.in);
    private static Random random = new Random();
    
    // Colores para la consola (opcional, funciona en la mayoría de terminales)
    private static final String RESET = "\u001B[0m";
    private static final String ROJO = "\u001B[31m";
    private static final String VERDE = "\u001B[32m";
    private static final String AMARILLO = "\u001B[33m";
    private static final String AZUL = "\u001B[34m";
    private static final String MORADO = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    
    public static void main(String[] args) {
        mostrarBanner();
        explicarPatronFactory();
        
        boolean jugarOtraVez = true;
        
        while (jugarOtraVez) {
            jugarPartida();
            jugarOtraVez = preguntarJugarOtraVez();
        }
        
        System.out.println("\n" + CYAN + "¡Gracias por jugar! ¡Hasta la próxima! 👋" + RESET);
        scanner.close();
    }
    
    /**
     * Muestra el banner del juego
     */
    private static void mostrarBanner() {
        limpiarPantalla();
        System.out.println(MORADO + "╔════════════════════════════════════════════════════════╗");
        System.out.println("║                                                        ║");
        System.out.println("║          🎮  PATRÓN FACTORY - JUEGO DE COMBATE  🎮     ║");
        System.out.println("║                                                        ║");
        System.out.println("╚════════════════════════════════════════════════════════╝" + RESET);
        System.out.println();
    }
    
    /**
     * Explica el patrón Factory
     */
    private static void explicarPatronFactory() {
        System.out.println(CYAN + "═══════════════════════════════════════════════════════════");
        System.out.println("📚 ¿QUÉ ES EL PATRÓN FACTORY?");
        System.out.println("═══════════════════════════════════════════════════════════" + RESET);
        System.out.println();
        System.out.println("El Patrón Factory es un patrón de diseño que permite crear");
        System.out.println("objetos sin especificar la clase exacta del objeto.");
        System.out.println();
        System.out.println(VERDE + "✅ VENTAJAS:" + RESET);
        System.out.println("  • Código más limpio y organizado");
        System.out.println("  • Fácil agregar nuevos tipos de personajes");
        System.out.println("  • No necesitas conocer todas las clases");
        System.out.println();
        System.out.println(AMARILLO + "En este juego:" + RESET);
        System.out.println("PersonajeFactory.crearPersonaje() crea Guerreros, Magos o Arqueros");
        System.out.println("sin que el código principal necesite saber cómo se crean.");
        System.out.println();
        esperarEnter();
    }
    
    /**
     * Juega una partida completa
     */
    private static void jugarPartida() {
        limpiarPantalla();
        mostrarBanner();
        
        // Seleccionar personaje usando el FACTORY
        Personaje jugador = seleccionarPersonaje();
        
        System.out.println();
        System.out.println(AMARILLO + "🎲 Creando enemigo aleatorio..." + RESET);
        pausa(1000);
        
        // Crear enemigo aleatorio usando el FACTORY
        Personaje enemigo = PersonajeFactory.crearEnemigoAleatorio();
        
        System.out.println(ROJO + "¡Ha aparecido un " + enemigo.getTipo() + "! " + enemigo.getIcono() + RESET);
        pausa(1000);
        
        // Mostrar información de combate
        mostrarInfoCombate(jugador, enemigo);
        esperarEnter();
        
        // Loop de combate
        int turno = 1;
        while (jugador.estaVivo() && enemigo.estaVivo()) {
            limpiarPantalla();
            System.out.println(MORADO + "═══════════════════ TURNO " + turno + " ═══════════════════" + RESET);
            System.out.println();
            
            mostrarEstado(jugador, enemigo);
            
            // Turno del jugador
            if (!turnoJugador(jugador, enemigo)) {
                break; // El jugador decidió rendirse
            }
            
            if (!enemigo.estaVivo()) {
                mostrarVictoria(jugador);
                break;
            }
            
            pausa(1500);
            
            // Turno del enemigo
            turnoEnemigo(enemigo, jugador);
            
            if (!jugador.estaVivo()) {
                mostrarDerrota(jugador);
                break;
            }
            
            turno++;
            esperarEnter();
        }
        
        mostrarEstadisticasFinales(jugador, enemigo);
    }
    
    /**
     * Selecciona el personaje del jugador usando el FACTORY
     */
    private static Personaje seleccionarPersonaje() {
        System.out.println(CYAN + "═══════════════════════════════════════════════════════════");
        System.out.println("⚔️  SELECCIONA TU PERSONAJE");
        System.out.println("═══════════════════════════════════════════════════════════" + RESET);
        System.out.println();
        
        System.out.println("1. ⚔️  GUERRERO");
        System.out.println("   Vida: 120 | Ataque: 20 | Defensa: 15");
        System.out.println("   Especial: Golpe Crítico (2.5x daño)");
        System.out.println();
        
        System.out.println("2. 🔮 MAGO");
        System.out.println("   Vida: 80  | Ataque: 25 | Defensa: 5");
        System.out.println("   Especial: Bola de Fuego (45 daño fijo)");
        System.out.println();
        
        System.out.println("3. 🏹 ARQUERO");
        System.out.println("   Vida: 90  | Ataque: 30 | Defensa: 8");
        System.out.println("   Especial: Flecha Múltiple (3 ataques)");
        System.out.println();
        
        int opcion = leerOpcion(1, 3, "Elige tu personaje (1-3): ");
        
        String tipo = "";
        switch (opcion) {
            case 1: tipo = "guerrero"; break;
            case 2: tipo = "mago"; break;
            case 3: tipo = "arquero"; break;
        }
        
        System.out.print("\n¿Cómo te llamas? ");
        String nombre = scanner.nextLine();
        if (nombre.trim().isEmpty()) {
            nombre = "Jugador";
        }
        
        // ¡AQUÍ SE USA EL PATRÓN FACTORY!
        Personaje personaje = PersonajeFactory.crearPersonaje(tipo, nombre);
        
        System.out.println();
        System.out.println(VERDE + "✅ " + personaje.getIcono() + " " + personaje.getNombre() + 
                         " el " + personaje.getTipo() + " está listo para el combate!" + RESET);
        
        return personaje;
    }
    
    /**
     * Muestra información del combate
     */
    private static void mostrarInfoCombate(Personaje jugador, Personaje enemigo) {
        System.out.println();
        System.out.println(AMARILLO + "⚔️  ¡COMIENZA EL COMBATE!  ⚔️" + RESET);
        System.out.println();
        System.out.println(VERDE + jugador.getIcono() + " " + jugador.getNombre() + 
                         " (" + jugador.getTipo() + ")" + RESET + "  VS  " + 
                         ROJO + enemigo.getIcono() + " " + enemigo.getNombre() + 
                         " (" + enemigo.getTipo() + ")" + RESET);
        System.out.println();
    }
    
    /**
     * Muestra el estado actual de los personajes
     */
    private static void mostrarEstado(Personaje jugador, Personaje enemigo) {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│ " + VERDE + jugador.getIcono() + " " + jugador.getNombre() + RESET);
        System.out.println("│ Vida: " + crearBarraVida(jugador) + " " + 
                         jugador.getVidaActual() + "/" + jugador.getVidaMaxima() + " HP");
        if (jugador.isDefendiendo()) {
            System.out.println("│ 🛡️  DEFENDIENDO");
        }
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│ " + ROJO + enemigo.getIcono() + " " + enemigo.getNombre() + RESET);
        System.out.println("│ Vida: " + crearBarraVida(enemigo) + " " + 
                         enemigo.getVidaActual() + "/" + enemigo.getVidaMaxima() + " HP");
        if (enemigo.isDefendiendo()) {
            System.out.println("│ 🛡️  DEFENDIENDO");
        }
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
    }
    
    /**
     * Crea una barra de vida visual
     */
    private static String crearBarraVida(Personaje personaje) {
        int porcentaje = (personaje.getVidaActual() * 100) / personaje.getVidaMaxima();
        int barras = porcentaje / 5; // 20 barras máximo
        
        StringBuilder barra = new StringBuilder();
        String color = porcentaje > 60 ? VERDE : porcentaje > 30 ? AMARILLO : ROJO;
        
        barra.append(color).append("[");
        for (int i = 0; i < 20; i++) {
            barra.append(i < barras ? "█" : "░");
        }
        barra.append("]").append(RESET);
        
        return barra.toString();
    }
    
    /**
     * Turno del jugador
     */
    private static boolean turnoJugador(Personaje jugador, Personaje enemigo) {
        jugador.resetearDefensa();
        enemigo.resetearDefensa();
        
        System.out.println(CYAN + "🎮 TU TURNO" + RESET);
        System.out.println();
        System.out.println("1. ⚔️  Atacar");
        System.out.println("2. 🛡️  Defender");
        System.out.println("3. ✨ Ataque Especial");
        System.out.println("4. 🏳️  Rendirse");
        System.out.println();
        
        int opcion = leerOpcion(1, 4, "Elige tu acción (1-4): ");
        System.out.println();
        
        switch (opcion) {
            case 1: // Atacar
                int danio = jugador.atacar(enemigo);
                System.out.println(VERDE + "💥 " + jugador.getNombre() + " ataca e inflige " + 
                                 danio + " de daño!" + RESET);
                break;
                
            case 2: // Defender
                jugador.defender();
                System.out.println(AZUL + "🛡️  " + jugador.getNombre() + 
                                 " se prepara para defender (defensa x2)" + RESET);
                break;
                
            case 3: // Ataque especial
                Personaje.ResultadoAtaque resultado = jugador.ataqueEspecial(enemigo);
                System.out.println(AMARILLO + "✨ " + jugador.getNombre() + " usa " + 
                                 resultado.getNombreAtaque() + "!" + RESET);
                System.out.println(AMARILLO + "💥 Inflige " + resultado.getDanio() + 
                                 " de daño total!" + RESET);
                break;
                
            case 4: // Rendirse
                System.out.println(ROJO + "\n🏳️  Te has rendido..." + RESET);
                return false;
        }
        
        return true;
    }
    
    /**
     * Turno del enemigo (IA simple)
     */
    private static void turnoEnemigo(Personaje enemigo, Personaje jugador) {
        System.out.println();
        System.out.println(ROJO + "👾 TURNO DEL ENEMIGO" + RESET);
        System.out.println();
        
        pausa(1000);
        
        double accion = random.nextDouble();
        
        if (accion < 0.5) {
            // Atacar (50% probabilidad)
            int danio = enemigo.atacar(jugador);
            System.out.println(ROJO + "💥 " + enemigo.getNombre() + " ataca e inflige " + 
                             danio + " de daño!" + RESET);
        } else if (accion < 0.8) {
            // Defender (30% probabilidad)
            enemigo.defender();
            System.out.println(ROJO + "🛡️  " + enemigo.getNombre() + 
                             " se defiende!" + RESET);
        } else {
            // Ataque especial (20% probabilidad)
            Personaje.ResultadoAtaque resultado = enemigo.ataqueEspecial(jugador);
            System.out.println(ROJO + "✨ " + enemigo.getNombre() + " usa " + 
                             resultado.getNombreAtaque() + "!" + RESET);
            System.out.println(ROJO + "💥 Inflige " + resultado.getDanio() + 
                             " de daño total!" + RESET);
        }
    }
    
    /**
     * Muestra mensaje de victoria
     */
    private static void mostrarVictoria(Personaje jugador) {
        System.out.println();
        System.out.println(VERDE + "═══════════════════════════════════════════════════════════");
        System.out.println("           🎉  ¡VICTORIA!  🎉");
        System.out.println("═══════════════════════════════════════════════════════════" + RESET);
        System.out.println();
        System.out.println(VERDE + "¡" + jugador.getNombre() + " ha ganado el combate!" + RESET);
        System.out.println("Vida restante: " + jugador.getVidaActual() + " HP");
        System.out.println();
    }
    
    /**
     * Muestra mensaje de derrota
     */
    private static void mostrarDerrota(Personaje jugador) {
        System.out.println();
        System.out.println(ROJO + "═══════════════════════════════════════════════════════════");
        System.out.println("           💀  DERROTA  💀");
        System.out.println("═══════════════════════════════════════════════════════════" + RESET);
        System.out.println();
        System.out.println(ROJO + jugador.getNombre() + " ha sido derrotado..." + RESET);
        System.out.println();
    }
    
    /**
     * Muestra estadísticas finales
     */
    private static void mostrarEstadisticasFinales(Personaje jugador, Personaje enemigo) {
        System.out.println(CYAN + "═══════════════════════════════════════════════════════════");
        System.out.println("📊 ESTADÍSTICAS FINALES");
        System.out.println("═══════════════════════════════════════════════════════════" + RESET);
        System.out.println();
        System.out.println(VERDE + jugador.getIcono() + " " + jugador.getNombre() + 
                         ": " + jugador.getVidaActual() + " HP" + RESET);
        System.out.println(ROJO + enemigo.getIcono() + " " + enemigo.getNombre() + 
                         ": " + enemigo.getVidaActual() + " HP" + RESET);
        System.out.println();
    }
    
    /**
     * Pregunta si quiere jugar otra vez
     */
    private static boolean preguntarJugarOtraVez() {
        System.out.println();
        System.out.print(AMARILLO + "¿Quieres jugar otra partida? (s/n): " + RESET);
        String respuesta = scanner.nextLine().trim().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
    }
    
    /**
     * Lee una opción válida del usuario
     */
    private static int leerOpcion(int min, int max, String mensaje) {
        int opcion = -1;
        boolean valido = false;
        
        while (!valido) {
            try {
                System.out.print(mensaje);
                opcion = Integer.parseInt(scanner.nextLine());
                
                if (opcion >= min && opcion <= max) {
                    valido = true;
                } else {
                    System.out.println(ROJO + "❌ Opción inválida. Elige entre " + 
                                     min + " y " + max + RESET);
                }
            } catch (NumberFormatException e) {
                System.out.println(ROJO + "❌ Por favor ingresa un número" + RESET);
            }
        }
        
        return opcion;
    }
    
    /**
     * Espera a que el usuario presione Enter
     */
    private static void esperarEnter() {
        System.out.println();
        System.out.print(AMARILLO + "Presiona Enter para continuar..." + RESET);
        scanner.nextLine();
    }
    
    /**
     * Pausa la ejecución
     */
    private static void pausa(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Limpia la pantalla (intenta, si no funciona, imprime líneas vacías)
     */
    private static void limpiarPantalla() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            // Si no funciona, imprimir líneas vacías
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }
}