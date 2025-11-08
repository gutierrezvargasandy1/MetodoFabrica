package src.vista;

import src.modelo.Personaje;
import src.modelo.PersonajeFactory;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Interfaz gráfica del juego usando Swing (Java puro)
 * Demuestra el uso del Patrón Factory en un juego interactivo
 */
public class VentanaJuego extends JFrame {

    // Componentes de la interfaz
    private JPanel panelSeleccion;
    private JPanel panelCombate;

    // Personajes del juego
    private Personaje jugador;
    private Personaje enemigo;
    private String tipoSeleccionado;

    // Tarjeta seleccionada
    private JPanel tarjetaSeleccionada = null;

    // Componentes del panel de combate
    private JLabel lblNombreJugador, lblNombreEnemigo;
    private JLabel lblIconoJugador, lblIconoEnemigo;
    private JProgressBar barraVidaJugador, barraVidaEnemigo;
    private JLabel lblVidaJugador, lblVidaEnemigo;
    private JTextArea areaLog;
    private JButton btnAtacar, btnDefender, btnEspecial;
    private JButton btnIniciar, btnReiniciar;

    // Colores modernos
    private final Color COLOR_FONDO_PRINCIPAL = new Color(26, 32, 44);
    private final Color COLOR_ACENTO = new Color(139, 69, 255);
    private final Color COLOR_SECUNDARIO = new Color(99, 102, 241);
    private final Color COLOR_EXITO = new Color(72, 187, 120);
    private final Color COLOR_PELIGRO = new Color(239, 68, 68);
    private final Color COLOR_ADVERTENCIA = new Color(246, 173, 85);

    public VentanaJuego() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("🎮 Fantasy Combat - Patrón Factory 🎮");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(false);
        getContentPane().setBackground(COLOR_FONDO_PRINCIPAL);
    }

    private void inicializarComponentes() {
        crearPanelSeleccion();
        crearPanelCombate();
        add(panelSeleccion, BorderLayout.CENTER);
        panelCombate.setVisible(false);
    }

    private void crearPanelSeleccion() {
        panelSeleccion = new JPanel();
        panelSeleccion.setLayout(new BorderLayout(20, 20));
        panelSeleccion.setBackground(COLOR_FONDO_PRINCIPAL);
        panelSeleccion.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Título con efecto gradiente
        JLabel titulo = new JLabel("⚔️ SELECCIONA TU HÉROE ⚔️", SwingConstants.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, COLOR_ACENTO, getWidth(), 0, COLOR_SECUNDARIO);
                g2.setPaint(gradient);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(getText(), x, y);
            }
        };
        titulo.setFont(new Font("Arial Black", Font.BOLD, 32));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panelSeleccion.add(titulo, BorderLayout.NORTH);

        // Panel de explicación con diseño moderno
        JPanel panelExplicacion = new JPanel(new BorderLayout());
        panelExplicacion.setBackground(new Color(45, 55, 72));
        panelExplicacion.setBorder(createRoundedBorder(15, new Color(74, 85, 104)));
        panelExplicacion.setBorder(BorderFactory.createCompoundBorder(
            createRoundedBorder(15, new Color(74, 85, 104)),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblExplicacionTitulo = new JLabel("📚 PATRÓN FACTORY - EXPLICACIÓN", SwingConstants.CENTER);
        lblExplicacionTitulo.setFont(new Font("Arial Black", Font.BOLD, 18));
        lblExplicacionTitulo.setForeground(COLOR_ACENTO);
        lblExplicacionTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));

        JTextArea txtExplicacion = new JTextArea(
                "Este patrón permite crear objetos sin especificar su clase exacta.\n\n" +
                "• Cada personaje tiene estadísticas y habilidades únicas\n" +
                "• El Factory se encarga de crear los objetos correctos\n" +
                "• ¡Elige sabiamente y demuestra tu estrategia en combate!"
        );
        txtExplicacion.setWrapStyleWord(true);
        txtExplicacion.setLineWrap(true);
        txtExplicacion.setOpaque(false);
        txtExplicacion.setEditable(false);
        txtExplicacion.setFont(new Font("Arial", Font.PLAIN, 14));
        txtExplicacion.setForeground(Color.WHITE);
        txtExplicacion.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelExplicacion.add(lblExplicacionTitulo, BorderLayout.NORTH);
        panelExplicacion.add(txtExplicacion, BorderLayout.CENTER);
        panelSeleccion.add(panelExplicacion, BorderLayout.CENTER);

        // Panel personajes
        JPanel panelPersonajes = new JPanel(new GridLayout(1, 3, 25, 0));
        panelPersonajes.setBackground(COLOR_FONDO_PRINCIPAL);
        panelPersonajes.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        panelPersonajes.add(crearTarjetaPersonaje("guerrero", "⚔️", "GUERRERO",
                "Fuerza Bruta", "Alta Vida\nAtaque Moderado\nDefensa Sólida", COLOR_PELIGRO));
        panelPersonajes.add(crearTarjetaPersonaje("mago", "🔮", "MAGO", 
                "Poder Arcano", "Vida Baja\nAtaque Alto\nMagia Poderosa", COLOR_ACENTO));
        panelPersonajes.add(crearTarjetaPersonaje("arquero", "🏹", "ARQUERO",
                "Precisión Letal", "Vida Media\nAtaque Muy Alto\nMovimiento Ágil", COLOR_EXITO));

        panelSeleccion.add(panelPersonajes, BorderLayout.SOUTH);

        // Botón iniciar con diseño moderno
        JPanel panelBoton = new JPanel(new FlowLayout());
        panelBoton.setBackground(COLOR_FONDO_PRINCIPAL);
        panelBoton.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        btnIniciar = new JButton("🚀 INICIAR COMBATE") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gradient = new GradientPaint(0, 0, COLOR_ACENTO, getWidth(), 0, COLOR_SECUNDARIO);
                g2.setPaint(gradient);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                super.paintComponent(g);
            }
        };
        btnIniciar.setFont(new Font("Arial Black", Font.BOLD, 18));
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setBorder(createRoundedBorder(25, Color.WHITE));
        btnIniciar.setContentAreaFilled(false);
        btnIniciar.setFocusPainted(false);
        btnIniciar.setPreferredSize(new Dimension(250, 50));
        btnIniciar.setEnabled(false);
        btnIniciar.addActionListener(e -> iniciarJuego());
        
        panelBoton.add(btnIniciar);
        panelSeleccion.add(panelBoton, BorderLayout.EAST);
    }

    private JPanel crearTarjetaPersonaje(String tipo, String icono, String nombre, String subtitulo, String stats, Color colorAcento) {
        JPanel tarjeta = new JPanel(new BorderLayout(10, 10));
        tarjeta.setBackground(new Color(45, 55, 72));
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            createRoundedBorder(20, new Color(74, 85, 104)),
            new EmptyBorder(20, 15, 20, 15)
        ));
        tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tarjeta.setPreferredSize(new Dimension(250, 300));

        // Icono del personaje
        JLabel lblIcono = new JLabel(icono, SwingConstants.CENTER);
        lblIcono.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        lblIcono.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // Nombre y subtítulo
        JPanel panelTexto = new JPanel();
        panelTexto.setLayout(new BoxLayout(panelTexto, BoxLayout.Y_AXIS));
        panelTexto.setOpaque(false);

        JLabel lblNombre = new JLabel(nombre, SwingConstants.CENTER);
        lblNombre.setFont(new Font("Arial Black", Font.BOLD, 22));
        lblNombre.setForeground(colorAcento);
        lblNombre.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel(subtitulo, SwingConstants.CENTER);
        lblSubtitulo.setFont(new Font("Arial", Font.ITALIC, 12));
        lblSubtitulo.setForeground(Color.LIGHT_GRAY);
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Estadísticas
        JTextArea areaStats = new JTextArea(stats);
        areaStats.setEditable(false);
        areaStats.setFont(new Font("Arial", Font.BOLD, 13));
        areaStats.setBackground(new Color(55, 65, 81));
        areaStats.setForeground(Color.WHITE);
        areaStats.setBorder(BorderFactory.createCompoundBorder(
            createRoundedBorder(10, colorAcento),
            new EmptyBorder(10, 10, 10, 10)
        ));
        areaStats.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelTexto.add(lblNombre);
        panelTexto.add(Box.createRigidArea(new Dimension(0, 5)));
        panelTexto.add(lblSubtitulo);
        panelTexto.add(Box.createRigidArea(new Dimension(0, 15)));
        panelTexto.add(areaStats);

        tarjeta.add(lblIcono, BorderLayout.NORTH);
        tarjeta.add(panelTexto, BorderLayout.CENTER);

        tarjeta.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                seleccionarTarjeta(tarjeta, tipo, colorAcento);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                if (tarjeta != tarjetaSeleccionada) {
                    tarjeta.setBorder(BorderFactory.createCompoundBorder(
                        createRoundedBorder(20, colorAcento),
                        new EmptyBorder(20, 15, 20, 15)
                    ));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (tarjeta != tarjetaSeleccionada) {
                    tarjeta.setBorder(BorderFactory.createCompoundBorder(
                        createRoundedBorder(20, new Color(74, 85, 104)),
                        new EmptyBorder(20, 15, 20, 15)
                    ));
                }
            }
        });

        return tarjeta;
    }

    private void seleccionarTarjeta(JPanel tarjeta, String tipo, Color colorAcento) {
        if (tarjetaSeleccionada != null) {
            tarjetaSeleccionada.setBorder(BorderFactory.createCompoundBorder(
                createRoundedBorder(20, new Color(74, 85, 104)),
                new EmptyBorder(20, 15, 20, 15)
            ));
        }
        tipoSeleccionado = tipo;
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
            createGlowBorder(20, colorAcento),
            new EmptyBorder(20, 15, 20, 15)
        ));
        tarjetaSeleccionada = tarjeta;
        btnIniciar.setEnabled(true);
        
        // Efecto de sonido simulado (podrías agregar audio real aquí)
        Toolkit.getDefaultToolkit().beep();
    }

    private Border createRoundedBorder(int radius, Color color) {
        return new Border() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.drawRoundRect(x, y, width - 1, height - 1, radius, radius);
                g2.dispose();
            }

            @Override
            public Insets getBorderInsets(Component c) {
                return new Insets(4, 4, 4, 4);
            }

            @Override
            public boolean isBorderOpaque() {
                return false;
            }
        };
    }

    private Border createGlowBorder(int radius, Color color) {
        return new Border() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Efecto de glow
                for (int i = 0; i < 3; i++) {
                    g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 100 - i * 30));
                    g2.setStroke(new BasicStroke(3 - i));
                    g2.drawRoundRect(x + i, y + i, width - 1 - i * 2, height - 1 - i * 2, radius, radius);
                }
                g2.dispose();
            }

            @Override
            public Insets getBorderInsets(Component c) {
                return new Insets(6, 6, 6, 6);
            }

            @Override
            public boolean isBorderOpaque() {
                return false;
            }
        };
    }

    private void crearPanelCombate() {
        panelCombate = new JPanel(new BorderLayout(20, 20));
        panelCombate.setBackground(COLOR_FONDO_PRINCIPAL);
        panelCombate.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título del combate
        JLabel tituloCombate = new JLabel("⚔️ ARENA DE COMBATE ⚔️", SwingConstants.CENTER);
        tituloCombate.setFont(new Font("Arial Black", Font.BOLD, 28));
        tituloCombate.setForeground(Color.WHITE);
        tituloCombate.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panelCombate.add(tituloCombate, BorderLayout.NORTH);

        // Panel Arena
        JPanel panelArena = new JPanel(new GridLayout(1, 2, 30, 0));
        panelArena.setBackground(COLOR_FONDO_PRINCIPAL);
        panelArena.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        panelArena.add(crearPanelCombatiente(true));
        panelArena.add(crearPanelCombatiente(false));

        // Panel controles
        JPanel panelControles = new JPanel(new GridLayout(1, 3, 15, 0));
        panelControles.setBackground(COLOR_FONDO_PRINCIPAL);
        panelControles.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));
        
        btnAtacar = crearBotonAccion("⚔️ ATAQUE", COLOR_PELIGRO);
        btnDefender = crearBotonAccion("🛡️ DEFENSA", new Color(59, 130, 246));
        btnEspecial = crearBotonAccion("✨ HABILIDAD", COLOR_ACENTO);

        btnAtacar.addActionListener(e -> accionJugador("atacar"));
        btnDefender.addActionListener(e -> accionJugador("defender"));
        btnEspecial.addActionListener(e -> accionJugador("especial"));

        panelControles.add(btnAtacar);
        panelControles.add(btnDefender);
        panelControles.add(btnEspecial);

        // Área de log con diseño mejorado
        JPanel panelLog = new JPanel(new BorderLayout());
        panelLog.setBackground(COLOR_FONDO_PRINCIPAL);
        
        JLabel lblLog = new JLabel("📜 REGISTRO DE BATALLA");
        lblLog.setFont(new Font("Arial Black", Font.BOLD, 16));
        lblLog.setForeground(Color.WHITE);
        lblLog.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        areaLog = new JTextArea(8, 40);
        areaLog.setEditable(false);
        areaLog.setFont(new Font("Consolas", Font.BOLD, 12));
        areaLog.setBackground(new Color(30, 41, 59));
        areaLog.setForeground(Color.WHITE);
        areaLog.setBorder(BorderFactory.createCompoundBorder(
            createRoundedBorder(10, new Color(74, 85, 104)),
            new EmptyBorder(15, 15, 15, 15)
        ));
        areaLog.setLineWrap(true);
        areaLog.setWrapStyleWord(true);
        
        JScrollPane scrollLog = new JScrollPane(areaLog);
        scrollLog.setBorder(null);
        scrollLog.getViewport().setBackground(new Color(30, 41, 59));
        
        panelLog.add(lblLog, BorderLayout.NORTH);
        panelLog.add(scrollLog, BorderLayout.CENTER);

        // Panel inferior con botones
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(COLOR_FONDO_PRINCIPAL);
        
        btnReiniciar = new JButton("🔄 NUEVA PARTIDA");
        btnReiniciar.setFont(new Font("Arial Black", Font.BOLD, 14));
        btnReiniciar.setBackground(COLOR_EXITO);
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.setBorder(createRoundedBorder(15, Color.WHITE));
        btnReiniciar.setFocusPainted(false);
        btnReiniciar.setPreferredSize(new Dimension(180, 40));
        btnReiniciar.addActionListener(e -> reiniciarJuego());
        
        panelInferior.add(panelControles, BorderLayout.CENTER);
        panelInferior.add(btnReiniciar, BorderLayout.EAST);

        panelCombate.add(panelArena, BorderLayout.CENTER);
        panelCombate.add(panelLog, BorderLayout.SOUTH);
        panelCombate.add(panelInferior, BorderLayout.EAST);
    }

    private JButton crearBotonAccion(String texto, Color colorBase) {
        return new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(colorBase.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(colorBase.brighter());
                } else {
                    g2.setColor(colorBase);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }
        };
    }

    private JPanel crearPanelCombatiente(boolean esJugador) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
            createRoundedBorder(25, esJugador ? COLOR_EXITO : COLOR_PELIGRO),
            new EmptyBorder(20, 20, 20, 20)
        ));
        panel.setBackground(new Color(45, 55, 72, 200));

        Color colorBorde = esJugador ? COLOR_EXITO : COLOR_PELIGRO;

        if (esJugador) {
            lblNombreJugador = crearEtiquetaCombatiente("Jugador", Color.WHITE);
            lblIconoJugador = crearEtiquetaIcono("⚔️");
            barraVidaJugador = crearBarraVida();
            lblVidaJugador = crearEtiquetaCombatiente("100 HP", colorBorde);

            panel.add(lblNombreJugador);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(lblIconoJugador);
            panel.add(Box.createRigidArea(new Dimension(0, 15)));
            panel.add(barraVidaJugador);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
            panel.add(lblVidaJugador);
        } else {
            lblNombreEnemigo = crearEtiquetaCombatiente("Enemigo", Color.WHITE);
            lblIconoEnemigo = crearEtiquetaIcono("👾");
            barraVidaEnemigo = crearBarraVida();
            lblVidaEnemigo = crearEtiquetaCombatiente("100 HP", colorBorde);

            panel.add(lblNombreEnemigo);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(lblIconoEnemigo);
            panel.add(Box.createRigidArea(new Dimension(0, 15)));
            panel.add(barraVidaEnemigo);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
            panel.add(lblVidaEnemigo);
        }

        return panel;
    }

    private JLabel crearEtiquetaCombatiente(String texto, Color color) {
        JLabel lbl = new JLabel(texto, SwingConstants.CENTER);
        lbl.setFont(new Font("Arial Black", Font.BOLD, 18));
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;
    }

    private JLabel crearEtiquetaIcono(String icono) {
        JLabel lbl = new JLabel(icono, SwingConstants.CENTER);
        lbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        lbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        return lbl;
    }

    private JProgressBar crearBarraVida() {
        JProgressBar barra = new JProgressBar(0, 100);
        barra.setValue(100);
        barra.setStringPainted(true);
        barra.setForeground(COLOR_EXITO);
        barra.setBackground(new Color(74, 85, 104));
        barra.setAlignmentX(Component.CENTER_ALIGNMENT);
        barra.setPreferredSize(new Dimension(200, 25));
        barra.setBorder(BorderFactory.createEmptyBorder());
        barra.setFont(new Font("Arial", Font.BOLD, 12));
        return barra;
    }

    private void iniciarJuego() {
        jugador = PersonajeFactory.crearPersonaje(tipoSeleccionado, "Jugador");
        enemigo = PersonajeFactory.crearEnemigoAleatorio();

        // Efecto de transición
        panelSeleccion.setVisible(false);
        remove(panelSeleccion);
        add(panelCombate, BorderLayout.CENTER);
        panelCombate.setVisible(true);

        // Actualizar interfaz con los personajes
        lblNombreJugador.setText(jugador.getNombre() + " (" + jugador.getTipo().toUpperCase() + ")");
        lblIconoJugador.setText(jugador.getIcono());
        lblNombreEnemigo.setText(enemigo.getNombre() + " (" + enemigo.getTipo().toUpperCase() + ")");
        lblIconoEnemigo.setText(enemigo.getIcono());

        actualizarBarrasVida();
        agregarLog("🎯 ¡COMIENZA EL COMBATE!");
        agregarLog("💥 " + jugador.getNombre() + " vs " + enemigo.getNombre());
        agregarLog("=".repeat(50));

        revalidate();
        repaint();
    }

    private void accionJugador(String accion) {
        if (!jugador.estaVivo() || !enemigo.estaVivo()) return;

        jugador.resetearDefensa();
        enemigo.resetearDefensa();

        int danio;
        switch (accion) {
            case "atacar":
                danio = jugador.atacar(enemigo);
                agregarLog("⚔️ " + jugador.getNombre() + " ataca e inflige " + danio + " de daño");
                break;
            case "defender":
                jugador.defender();
                agregarLog("🛡️ " + jugador.getNombre() + " se prepara para defender");
                break;
            case "especial":
                Personaje.ResultadoAtaque resultado = jugador.ataqueEspecial(enemigo);
                agregarLog("✨ " + jugador.getNombre() + " usa " + resultado.getNombreAtaque() +
                        " e inflige " + resultado.getDanio() + " de daño");
                break;
        }

        actualizarBarrasVida();

        if (!enemigo.estaVivo()) {
            finalizarJuego(true);
            return;
        }

        Timer timer = new Timer(1500, e -> turnoEnemigo());
        timer.setRepeats(false);
        timer.start();
    }

    private void turnoEnemigo() {
        double accion = Math.random();

        if (accion < 0.5) {
            int danio = enemigo.atacar(jugador);
            agregarLog("⚔️ " + enemigo.getNombre() + " ataca e inflige " + danio + " de daño");
        } else if (accion < 0.8) {
            enemigo.defender();
            agregarLog("🛡️ " + enemigo.getNombre() + " se defiende");
        } else {
            Personaje.ResultadoAtaque resultado = enemigo.ataqueEspecial(jugador);
            agregarLog("✨ " + enemigo.getNombre() + " usa " + resultado.getNombreAtaque() +
                    " e inflige " + resultado.getDanio() + " de daño");
        }

        actualizarBarrasVida();

        if (!jugador.estaVivo()) {
            finalizarJuego(false);
        }
    }

    private void actualizarBarrasVida() {
        int vidaJugadorPct = (jugador.getVidaActual() * 100) / jugador.getVidaMaxima();
        int vidaEnemigoPct = (enemigo.getVidaActual() * 100) / enemigo.getVidaMaxima();

        barraVidaJugador.setValue(vidaJugadorPct);
        barraVidaEnemigo.setValue(vidaEnemigoPct);

        // Cambiar color de la barra según la vida
        barraVidaJugador.setForeground(getColorPorVida(vidaJugadorPct));
        barraVidaEnemigo.setForeground(getColorPorVida(vidaEnemigoPct));

        lblVidaJugador.setText(jugador.getVidaActual() + " / " + jugador.getVidaMaxima() + " HP");
        lblVidaEnemigo.setText(enemigo.getVidaActual() + " / " + enemigo.getVidaMaxima() + " HP");
    }

    private Color getColorPorVida(int porcentaje) {
        if (porcentaje > 60) return COLOR_EXITO;
        if (porcentaje > 30) return COLOR_ADVERTENCIA;
        return COLOR_PELIGRO;
    }

    private void agregarLog(String mensaje) {
        areaLog.append(mensaje + "\n");
        areaLog.setCaretPosition(areaLog.getDocument().getLength());
    }

    private void finalizarJuego(boolean victoria) {
        if (victoria) {
            agregarLog("🎉 ¡VICTORIA! " + jugador.getNombre() + " ha ganado el combate!");
            agregarLog("⭐ ¡Felicidades, héroe!");
        } else {
            agregarLog("💀 DERROTA... " + jugador.getNombre() + " ha sido vencido");
            agregarLog("😞 Mejor suerte la próxima vez");
        }
        agregarLog("=".repeat(50));

        btnAtacar.setEnabled(false);
        btnDefender.setEnabled(false);
        btnEspecial.setEnabled(false);
    }

    private void reiniciarJuego() {
        dispose();
        new VentanaJuego().setVisible(true);
    }
}