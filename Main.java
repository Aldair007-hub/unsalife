import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public class Main extends JFrame {
    public static final Color COLOR_FONDO = new Color(190, 204, 222);
    public static final Color COLOR_PANEL = new Color(222, 230, 240);
    public static final Color COLOR_PRIMARIO = new Color(22, 52, 92);
    public static final Color COLOR_SECUNDARIO = new Color(32, 112, 136);
    public static final Color COLOR_SALIR = new Color(172, 45, 55);
    public static final Color COLOR_FILA_IMPAR = new Color(230, 237, 246);
    public static final Color COLOR_FONDO_BLOQUE = new Color(204, 216, 232);

    public static final Color COLOR_OK = new Color(21, 128, 61);
    public static final Color COLOR_ALERTA = new Color(192, 40, 40);
    public static final Color COLOR_AVISO = new Color(196, 106, 0);
    public static final Color COLOR_FONDO_OK = new Color(214, 240, 224);
    public static final Color COLOR_FONDO_ALERTA = new Color(255, 228, 228);
    public static final Color COLOR_FONDO_AVISO = new Color(255, 242, 215);

    public static final Font FUENTE_TITULO = new Font("SansSerif", Font.BOLD, 21);
    public static final Font FUENTE_VENTANA = new Font("SansSerif", Font.BOLD, 18);
    public static final Font FUENTE_SECCION = new Font("SansSerif", Font.BOLD, 15);
    public static final Font FUENTE_NEGRITA = new Font("SansSerif", Font.BOLD, 13);

    private Sesion sesion;
    private JFrame ventanaPrincipal;
    private JFrame ventanaGastos;
    private JFrame ventanaMetas;
    private JFrame ventanaActividades;
    private JFrame ventanaReportes;
    private JTextField txtNombre;
    private JTextField txtCorreo;
    private JButton btnIngresar;
    private JLabel lblSaludo;
    private JLabel lblFecha;
    private JLabel lblEstadoPrincipal;
    private JPanel panelEstadoPrincipal;
    private JTextField[][] celdasResumen;
    private JTextField[][] celdasAlertas;
    private static final int MAX_ALERTAS = 6;
    private JButton btnGastos;
    private JButton btnMetas;
    private JButton btnActividades;
    private JButton btnReportes;
    private JButton btnActualizar;
    private JButton btnSalir;
    private PanelFecha pfPresupuesto;
    private PanelFecha pfGasto;
    private PanelFecha pfDetalle;
    private JTextField txtLimite;
    private JTextField txtMonto;
    private JTextField txtDescripcionGasto;
    private JComboBox<String> cmbCategoria;
    private JButton btnCrearPresupuesto;
    private JButton btnRegistrarGasto;
    private JButton btnVerDetalle;
    private JButton btnVerTodos;
    private JButton btnVolverGastos;
    private JLabel lblEstadoGastos;
    private JLabel lblCondicionGastos;
    private JLabel lblTituloTablaGastos; 
    private JPanel panelEstadoGastos;
    private JPanel filaEstadoGastos1;
    private JPanel filaEstadoGastos2;
    private JTextField[] encabezadosGastos;
    private JTextField[][] celdasGastos;
    private static final int MAX_FILAS_GASTOS = 12;
    private JTextField txtTituloMeta;
    private JTextField txtMateria;
    private PanelFecha pfMeta;
    private JButton btnCrearMeta;
    private JComboBox<String> cmbMetas;
    private JTextField txtTituloTarea;
    private JTextField txtDescTarea;
    private PanelFecha pfTarea;
    private JButton btnAgregarTarea;
    private JComboBox<String> cmbTareas;
    private JButton btnCompletarTarea;
    private JCheckBox chkSoloPendientesTareas;
    private JLabel lblAvisoMetas;
    private JPanel panelAvisoMetas;
    private JTextField[][] celdasMetas;
    private JTextField[][] celdasTareas;
    private static final int MAX_METAS = 3;
    private static final int MAX_TAREAS = 8;
    private JButton btnVolverMetas;
    private JTextField txtTituloAct;
    private JTextField txtDescripcionAct;
    private PanelFecha panelFechaAct;
    private JComboBox<String> cmbActividades;
    private JCheckBox chkSoloPendientesAct;
    private JButton btnCrearAct;
    private JButton btnCompletarAct;
    private JLabel lblResumenAct;
    private JTextField[][] celdasActividades;
    private static final int MAX_ACTIVIDADES = 12;
    private JButton btnVolverAct;
    private JRadioButton rbGenerar;
    private JRadioButton rbVer;
    private ButtonGroup grupoModo;
    private PanelFecha pfReporte;
    private JCheckBox chkGrafico;
    private JButton btnAceptarRep;
    private JButton btnVolverRep;
    private JLabel lblResumenRep;
    private JTextField[] encabezadosReporte;
    private JTextField[][] celdasReporte;
    private static final int MAX_FILAS_REP = 10;
    private JButton btnExportarRep;
    private ReporteMensual ultimoReporte;
    private JLabel lblArchivo;
    private JButton btnHistorial;
    private JFrame ventanaHistorial;
    private JLabel lblResumenHist;
    private JTextField[] celdasHistorial;
    private JButton btnVolverHist;
    private static final int MAX_FILAS_HIST = 15;

    public Main() {
        this.sesion = new Sesion();
        setTitle("UnsaLife - Inicio");
        setSize(560, 270);
        setLayout(new BorderLayout(10, 8));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        crearContenidoInicio();
        setLocationRelativeTo(null);
        inicializarVentanaGastos();
        inicializarVentanaMetas();
        inicializarVentanaActividades();
        inicializarVentanaReportes();
        inicializarVentanaHistorial();
        inicializarVentanaPrincipal();
        setVisible(true);
    }

    private void estilizarBotonPrimario(JButton boton) {
        boton.setBackground(COLOR_PRIMARIO);
        boton.setForeground(Color.WHITE);
        boton.setFont(FUENTE_NEGRITA);
    }

    private void estilizarBotonSecundario(JButton boton) {
        boton.setBackground(COLOR_SECUNDARIO);
        boton.setForeground(Color.WHITE);
        boton.setFont(FUENTE_NEGRITA);
    }

    private void estilizarBotonSalir(JButton boton) {
        boton.setBackground(COLOR_SALIR);
        boton.setForeground(Color.WHITE);
        boton.setFont(FUENTE_NEGRITA);
    }

    private JTextField crearEncabezadoTabla(String texto) {
        JTextField celda = new JTextField(texto);
        celda.setEditable(false);
        celda.setHorizontalAlignment(JTextField.CENTER);
        celda.setBackground(COLOR_PRIMARIO);
        celda.setForeground(Color.WHITE);
        celda.setFont(FUENTE_NEGRITA);
        return celda;
    }

    private JTextField crearCeldaTabla(String texto, Color fondo, Color colorTexto, int alineacion) {
        JTextField celda = new JTextField(texto);
        celda.setEditable(false);
        celda.setHorizontalAlignment(alineacion);
        celda.setBackground(fondo);
        celda.setForeground(colorTexto);
        return celda;
    }

    private double leerMonto(String texto) {
        String t = texto.trim().replace(',', '.');
        boolean valido = !t.isEmpty() && t.length() <= 10;
        int puntos = 0;
        int digitos = 0;
        for (int i = 0; i < t.length() && valido; i++) {
            char c = t.charAt(i);
            if (c == '.') {
                puntos++;
            } else if (c >= '0' && c <= '9') {
                digitos++;
            } else {
                valido = false;
            }
        }
        if (!valido || puntos > 1 || digitos == 0) {
            return -1;
        }
        double monto = Double.parseDouble(t);
        if (monto <= 0) {
            return -1;
        }
        return monto;
    }

    private String dinero(double monto) {
        return "S/ " + (Math.round(monto * 100) / 100.0);
    }

    private String normalizarCategoria(String categoria) {
        return categoria.substring(0, 1).toUpperCase() + categoria.substring(1).toLowerCase();
    }

    private String idDe(Object item) {
        if (item == null) {
            return "";
        }
        String texto = item.toString();
        int corte = texto.indexOf(" | ");
        if (corte < 0) {
            return texto;
        }
        return texto.substring(0, corte);
    }

    private boolean tieneCaracteresNoPermitidos(String texto) {
        String prohibidos = "\\/:*?\"<>|";
        for (int i = 0; i < texto.length(); i++) {
            if (prohibidos.indexOf(texto.charAt(i)) >= 0) {
                return true;
            }
        }
        return false;
    }

    private void mensaje(Component padre, String texto) {
        JOptionPane.showMessageDialog(padre, texto);
    }

    private void crearContenidoInicio() {
        getContentPane().setBackground(COLOR_FONDO);

        JPanel panelTitulo = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 12));
        panelTitulo.setBackground(COLOR_PRIMARIO);
        JLabel lblTitulo = new JLabel("UnsaLife - Gestor integral de vida universitaria", SwingConstants.CENTER);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(FUENTE_TITULO);
        panelTitulo.add(lblTitulo);
        add(panelTitulo, BorderLayout.NORTH);

        JPanel centroInicio = new JPanel(new BorderLayout(0, 4));
        centroInicio.setBackground(COLOR_FONDO);

        JPanel filaSubtitulo = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 4));
        filaSubtitulo.setBackground(COLOR_FONDO);
        JLabel lblSubtitulo = new JLabel("Ingresa tus datos para acceder a tu panel estudiantil");
        lblSubtitulo.setForeground(COLOR_PRIMARIO);
        lblSubtitulo.setFont(FUENTE_NEGRITA);
        filaSubtitulo.add(lblSubtitulo);
        centroInicio.add(filaSubtitulo, BorderLayout.NORTH);

        txtNombre = new JTextField(18);
        txtCorreo = new JTextField(18);

        JPanel envolturaTarjeta = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 4));
        envolturaTarjeta.setBackground(COLOR_FONDO);

        JPanel tarjetaDatos = new JPanel(new BorderLayout(12, 10));
        tarjetaDatos.setBackground(COLOR_PANEL);
        tarjetaDatos.add(new JLabel(" "), BorderLayout.NORTH);
        tarjetaDatos.add(new JLabel(" "), BorderLayout.SOUTH);
        tarjetaDatos.add(new JLabel("   "), BorderLayout.WEST);
        tarjetaDatos.add(new JLabel("   "), BorderLayout.EAST);

        JPanel panelDatos = new JPanel(new GridLayout(2, 2, 10, 10));
        panelDatos.setBackground(COLOR_PANEL);
        JLabel lblNom = new JLabel("Tu nombre:");
        lblNom.setFont(FUENTE_NEGRITA);
        JLabel lblCor = new JLabel("Tu correo:");
        lblCor.setFont(FUENTE_NEGRITA);
        panelDatos.add(lblNom);
        panelDatos.add(txtNombre);
        panelDatos.add(lblCor);
        panelDatos.add(txtCorreo);

        tarjetaDatos.add(panelDatos, BorderLayout.CENTER);
        envolturaTarjeta.add(tarjetaDatos);
        centroInicio.add(envolturaTarjeta, BorderLayout.CENTER);
        add(centroInicio, BorderLayout.CENTER);

        btnIngresar = new JButton("Ingresar");
        estilizarBotonPrimario(btnIngresar);
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        panelSur.setBackground(COLOR_FONDO);
        panelSur.add(btnIngresar);
        add(panelSur, BorderLayout.SOUTH);

        EscuchaIngresar escucha = new EscuchaIngresar();
        btnIngresar.addActionListener(escucha);
    }

    private void inicializarVentanaPrincipal() {
        ventanaPrincipal = new JFrame("UnsaLife - Menú principal");
        ventanaPrincipal.setSize(980, 660);
        ventanaPrincipal.setLayout(new BorderLayout(12, 10));
        ventanaPrincipal.setDefaultCloseOperation(EXIT_ON_CLOSE);
        ventanaPrincipal.getContentPane().setBackground(COLOR_FONDO);

        JPanel panelNorte = new JPanel(new GridLayout(4, 1, 0, 3));
        panelNorte.setBackground(COLOR_PANEL);

        JPanel filaSaludo = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        filaSaludo.setBackground(COLOR_PANEL);
        lblSaludo = new JLabel("Hola");
        lblSaludo.setForeground(COLOR_PRIMARIO);
        lblSaludo.setFont(FUENTE_VENTANA);
        filaSaludo.add(lblSaludo);

        JPanel filaFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 2));
        filaFecha.setBackground(COLOR_PANEL);
        lblFecha = new JLabel("Fecha de hoy: " + sesion.getHoy());
        lblFecha.setForeground(Color.DARK_GRAY);
        filaFecha.add(lblFecha);

        panelEstadoPrincipal = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        panelEstadoPrincipal.setBackground(COLOR_FONDO_OK);
        lblEstadoPrincipal = new JLabel("Todo en orden por ahora.");
        lblEstadoPrincipal.setFont(FUENTE_NEGRITA);
        panelEstadoPrincipal.add(lblEstadoPrincipal);

        JPanel filaArchivo = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 2));
        filaArchivo.setBackground(COLOR_PANEL);
        lblArchivo = new JLabel("Base de datos: (aún sin sesión)");
        lblArchivo.setForeground(COLOR_SECUNDARIO);
        filaArchivo.add(lblArchivo);

        panelNorte.add(filaSaludo);
        panelNorte.add(filaFecha);
        panelNorte.add(filaArchivo);
        panelNorte.add(panelEstadoPrincipal);
        ventanaPrincipal.add(panelNorte, BorderLayout.NORTH);

        // Margen izquierdo para que las tablas no toquen el borde de la ventana
        JPanel margenIzquierdo = new JPanel();
        margenIzquierdo.setBackground(COLOR_FONDO);
        ventanaPrincipal.add(margenIzquierdo, BorderLayout.WEST);

        JPanel panelCentro = new JPanel(new GridLayout(2, 1, 0, 12));
        panelCentro.setBackground(COLOR_FONDO);

        JPanel seccionResumen = new JPanel(new BorderLayout(0, 4));
        seccionResumen.setBackground(COLOR_FONDO);

        JPanel tituloResumen = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        tituloResumen.setBackground(COLOR_PANEL);
        JLabel lblTitRes = new JLabel("1. Resumen general por módulo");
        lblTitRes.setForeground(COLOR_PRIMARIO);
        lblTitRes.setFont(FUENTE_SECCION);
        tituloResumen.add(lblTitRes);
        seccionResumen.add(tituloResumen, BorderLayout.NORTH);

        JPanel panelTablaResumen = new JPanel(new GridLayout(5, 3, 2, 2));
        panelTablaResumen.setBackground(COLOR_FONDO);
        panelTablaResumen.add(crearEncabezadoTabla("Módulo"));
        panelTablaResumen.add(crearEncabezadoTabla("Estado Actual"));
        panelTablaResumen.add(crearEncabezadoTabla("Detalle / Indicador"));

        celdasResumen = new JTextField[4][3];
        String[] nombresModulos = {"  Presupuesto del mes", "  Metas y Tareas", "  Actividades", "  Reportes Mensuales"};
        for (int f = 0; f < 4; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            celdasResumen[f][0] = crearCeldaTabla(nombresModulos[f], fondo, COLOR_PRIMARIO, JTextField.LEFT);
            celdasResumen[f][1] = crearCeldaTabla("", fondo, Color.BLACK, JTextField.CENTER);
            celdasResumen[f][2] = crearCeldaTabla("", fondo, Color.BLACK, JTextField.LEFT);
            panelTablaResumen.add(celdasResumen[f][0]);
            panelTablaResumen.add(celdasResumen[f][1]);
            panelTablaResumen.add(celdasResumen[f][2]);
        }
        seccionResumen.add(panelTablaResumen, BorderLayout.CENTER);

        JPanel seccionAlertas = new JPanel(new BorderLayout(0, 4));
        seccionAlertas.setBackground(COLOR_FONDO);

        JPanel tituloAlertas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        tituloAlertas.setBackground(COLOR_PANEL);
        JLabel lblTitAle = new JLabel("2. Alertas urgentes y agenda de hoy");
        lblTitAle.setForeground(COLOR_PRIMARIO);
        lblTitAle.setFont(FUENTE_SECCION);
        tituloAlertas.add(lblTitAle);
        seccionAlertas.add(tituloAlertas, BorderLayout.NORTH);

        JPanel panelTablaAlertas = new JPanel(new GridLayout(MAX_ALERTAS + 1, 4, 2, 2));
        panelTablaAlertas.setBackground(COLOR_FONDO);
        panelTablaAlertas.add(crearEncabezadoTabla("Tipo"));
        panelTablaAlertas.add(crearEncabezadoTabla("Código"));
        panelTablaAlertas.add(crearEncabezadoTabla("Título / Referencia"));
        panelTablaAlertas.add(crearEncabezadoTabla("Condición / Fecha"));

        celdasAlertas = new JTextField[MAX_ALERTAS][4];
        int[] alineaciones = {JTextField.CENTER, JTextField.CENTER, JTextField.LEFT, JTextField.CENTER};
        for (int f = 0; f < MAX_ALERTAS; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            for (int c = 0; c < 4; c++) {
                celdasAlertas[f][c] = crearCeldaTabla("", fondo, Color.BLACK, alineaciones[c]);
                panelTablaAlertas.add(celdasAlertas[f][c]);
            }
        }
        seccionAlertas.add(panelTablaAlertas, BorderLayout.CENTER);

        panelCentro.add(seccionResumen);
        panelCentro.add(seccionAlertas);
        ventanaPrincipal.add(panelCentro, BorderLayout.CENTER);

        btnGastos = new JButton("Gastos y presupuestos");
        btnMetas = new JButton("Metas académicas y tareas");
        btnActividades = new JButton("Actividades");
        btnReportes = new JButton("Reportes mensuales");
        btnHistorial = new JButton("Historial de acciones");
        btnActualizar = new JButton("Actualizar resumen");
        btnSalir = new JButton("Salir");

        estilizarBotonPrimario(btnGastos);
        estilizarBotonPrimario(btnMetas);
        estilizarBotonPrimario(btnActividades);
        estilizarBotonPrimario(btnReportes);
        estilizarBotonSecundario(btnHistorial);
        estilizarBotonSecundario(btnActualizar);
        estilizarBotonSalir(btnSalir);

        JPanel envolturaBotones = new JPanel(new BorderLayout(8, 0));
        envolturaBotones.setBackground(COLOR_FONDO);

        JPanel panelBotones = new JPanel(new GridLayout(0, 1, 6, 8));
        panelBotones.setBackground(COLOR_FONDO);
        panelBotones.add(btnGastos);
        panelBotones.add(btnMetas);
        panelBotones.add(btnActividades);
        panelBotones.add(btnReportes);
        panelBotones.add(btnHistorial);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnSalir);

        JPanel margenDerecho = new JPanel();
        margenDerecho.setBackground(COLOR_FONDO);

        envolturaBotones.add(panelBotones, BorderLayout.CENTER);
        envolturaBotones.add(margenDerecho, BorderLayout.EAST);
        ventanaPrincipal.add(envolturaBotones, BorderLayout.EAST);

        JPanel margenInferior = new JPanel();
        margenInferior.setBackground(COLOR_FONDO);
        ventanaPrincipal.add(margenInferior, BorderLayout.SOUTH);

        EscuchaMenu escucha = new EscuchaMenu();
        btnGastos.addActionListener(escucha);
        btnMetas.addActionListener(escucha);
        btnActividades.addActionListener(escucha);
        btnReportes.addActionListener(escucha);
        btnHistorial.addActionListener(escucha);
        btnActualizar.addActionListener(escucha);
        btnSalir.addActionListener(escucha);

        ventanaPrincipal.setLocationRelativeTo(null);
    }

    private void guardarCambios(Component padre, String accion, boolean guardado) {
        if (guardado) {
            sesion.registrarHistorial(accion);
            lblArchivo.setText("Base de datos: " + sesion.getNombreBD()
                    + "   |   Último guardado: " + new SimpleDateFormat("HH:mm:ss").format(new Date()));
            lblArchivo.setForeground(COLOR_SECUNDARIO);
        } else {
            lblArchivo.setText("No se pudo guardar en la base de datos " + sesion.getNombreBD());
            lblArchivo.setForeground(COLOR_ALERTA);
            mensaje(padre, "No se pudieron guardar tus datos en la base de datos.\n" + sesion.getError()
                    + "\nRevisa que MySQL siga encendido.");
        }
    }

    private void cargarDatosEstudiante() {
        Estudiante est = sesion.getEstudiante();
        lblArchivo.setText("Base de datos: " + sesion.getNombreBD() + "   |   Guardado automático activado");
        lblSaludo.setText("Hola, " + est.getNombre() + " (" + est.getCorreo() + ")");
        lblFecha.setText("Fecha de hoy: " + sesion.getHoy() + "   |   Código: " + est.getIdEstudiante());
    }

    private void actualizarResumenPrincipal() {
        Estudiante est = sesion.getEstudiante();
        Fecha hoy = sesion.getHoy();
        boolean hayAlerta = false;
        String detalleAlerta = "";

        String mesTexto = Fecha.textoMesAnio(hoy.getMes(), hoy.getAnio());
        Presupuesto p = est.buscarPresupuesto(hoy);
        String estadoPres = "Sin presupuesto (" + mesTexto + ")";
        String detallePres = "  Crea un presupuesto en Gastos";
        Color colorPres = Color.DARK_GRAY;
        if (p != null) {
            estadoPres = "Saldo: " + dinero(p.calcularSaldoRestante());
            detallePres = "  Gastado " + dinero(p.calcularTotalGastado()) + " de " + dinero(p.getMontoLimite());
            if (!p.verificarLimite()) {
                colorPres = COLOR_ALERTA;
                hayAlerta = true;
                detalleAlerta = "Superaste el límite de tu presupuesto. ";
            } else if (p.calcularTotalGastado() >= 0.8 * p.getMontoLimite()) {
                colorPres = COLOR_AVISO;
            } else {
                colorPres = COLOR_OK;
            }
        }
        celdasResumen[0][1].setText(estadoPres);
        celdasResumen[0][1].setForeground(colorPres);
        celdasResumen[0][2].setText(detallePres);

        int metasCumplidas = 0;
        int tareasPendientes = 0;
        int tareasVencidas = 0;
        for (MetaAcademica m : est.getMetas()) {
            if (m.estaCumplida()) {
                metasCumplidas++;
            }
            for (Tarea t : m.getTareas()) {
                if (!t.isCompletada()) {
                    tareasPendientes++;
                    if (t.estaVencida(hoy)) {
                        tareasVencidas++;
                    }
                }
            }
        }
        Color colorTareas = tareasVencidas > 0 ? COLOR_ALERTA : COLOR_OK;
        if (tareasVencidas > 0) {
            hayAlerta = true;
            detalleAlerta += "Tienes " + tareasVencidas + " tarea(s) vencida(s). ";
        }
        celdasResumen[1][1].setText(est.getMetas().size() + " metas (" + metasCumplidas + " cumplidas)");
        celdasResumen[1][2].setText("  " + tareasPendientes + " pendientes | " + tareasVencidas + " vencidas");
        celdasResumen[1][2].setForeground(colorTareas);

        int actividadesPendientes = 0;
        int actividadesHoy = 0;
        for (Actividad a : est.getActividades()) {
            if (!a.isCompletada()) {
                actividadesPendientes++;
                if (a.getFecha().equals(hoy)) {
                    actividadesHoy++;
                }
            }
        }
        celdasResumen[2][1].setText(est.getActividades().size() + " registradas");
        celdasResumen[2][2].setText("  " + actividadesPendientes + " pendientes (" + actividadesHoy + " para hoy)");
        celdasResumen[2][2].setForeground(COLOR_PRIMARIO);

        String ultimoRep = "  Ninguno aún";
        if (!est.getReportes().isEmpty()) {
            ReporteMensual ult = est.getReportes().get(est.getReportes().size() - 1);
            ultimoRep = "  Último: " + Fecha.textoMesAnio(ult.getMes(), ult.getAnio());
        }
        celdasResumen[3][1].setText(est.getReportes().size() + " generado(s)");
        celdasResumen[3][2].setText(ultimoRep);
        celdasResumen[3][2].setForeground(Color.DARK_GRAY);

        int fila = 0;
        for (MetaAcademica m : est.getMetas()) {
            for (Tarea t : m.getTareas()) {
                if (!t.isCompletada() && t.estaVencida(hoy) && fila < MAX_ALERTAS) {
                    celdasAlertas[fila][0].setText("Tarea");
                    celdasAlertas[fila][0].setForeground(COLOR_PRIMARIO);
                    celdasAlertas[fila][1].setText(t.getId());
                    celdasAlertas[fila][2].setText("  " + t.getTitulo() + " (" + m.getIdMeta() + ")");
                    celdasAlertas[fila][3].setText("VENCIDA (" + t.getFechaLimite() + ")");
                    celdasAlertas[fila][3].setForeground(COLOR_ALERTA);
                    for (int c = 0; c < 4; c++) {
                        celdasAlertas[fila][c].setVisible(true);
                    }
                    fila++;
                }
            }
        }
        for (Actividad a : est.getActividades()) {
            if (!a.isCompletada() && a.getFecha().equals(hoy) && fila < MAX_ALERTAS) {
                celdasAlertas[fila][0].setText("Actividad");
                celdasAlertas[fila][0].setForeground(COLOR_PRIMARIO);
                celdasAlertas[fila][1].setText(a.getId());
                celdasAlertas[fila][2].setText("  " + a.getTitulo());
                celdasAlertas[fila][3].setText("Programada para HOY");
                celdasAlertas[fila][3].setForeground(COLOR_OK);
                for (int c = 0; c < 4; c++) {
                    celdasAlertas[fila][c].setVisible(true);
                }
                fila++;
            }
        }

        if (fila == 0) {
            celdasAlertas[0][0].setText("-");
            celdasAlertas[0][0].setForeground(Color.DARK_GRAY);
            celdasAlertas[0][1].setText("-");
            celdasAlertas[0][2].setText("  Sin tareas vencidas ni actividades hoy");
            celdasAlertas[0][3].setText("Todo al día");
            celdasAlertas[0][3].setForeground(COLOR_OK);
            for (int c = 0; c < 4; c++) {
                celdasAlertas[0][c].setVisible(true);
            }
            fila = 1;
        }

        for (int f = fila; f < MAX_ALERTAS; f++) {
            for (int c = 0; c < 4; c++) {
                celdasAlertas[f][c].setText("");
                celdasAlertas[f][c].setVisible(false);
            }
        }

        if (hayAlerta) {
            lblEstadoPrincipal.setText("Atención: " + detalleAlerta);
            lblEstadoPrincipal.setForeground(COLOR_ALERTA);
            panelEstadoPrincipal.setBackground(COLOR_FONDO_ALERTA);
        } else {
            lblEstadoPrincipal.setText("Todo en orden por ahora.");
            lblEstadoPrincipal.setForeground(COLOR_OK);
            panelEstadoPrincipal.setBackground(COLOR_FONDO_OK);
        }
    }

    private void inicializarVentanaGastos() {
        ventanaGastos = new JFrame("UnsaLife - Gastos y presupuestos");
        ventanaGastos.setSize(1080, 620);
        ventanaGastos.setLayout(new BorderLayout(10, 8));
        ventanaGastos.setDefaultCloseOperation(HIDE_ON_CLOSE);
        ventanaGastos.getContentPane().setBackground(COLOR_FONDO);

        Fecha hoy = sesion.getHoy();

        pfPresupuesto = new PanelFecha(hoy, false);
        pfGasto = new PanelFecha(hoy, true);
        pfDetalle = new PanelFecha(hoy, false);
        txtLimite = new JTextField(13);
        txtMonto = new JTextField(13);
        txtDescripcionGasto = new JTextField(13);
        cmbCategoria = new JComboBox<>(new String[]{"Alimentación", "Transporte", "Ocio", "Salud", "Materiales", "Otros"});
        cmbCategoria.setEditable(true);

        btnCrearPresupuesto = new JButton("Crear presupuesto");
        btnRegistrarGasto = new JButton("Registrar gasto");
        btnVerDetalle = new JButton("Ver detalle del mes");
        btnVerTodos = new JButton("Ver todos");
        btnVolverGastos = new JButton("Volver");

        estilizarBotonPrimario(btnCrearPresupuesto);
        estilizarBotonPrimario(btnRegistrarGasto);
        estilizarBotonSecundario(btnVerDetalle);
        estilizarBotonSecundario(btnVerTodos);
        estilizarBotonSalir(btnVolverGastos);

        JPanel contenedorIzquierdo = new JPanel(new BorderLayout());
        contenedorIzquierdo.setBackground(COLOR_FONDO);

        JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 8));
        panelIzquierdo.setBackground(COLOR_FONDO);

        // Bloque 1: Crear presupuesto
        JPanel bloque1 = new JPanel(new BorderLayout(0, 4));
        bloque1.setBackground(COLOR_PANEL);

        JPanel b1Titulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        b1Titulo.setBackground(COLOR_PANEL);
        JLabel lblB1 = new JLabel("1. Crear presupuesto mensual:");
        lblB1.setForeground(COLOR_PRIMARIO);
        lblB1.setFont(FUENTE_SECCION);
        b1Titulo.add(lblB1);

        JPanel b1Campos = new JPanel(new GridLayout(1, 2, 6, 4));
        b1Campos.setBackground(COLOR_PANEL);
        b1Campos.add(new JLabel("   Límite S/:"));
        b1Campos.add(txtLimite);

        JPanel b1Sur = new JPanel(new GridLayout(2, 1, 0, 2));
        b1Sur.setBackground(COLOR_PANEL);
        JPanel b1Fecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        b1Fecha.setBackground(COLOR_PANEL);
        b1Fecha.add(new JLabel("Mes / Año:"));
        b1Fecha.add(pfPresupuesto);

        JPanel b1Boton = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        b1Boton.setBackground(COLOR_PANEL);
        b1Boton.add(btnCrearPresupuesto);

        b1Sur.add(b1Fecha);
        b1Sur.add(b1Boton);

        bloque1.add(b1Titulo, BorderLayout.NORTH);
        bloque1.add(b1Campos, BorderLayout.CENTER);
        bloque1.add(b1Sur, BorderLayout.SOUTH);
        panelIzquierdo.add(bloque1, BorderLayout.NORTH);

        // Bloque 2: Registrar gasto
        JPanel bloque2 = new JPanel(new BorderLayout(0, 4));
        bloque2.setBackground(COLOR_FONDO_BLOQUE);
        pfGasto.setBackground(COLOR_FONDO_BLOQUE);

        JPanel b2Titulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        b2Titulo.setBackground(COLOR_FONDO_BLOQUE);
        JLabel lblB2 = new JLabel("2. Registrar gasto:");
        lblB2.setForeground(COLOR_PRIMARIO);
        lblB2.setFont(FUENTE_SECCION);
        b2Titulo.add(lblB2);

        JPanel b2Campos = new JPanel(new GridLayout(3, 2, 6, 4));
        b2Campos.setBackground(COLOR_FONDO_BLOQUE);
        b2Campos.add(new JLabel("   Monto S/:"));
        b2Campos.add(txtMonto);
        b2Campos.add(new JLabel("   Categoría:"));
        b2Campos.add(cmbCategoria);
        b2Campos.add(new JLabel("   Descripción:"));
        b2Campos.add(txtDescripcionGasto);

        JPanel b2Sur = new JPanel(new GridLayout(2, 1, 0, 2));
        b2Sur.setBackground(COLOR_FONDO_BLOQUE);
        JPanel b2Fecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        b2Fecha.setBackground(COLOR_FONDO_BLOQUE);
        b2Fecha.add(new JLabel("Fecha:"));
        b2Fecha.add(pfGasto);

        JPanel b2Boton = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        b2Boton.setBackground(COLOR_FONDO_BLOQUE);
        b2Boton.add(btnRegistrarGasto);

        b2Sur.add(b2Fecha);
        b2Sur.add(b2Boton);

        bloque2.add(b2Titulo, BorderLayout.NORTH);
        bloque2.add(b2Campos, BorderLayout.CENTER);
        bloque2.add(b2Sur, BorderLayout.SOUTH);
        panelIzquierdo.add(bloque2, BorderLayout.CENTER);

        // Bloque 3: Consultar presupuesto
        JPanel bloque3 = new JPanel(new GridLayout(0, 1, 0, 2));
        bloque3.setBackground(COLOR_PANEL);

        JPanel b3Fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        b3Fila1.setBackground(COLOR_PANEL);
        JLabel lblB3 = new JLabel("3. Consultar presupuesto:");
        lblB3.setForeground(COLOR_PRIMARIO);
        lblB3.setFont(FUENTE_SECCION);
        b3Fila1.add(lblB3);

        JPanel b3Fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        b3Fila2.setBackground(COLOR_PANEL);
        b3Fila2.add(new JLabel("Mes / Año:"));
        b3Fila2.add(pfDetalle);

        JPanel b3Fila3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        b3Fila3.setBackground(COLOR_PANEL);
        b3Fila3.add(btnVerDetalle);
        b3Fila3.add(btnVerTodos);

        bloque3.add(b3Fila1);
        bloque3.add(b3Fila2);
        bloque3.add(b3Fila3);
        panelIzquierdo.add(bloque3, BorderLayout.SOUTH);

        contenedorIzquierdo.add(panelIzquierdo, BorderLayout.NORTH);
        ventanaGastos.add(contenedorIzquierdo, BorderLayout.WEST);

        // Panel derecho con estado en 2 líneas y tabla con título
        JPanel centro = new JPanel(new BorderLayout(0, 6));
        centro.setBackground(COLOR_FONDO);

        panelEstadoGastos = new JPanel(new GridLayout(2, 1, 0, 1));
        panelEstadoGastos.setBackground(COLOR_PANEL);

        filaEstadoGastos1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        filaEstadoGastos1.setBackground(COLOR_PANEL);
        lblEstadoGastos = new JLabel("Crea o consulta un presupuesto para ver su estado.");
        lblEstadoGastos.setFont(FUENTE_NEGRITA);
        lblEstadoGastos.setForeground(Color.DARK_GRAY);
        filaEstadoGastos1.add(lblEstadoGastos);

        filaEstadoGastos2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        filaEstadoGastos2.setBackground(COLOR_PANEL);
        lblCondicionGastos = new JLabel(" ");
        lblCondicionGastos.setFont(FUENTE_NEGRITA);
        lblCondicionGastos.setForeground(COLOR_PRIMARIO);
        filaEstadoGastos2.add(lblCondicionGastos);

        panelEstadoGastos.add(filaEstadoGastos1);
        panelEstadoGastos.add(filaEstadoGastos2);
        centro.add(panelEstadoGastos, BorderLayout.NORTH);

        JPanel envolturaTablaGastos = new JPanel(new BorderLayout());
        envolturaTablaGastos.setBackground(COLOR_FONDO);

        JPanel seccionTablaGastos = new JPanel(new BorderLayout(0, 4));
        seccionTablaGastos.setBackground(COLOR_FONDO);

        JPanel tituloTablaGastos = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        tituloTablaGastos.setBackground(COLOR_PANEL);
        lblTituloTablaGastos = new JLabel("Detalle de gastos registrados");
        lblTituloTablaGastos.setForeground(COLOR_PRIMARIO);
        lblTituloTablaGastos.setFont(FUENTE_SECCION);
        tituloTablaGastos.add(lblTituloTablaGastos);
        seccionTablaGastos.add(tituloTablaGastos, BorderLayout.NORTH);

        JPanel panelTablaGastos = new JPanel(new GridLayout(MAX_FILAS_GASTOS + 1, 5, 2, 2));
        panelTablaGastos.setBackground(COLOR_FONDO);

        encabezadosGastos = new JTextField[5];
        String[] titulos = {"Código", "Fecha", "Categoría", "Monto", "Descripción"};
        for (int c = 0; c < 5; c++) {
            encabezadosGastos[c] = crearEncabezadoTabla(titulos[c]);
            panelTablaGastos.add(encabezadosGastos[c]);
        }

        celdasGastos = new JTextField[MAX_FILAS_GASTOS][5];
        int[] alineaciones = {JTextField.CENTER, JTextField.CENTER, JTextField.CENTER, JTextField.CENTER, JTextField.LEFT};
        for (int f = 0; f < MAX_FILAS_GASTOS; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            for (int c = 0; c < 5; c++) {
                celdasGastos[f][c] = crearCeldaTabla("", fondo, Color.BLACK, alineaciones[c]);
                panelTablaGastos.add(celdasGastos[f][c]);
            }
        }
        seccionTablaGastos.add(panelTablaGastos, BorderLayout.CENTER);
        envolturaTablaGastos.add(seccionTablaGastos, BorderLayout.NORTH);
        centro.add(envolturaTablaGastos, BorderLayout.CENTER);
        ventanaGastos.add(centro, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        panelSur.setBackground(COLOR_FONDO);
        panelSur.add(btnVolverGastos);
        ventanaGastos.add(panelSur, BorderLayout.SOUTH);

        EscuchaGastos escucha = new EscuchaGastos();
        btnCrearPresupuesto.addActionListener(escucha);
        btnRegistrarGasto.addActionListener(escucha);
        btnVerDetalle.addActionListener(escucha);
        btnVerTodos.addActionListener(escucha);
        btnVolverGastos.addActionListener(escucha);

        ventanaGastos.setLocationRelativeTo(null);
    }

    private void pintarBannerGastos(Color fondo, Color texto) {
        panelEstadoGastos.setBackground(fondo);
        filaEstadoGastos1.setBackground(fondo);
        filaEstadoGastos2.setBackground(fondo);
        lblEstadoGastos.setForeground(texto);
        lblCondicionGastos.setForeground(texto);
    }

    private void cargarEstadoInicialGastos() {
        Presupuesto actual = sesion.getEstudiante().buscarPresupuesto(sesion.getHoy());
        if (actual != null) {
            mostrarDetallePresupuesto(actual);
        } else {
            lblEstadoGastos.setText("Aún no has creado un presupuesto para el mes actual.");
            lblCondicionGastos.setText("Usa la sección 1 de la izquierda para crearlo.");
            pintarBannerGastos(COLOR_PANEL, Color.DARK_GRAY);
            limpiarFilasGastosDesde(0);
        }
    }

    private void limpiarFilasGastosDesde(int filaInicio) {
        for (int f = filaInicio; f < MAX_FILAS_GASTOS; f++) {
            for (int c = 0; c < 5; c++) {
                celdasGastos[f][c].setText("");
                celdasGastos[f][c].setVisible(false);
            }
        }
    }

    private void crearPresupuesto() {
        Fecha fecha = pfPresupuesto.getFecha();
        double limite = leerMonto(txtLimite.getText());
        Estudiante est = sesion.getEstudiante();

        if (limite < 0) {
            mensaje(ventanaGastos, "El monto límite debe ser un número mayor que cero.");
        } else if (est.buscarPresupuesto(fecha) != null) {
            mensaje(ventanaGastos, "Ya tienes un presupuesto para "
                    + Fecha.textoMesAnio(fecha.getMes(), fecha.getAnio()) + ".");
        } else {
            Presupuesto p = new Presupuesto(sesion.generarId("PRE"), limite, fecha.getMes(), fecha.getAnio());
            est.crearPresupuesto(p);
            guardarCambios(ventanaGastos, "Presupuesto " + p.getIdPresupuesto() + " creado para "
                    + Fecha.textoMesAnio(fecha.getMes(), fecha.getAnio()) + " (límite " + dinero(limite) + ")",
                    sesion.guardarPresupuesto(p));
            txtLimite.setText("");
            mensaje(ventanaGastos, "Presupuesto " + p.getIdPresupuesto() + " creado.");
            mostrarDetallePresupuesto(p);
        }
    }

    private void registrarGasto() {
        Fecha fecha = pfGasto.getFecha();
        if (fecha == null) {
            mensaje(ventanaGastos, "La fecha no es válida: ese mes no tiene ese día.");
            return;
        }
        Estudiante est = sesion.getEstudiante();
        Presupuesto p = est.buscarPresupuesto(fecha);
        if (p == null) {
            mensaje(ventanaGastos, "No tienes presupuesto para "
                    + Fecha.textoMesAnio(fecha.getMes(), fecha.getAnio())
                    + ". Créalo primero (sección 1).");
            return;
        }
        double monto = leerMonto(txtMonto.getText());
        if (monto < 0) {
            mensaje(ventanaGastos, "El monto debe ser un número mayor que cero.");
            return;
        }
        Object seleccion = cmbCategoria.getSelectedItem();
        String categoria = seleccion != null ? seleccion.toString().trim() : "";
        if (categoria.isEmpty()) {
            mensaje(ventanaGastos, "Elige o escribe una categoría.");
            return;
        }
        categoria = normalizarCategoria(categoria);
        String descripcion = txtDescripcionGasto.getText().trim();

        Gasto g = new Gasto(sesion.generarId("GAS"), monto, categoria, fecha, descripcion);
        est.registrarGasto(g);
        guardarCambios(ventanaGastos, "Gasto " + g.getIdGasto() + " registrado: " + dinero(monto) + " en " + categoria,
                sesion.guardarGasto(g, p.getIdPresupuesto()));

        String aviso = "Gasto " + g.getIdGasto() + " registrado. Saldo restante: "
                + dinero(p.calcularSaldoRestante());
        if (!p.verificarLimite()) {
            aviso += "\n¡ALERTA! Superaste el límite del mes por " + dinero(-p.calcularSaldoRestante()) + ".";
        } else if (p.calcularTotalGastado() >= 0.8 * p.getMontoLimite()) {
            aviso += "\nAviso: ya usaste más del 80% de tu presupuesto.";
        }
        txtMonto.setText("");
        txtDescripcionGasto.setText("");
        mensaje(ventanaGastos, aviso);
        mostrarDetallePresupuesto(p);
    }

    private void verDetallePresupuesto() {
        Estudiante est = sesion.getEstudiante();
        if (est.getPresupuestos().isEmpty()) {
            mensaje(ventanaGastos, "Aún no tienes presupuestos.");
            return;
        }
        Fecha fecha = pfDetalle.getFecha();
        Presupuesto p = est.buscarPresupuesto(fecha);
        if (p == null) {
            mensaje(ventanaGastos, "No existe un presupuesto para "
                    + Fecha.textoMesAnio(fecha.getMes(), fecha.getAnio()) + ".");
        } else {
            mostrarDetallePresupuesto(p);
        }
    }

    private void verTodosPresupuestos() {
        lblTituloTablaGastos.setText("Presupuestos mensuales registrados");
        String[] titulos = {"Código", "Mes / Año", "Límite", "Gastado", "Saldo"};
        for (int c = 0; c < 5; c++) {
            encabezadosGastos[c].setText(titulos[c]);
        }
        int fila = 0;
        for (Presupuesto p : sesion.getEstudiante().getPresupuestos()) {
            if (fila < MAX_FILAS_GASTOS) {
                Color colorSaldo = p.verificarLimite() ? COLOR_OK : COLOR_ALERTA;
                celdasGastos[fila][0].setText(p.getIdPresupuesto());
                celdasGastos[fila][0].setForeground(COLOR_PRIMARIO);
                celdasGastos[fila][1].setText(Fecha.textoMesAnio(p.getMes(), p.getAnio()));
                celdasGastos[fila][2].setText(dinero(p.getMontoLimite()));
                celdasGastos[fila][3].setText(dinero(p.calcularTotalGastado()));
                celdasGastos[fila][4].setText(dinero(p.calcularSaldoRestante()));
                celdasGastos[fila][4].setForeground(colorSaldo);
                for (int c = 0; c < 5; c++) {
                    celdasGastos[fila][c].setVisible(true);
                }
                fila++;
            }
        }
        limpiarFilasGastosDesde(fila);
        lblEstadoGastos.setText("Resumen general de todos los presupuestos creados.");
        lblCondicionGastos.setText("Total de presupuestos registrados: " + sesion.getEstudiante().getPresupuestos().size());
        pintarBannerGastos(COLOR_PANEL, COLOR_PRIMARIO);
    }

    private void mostrarDetallePresupuesto(Presupuesto p) {
        lblTituloTablaGastos.setText("Detalle de gastos registrados");
        String[] titulos = {"Código", "Fecha", "Categoría", "Monto", "Descripción"};
        for (int c = 0; c < 5; c++) {
            encabezadosGastos[c].setText(titulos[c]);
        }

        double gastado = p.calcularTotalGastado();
        double saldo = p.calcularSaldoRestante();
        double porcentaje = Math.round((gastado * 100.0 / p.getMontoLimite()) * 10) / 10.0;
        String mes = Fecha.textoMesAnio(p.getMes(), p.getAnio());

        lblEstadoGastos.setText("Presupuesto " + mes + " (" + p.getIdPresupuesto() + ")  |  Límite: "
                + dinero(p.getMontoLimite()) + "  |  Gastado: " + dinero(gastado)
                + " (" + porcentaje + "%)  |  Saldo: " + dinero(saldo));

        if (!p.verificarLimite()) {
            lblCondicionGastos.setText("Estado: ¡LÍMITE SUPERADO!");
            pintarBannerGastos(COLOR_FONDO_ALERTA, COLOR_ALERTA);
        } else if (gastado >= 0.8 * p.getMontoLimite()) {
            lblCondicionGastos.setText("Estado: Cuidado (+80% del presupuesto usado)");
            pintarBannerGastos(COLOR_FONDO_AVISO, COLOR_AVISO);
        } else {
            lblCondicionGastos.setText("Estado: Dentro del límite");
            pintarBannerGastos(COLOR_FONDO_OK, COLOR_OK);
        }

        int total = p.getGastos().size();
        int inicio = total > MAX_FILAS_GASTOS ? total - MAX_FILAS_GASTOS : 0;
        int fila = 0;
        for (int i = inicio; i < total; i++) {
            Gasto g = p.getGastos().get(i);
            String desc = g.getDescripcion().isEmpty() ? "(sin descripción)" : g.getDescripcion();
            celdasGastos[fila][0].setText(g.getIdGasto());
            celdasGastos[fila][0].setForeground(COLOR_PRIMARIO);
            celdasGastos[fila][1].setText(g.getFecha().toString());
            celdasGastos[fila][2].setText(g.getCategoria());
            celdasGastos[fila][3].setText(dinero(g.getMonto()));
            celdasGastos[fila][4].setText("  " + desc);
            celdasGastos[fila][4].setForeground(Color.DARK_GRAY);
            for (int c = 0; c < 5; c++) {
                celdasGastos[fila][c].setVisible(true);
            }
            fila++;
        }
        limpiarFilasGastosDesde(fila);
    }

private void inicializarVentanaMetas() {
        ventanaMetas = new JFrame("UnsaLife - Metas académicas y tareas");
        ventanaMetas.setSize(1080, 700);
        ventanaMetas.setLayout(new BorderLayout(10, 8));
        ventanaMetas.setDefaultCloseOperation(HIDE_ON_CLOSE);
        ventanaMetas.getContentPane().setBackground(COLOR_FONDO);

        Fecha hoy = sesion.getHoy();

        txtTituloMeta = new JTextField(12);
        txtMateria = new JTextField(12);
        pfMeta = new PanelFecha(hoy, true);
        btnCrearMeta = new JButton("Crear meta");

        cmbMetas = new JComboBox<>();
        cmbMetas.setPrototypeDisplayValue("META-1 | Titulo de meta");
        txtTituloTarea = new JTextField(12);
        txtDescTarea = new JTextField(12);
        pfTarea = new PanelFecha(hoy, true);
        btnAgregarTarea = new JButton("Agregar tarea");

        cmbTareas = new JComboBox<>();
        cmbTareas.setPrototypeDisplayValue("TAR-1 | Titulo de tarea");
        btnCompletarTarea = new JButton("Marcar como completada");
        chkSoloPendientesTareas = new JCheckBox("Mostrar solo tareas pendientes");
        chkSoloPendientesTareas.setBackground(COLOR_PANEL);
        btnVolverMetas = new JButton("Volver");

        estilizarBotonPrimario(btnCrearMeta);
        estilizarBotonPrimario(btnAgregarTarea);
        estilizarBotonSecundario(btnCompletarTarea);
        estilizarBotonSalir(btnVolverMetas);

        JPanel contenedorIzquierdo = new JPanel(new BorderLayout());
        contenedorIzquierdo.setBackground(COLOR_FONDO);

        JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 8));
        panelIzquierdo.setBackground(COLOR_FONDO);

        // Bloque 1: Nueva meta académica
        JPanel colMeta = new JPanel(new BorderLayout(0, 4));
        colMeta.setBackground(COLOR_PANEL);

        JPanel mFilaTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        mFilaTitulo.setBackground(COLOR_PANEL);
        JLabel lblM = new JLabel("1. Nueva meta académica:");
        lblM.setForeground(COLOR_PRIMARIO);
        lblM.setFont(FUENTE_SECCION);
        mFilaTitulo.add(lblM);

        JPanel mCampos = new JPanel(new BorderLayout(6, 0));
        mCampos.setBackground(COLOR_PANEL);
        JPanel mEtiquetas = new JPanel(new GridLayout(2, 1, 0, 4));
        mEtiquetas.setBackground(COLOR_PANEL);
        mEtiquetas.add(new JLabel("   Título:"));
        mEtiquetas.add(new JLabel("   Materia:"));
        JPanel mInputs = new JPanel(new GridLayout(2, 1, 0, 4));
        mInputs.setBackground(COLOR_PANEL);
        mInputs.add(txtTituloMeta);
        mInputs.add(txtMateria);
        mCampos.add(mEtiquetas, BorderLayout.WEST);
        mCampos.add(mInputs, BorderLayout.CENTER);
        mCampos.add(new JLabel("  "), BorderLayout.EAST);

        JPanel mSur = new JPanel(new GridLayout(2, 1, 0, 2));
        mSur.setBackground(COLOR_PANEL);
        JPanel mFilaFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        mFilaFecha.setBackground(COLOR_PANEL);
        mFilaFecha.add(new JLabel("Límite:"));
        mFilaFecha.add(pfMeta);

        JPanel mFilaBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        mFilaBoton.setBackground(COLOR_PANEL);
        mFilaBoton.add(btnCrearMeta);

        mSur.add(mFilaFecha);
        mSur.add(mFilaBoton);

        colMeta.add(mFilaTitulo, BorderLayout.NORTH);
        colMeta.add(mCampos, BorderLayout.CENTER);
        colMeta.add(mSur, BorderLayout.SOUTH);
        panelIzquierdo.add(colMeta, BorderLayout.NORTH);

        // Bloque 2: Nueva tarea asociada
        Color fondoTarea = COLOR_FONDO_BLOQUE;
        pfTarea.setBackground(fondoTarea);
        JPanel colTarea = new JPanel(new BorderLayout(0, 4));
        colTarea.setBackground(fondoTarea);

        JPanel tFilaTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        tFilaTitulo.setBackground(fondoTarea);
        JLabel lblT = new JLabel("2. Nueva tarea asociada:");
        lblT.setForeground(COLOR_PRIMARIO);
        lblT.setFont(FUENTE_SECCION);
        tFilaTitulo.add(lblT);

        JPanel tCampos = new JPanel(new BorderLayout(6, 0));
        tCampos.setBackground(fondoTarea);
        JPanel tEtiquetas = new JPanel(new GridLayout(3, 1, 0, 4));
        tEtiquetas.setBackground(fondoTarea);
        tEtiquetas.add(new JLabel("   Meta:"));
        tEtiquetas.add(new JLabel("   Título:"));
        tEtiquetas.add(new JLabel("   Detalle:"));
        JPanel tInputs = new JPanel(new GridLayout(3, 1, 0, 4));
        tInputs.setBackground(fondoTarea);
        tInputs.add(cmbMetas);
        tInputs.add(txtTituloTarea);
        tInputs.add(txtDescTarea);
        tCampos.add(tEtiquetas, BorderLayout.WEST);
        tCampos.add(tInputs, BorderLayout.CENTER);
        tCampos.add(new JLabel("  "), BorderLayout.EAST);

        JPanel tSur = new JPanel(new GridLayout(2, 1, 0, 2));
        tSur.setBackground(fondoTarea);
        JPanel tFilaFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        tFilaFecha.setBackground(fondoTarea);
        tFilaFecha.add(new JLabel("Límite:"));
        tFilaFecha.add(pfTarea);

        JPanel tFilaBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        tFilaBoton.setBackground(fondoTarea);
        tFilaBoton.add(btnAgregarTarea);

        tSur.add(tFilaFecha);
        tSur.add(tFilaBoton);

        colTarea.add(tFilaTitulo, BorderLayout.NORTH);
        colTarea.add(tCampos, BorderLayout.CENTER);
        colTarea.add(tSur, BorderLayout.SOUTH);
        panelIzquierdo.add(colTarea, BorderLayout.CENTER);

        // Bloque 3: Completar tarea (selector proporcionado sin estirarse)
        JPanel bloqueAccion = new JPanel(new BorderLayout(0, 4));
        bloqueAccion.setBackground(COLOR_PANEL);

        JPanel cFila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        cFila1.setBackground(COLOR_PANEL);
        JLabel lblC = new JLabel("3. Completar tarea:");
        lblC.setForeground(COLOR_PRIMARIO);
        lblC.setFont(FUENTE_SECCION);
        cFila1.add(lblC);

        JPanel cFila2 = new JPanel(new BorderLayout(6, 0));
        cFila2.setBackground(COLOR_PANEL);
        cFila2.add(new JLabel("   Tarea:"), BorderLayout.WEST);
        cFila2.add(cmbTareas, BorderLayout.CENTER);
        cFila2.add(new JLabel("  "), BorderLayout.EAST);

        JPanel cSur = new JPanel(new GridLayout(2, 1, 0, 2));
        cSur.setBackground(COLOR_PANEL);

        JPanel cFila3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        cFila3.setBackground(COLOR_PANEL);
        cFila3.add(btnCompletarTarea);

        JPanel cFila4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        cFila4.setBackground(COLOR_PANEL);
        cFila4.add(chkSoloPendientesTareas);

        cSur.add(cFila3);
        cSur.add(cFila4);

        bloqueAccion.add(cFila1, BorderLayout.NORTH);
        bloqueAccion.add(cFila2, BorderLayout.CENTER);
        bloqueAccion.add(cSur, BorderLayout.SOUTH);
        panelIzquierdo.add(bloqueAccion, BorderLayout.SOUTH);

        contenedorIzquierdo.add(panelIzquierdo, BorderLayout.NORTH);
        ventanaMetas.add(contenedorIzquierdo, BorderLayout.WEST);

        // Panel derecho con aviso y tablas con título
        JPanel centro = new JPanel(new BorderLayout(0, 8));
        centro.setBackground(COLOR_FONDO);

        panelAvisoMetas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        panelAvisoMetas.setBackground(COLOR_FONDO_OK);
        lblAvisoMetas = new JLabel("No tienes tareas vencidas.");
        lblAvisoMetas.setFont(FUENTE_NEGRITA);
        panelAvisoMetas.add(lblAvisoMetas);
        centro.add(panelAvisoMetas, BorderLayout.NORTH);

        JPanel zonaTablas = new JPanel(new BorderLayout(0, 12));
        zonaTablas.setBackground(COLOR_FONDO);

        // Sección Tabla 1: Metas académicas
        JPanel seccionTablaMetas = new JPanel(new BorderLayout(0, 4));
        seccionTablaMetas.setBackground(COLOR_FONDO);

        JPanel tituloTablaMetas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        tituloTablaMetas.setBackground(COLOR_PANEL);
        JLabel lblTitMetas = new JLabel("1. Metas académicas registradas");
        lblTitMetas.setForeground(COLOR_PRIMARIO);
        lblTitMetas.setFont(FUENTE_SECCION);
        tituloTablaMetas.add(lblTitMetas);
        seccionTablaMetas.add(tituloTablaMetas, BorderLayout.NORTH);

        JPanel panelTablaMetas = new JPanel(new GridLayout(MAX_METAS + 1, 5, 2, 2));
        panelTablaMetas.setBackground(COLOR_FONDO);
        panelTablaMetas.add(crearEncabezadoTabla("Código"));
        panelTablaMetas.add(crearEncabezadoTabla("Meta Académica"));
        panelTablaMetas.add(crearEncabezadoTabla("Materia"));
        panelTablaMetas.add(crearEncabezadoTabla("Fecha Límite"));
        panelTablaMetas.add(crearEncabezadoTabla("Progreso"));

        celdasMetas = new JTextField[MAX_METAS][5];
        int[] alinM = {JTextField.CENTER, JTextField.LEFT, JTextField.CENTER, JTextField.CENTER, JTextField.CENTER};
        for (int f = 0; f < MAX_METAS; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            for (int c = 0; c < 5; c++) {
                celdasMetas[f][c] = crearCeldaTabla("", fondo, Color.BLACK, alinM[c]);
                panelTablaMetas.add(celdasMetas[f][c]);
            }
        }
        seccionTablaMetas.add(panelTablaMetas, BorderLayout.CENTER);

        // Sección Tabla 2: Tareas asociadas
        JPanel envolturaTablaTareas = new JPanel(new BorderLayout());
        envolturaTablaTareas.setBackground(COLOR_FONDO);

        JPanel seccionTablaTareas = new JPanel(new BorderLayout(0, 4));
        seccionTablaTareas.setBackground(COLOR_FONDO);

        JPanel tituloTablaTareas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        tituloTablaTareas.setBackground(COLOR_PANEL);
        JLabel lblTitTareas = new JLabel("2. Tareas asociadas a las metas");
        lblTitTareas.setForeground(COLOR_PRIMARIO);
        lblTitTareas.setFont(FUENTE_SECCION);
        tituloTablaTareas.add(lblTitTareas);
        seccionTablaTareas.add(tituloTablaTareas, BorderLayout.NORTH);

        JPanel panelTablaTareas = new JPanel(new GridLayout(MAX_TAREAS + 1, 6, 2, 2));
        panelTablaTareas.setBackground(COLOR_FONDO);
        panelTablaTareas.add(crearEncabezadoTabla("Código"));
        panelTablaTareas.add(crearEncabezadoTabla("Meta"));
        panelTablaTareas.add(crearEncabezadoTabla("Tarea"));
        panelTablaTareas.add(crearEncabezadoTabla("Detalle"));
        panelTablaTareas.add(crearEncabezadoTabla("Límite"));
        panelTablaTareas.add(crearEncabezadoTabla("Estado"));

        celdasTareas = new JTextField[MAX_TAREAS][6];
        int[] alinT = {JTextField.CENTER, JTextField.CENTER, JTextField.LEFT, JTextField.LEFT, JTextField.CENTER, JTextField.CENTER};
        for (int f = 0; f < MAX_TAREAS; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            for (int c = 0; c < 6; c++) {
                celdasTareas[f][c] = crearCeldaTabla("", fondo, Color.BLACK, alinT[c]);
                panelTablaTareas.add(celdasTareas[f][c]);
            }
        }
        seccionTablaTareas.add(panelTablaTareas, BorderLayout.CENTER);

        envolturaTablaTareas.add(seccionTablaTareas, BorderLayout.NORTH);
        zonaTablas.add(seccionTablaMetas, BorderLayout.NORTH);
        zonaTablas.add(envolturaTablaTareas, BorderLayout.CENTER);
        centro.add(zonaTablas, BorderLayout.CENTER);
        ventanaMetas.add(centro, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        panelSur.setBackground(COLOR_FONDO);
        panelSur.add(btnVolverMetas);
        ventanaMetas.add(panelSur, BorderLayout.SOUTH);

        EscuchaMetas escucha = new EscuchaMetas();
        btnCrearMeta.addActionListener(escucha);
        btnAgregarTarea.addActionListener(escucha);
        btnCompletarTarea.addActionListener(escucha);
        chkSoloPendientesTareas.addActionListener(escucha);
        btnVolverMetas.addActionListener(escucha);

        ventanaMetas.setLocationRelativeTo(null);
    }

    private void crearMeta() {
        String titulo = txtTituloMeta.getText().trim();
        String materia = txtMateria.getText().trim();
        Fecha fecha = pfMeta.getFecha();
        if (titulo.isEmpty() || materia.isEmpty()) {
            mensaje(ventanaMetas, "Escribe el título y la materia de la meta.");
        } else if (fecha == null) {
            mensaje(ventanaMetas, "La fecha no es válida: ese mes no tiene ese día.");
        } else {
            MetaAcademica m = new MetaAcademica(sesion.generarId("META"), titulo, materia, fecha);
            sesion.getEstudiante().crearMeta(m);
            guardarCambios(ventanaMetas, "Meta " + m.getIdMeta() + " creada: " + titulo, sesion.guardarMeta(m));
            txtTituloMeta.setText("");
            txtMateria.setText("");
            actualizarMetas();
            mensaje(ventanaMetas, "Meta " + m.getIdMeta() + " creada.");
        }
    }

    private void agregarTarea() {
        if (cmbMetas.getItemCount() == 0) {
            mensaje(ventanaMetas, "Primero crea una meta académica.");
            return;
        }
        MetaAcademica meta = sesion.getEstudiante().buscarMeta(idDe(cmbMetas.getSelectedItem()));
        String titulo = txtTituloTarea.getText().trim();
        String descripcion = txtDescTarea.getText().trim();
        Fecha fechaLimite = pfTarea.getFecha();
        if (meta == null) {
            mensaje(ventanaMetas, "No existe una meta con ese id.");
        } else if (titulo.isEmpty()) {
            mensaje(ventanaMetas, "Escribe el título de la tarea.");
        } else if (fechaLimite == null) {
            mensaje(ventanaMetas, "La fecha no es válida: ese mes no tiene ese día.");
        } else {
            Tarea t = new Tarea(sesion.generarId("TAR"), titulo, descripcion, fechaLimite);
            meta.agregarTarea(t);
            guardarCambios(ventanaMetas, "Tarea " + t.getId() + " agregada a " + meta.getIdMeta() + ": " + titulo,
                    sesion.guardarTarea(t, meta));
            txtTituloTarea.setText("");
            txtDescTarea.setText("");
            actualizarMetas();
            String aviso = "Tarea " + t.getId() + " agregada a " + meta.getIdMeta() + ".";
            if (fechaLimite.esPosteriorA(meta.getFechaLimite())) {
                aviso += "\nNota: la tarea vence después de la fecha límite de la meta.";
            }
            mensaje(ventanaMetas, aviso);
        }
    }

    private void completarTarea() {
        if (cmbTareas.getItemCount() == 0) {
            mensaje(ventanaMetas, "No tienes tareas pendientes por completar.");
            return;
        }
        String idTarea = idDe(cmbTareas.getSelectedItem());
        Tarea tarea = null;
        MetaAcademica meta = null;
        for (MetaAcademica m : sesion.getEstudiante().getMetas()) {
            if (m.buscarTarea(idTarea) != null) {
                meta = m;
                tarea = m.buscarTarea(idTarea);
            }
        }
        if (tarea == null) {
            mensaje(ventanaMetas, "No se encontró esa tarea.");
        } else if (tarea.isCompletada()) {
            mensaje(ventanaMetas, "Esa tarea ya estaba completada.");
        } else {
            tarea.marcarCompletada();
            meta.actualizarProgreso();
            guardarCambios(ventanaMetas, "Tarea " + tarea.getId() + " completada", sesion.completarTarea(tarea));
            actualizarMetas();
            String aviso = "¡Tarea completada! Progreso de la meta: " + (Math.round(meta.getProgreso() * 10) / 10.0) + "%";
            if (meta.estaCumplida()) {
                aviso += "\n¡Felicitaciones, cumpliste la meta \"" + meta.getTitulo() + "\"!";
            }
            mensaje(ventanaMetas, aviso);
        }
    }

    private void actualizarMetas() {
        Estudiante est = sesion.getEstudiante();
        Fecha hoy = sesion.getHoy();
        boolean soloPendientes = chkSoloPendientesTareas.isSelected();

        int metaElegida = cmbMetas.getSelectedIndex();
        cmbMetas.removeAllItems();
        cmbTareas.removeAllItems();
        for (MetaAcademica m : est.getMetas()) {
            cmbMetas.addItem(m.getIdMeta() + " | " + m.getTitulo());
        }
        if (metaElegida >= 0 && metaElegida < cmbMetas.getItemCount()) {
            cmbMetas.setSelectedIndex(metaElegida);
        }

        int totalMetas = est.getMetas().size();
        int inicioM = totalMetas > MAX_METAS ? totalMetas - MAX_METAS : 0;
        int filaM = 0;
        for (int i = inicioM; i < totalMetas; i++) {
            MetaAcademica m = est.getMetas().get(i);
            double prog = Math.round(m.getProgreso() * 10) / 10.0;
            Color colorProg = m.estaCumplida() ? COLOR_OK : COLOR_PRIMARIO;

            celdasMetas[filaM][0].setText(m.getIdMeta());
            celdasMetas[filaM][0].setForeground(COLOR_PRIMARIO);
            celdasMetas[filaM][1].setText("  " + m.getTitulo());
            celdasMetas[filaM][2].setText(m.getMateria());
            celdasMetas[filaM][3].setText(m.getFechaLimite().toString());
            celdasMetas[filaM][4].setText(prog + " %");
            celdasMetas[filaM][4].setForeground(colorProg);
            for (int c = 0; c < 5; c++) {
                celdasMetas[filaM][c].setVisible(true);
            }
            filaM++;
        }
        for (int f = filaM; f < MAX_METAS; f++) {
            for (int c = 0; c < 5; c++) {
                celdasMetas[f][c].setText("");
                celdasMetas[f][c].setVisible(false);
            }
        }

        int vencidas = 0;
        int pendientes = 0;
        int cumplidas = 0;
        int filaT = 0;
        for (MetaAcademica m : est.getMetas()) {
            if (m.estaCumplida()) {
                cumplidas++;
            }
            for (Tarea t : m.getTareas()) {
                boolean vencida = !t.isCompletada() && t.estaVencida(hoy);
                if (!t.isCompletada()) {
                    pendientes++;
                    cmbTareas.addItem(t.getId() + " | " + t.getTitulo() + " (" + m.getIdMeta() + ")");
                }
                if (vencida) {
                    vencidas++;
                }
                if ((!soloPendientes || !t.isCompletada()) && filaT < MAX_TAREAS) {
                    String desc = t.getDescripcion().isEmpty() ? "(sin detalle)" : t.getDescripcion();
                    String estadoTxt;
                    Color colorEstado;
                    if (t.isCompletada()) {
                        estadoTxt = "Completada";
                        colorEstado = COLOR_OK;
                    } else if (vencida) {
                        estadoTxt = "VENCIDA";
                        colorEstado = COLOR_ALERTA;
                    } else {
                        estadoTxt = "Pendiente";
                        colorEstado = COLOR_AVISO;
                    }

                    celdasTareas[filaT][0].setText(t.getId());
                    celdasTareas[filaT][0].setForeground(COLOR_PRIMARIO);
                    celdasTareas[filaT][1].setText(m.getIdMeta());
                    celdasTareas[filaT][2].setText("  " + t.getTitulo());
                    celdasTareas[filaT][3].setText("  " + desc);
                    celdasTareas[filaT][4].setText(t.getFechaLimite().toString());
                    celdasTareas[filaT][5].setText(estadoTxt);
                    celdasTareas[filaT][5].setForeground(colorEstado);
                    for (int c = 0; c < 6; c++) {
                        celdasTareas[filaT][c].setVisible(true);
                    }
                    filaT++;
                }
            }
        }
        for (int f = filaT; f < MAX_TAREAS; f++) {
            for (int c = 0; c < 6; c++) {
                celdasTareas[f][c].setText("");
                celdasTareas[f][c].setVisible(false);
            }
        }

        String resumen = "Metas: " + est.getMetas().size() + " (" + cumplidas + " cumplidas) | Tareas pendientes: " + pendientes;
        if (vencidas > 0) {
            lblAvisoMetas.setText(resumen + " | ¡Tareas vencidas: " + vencidas + "!");
            lblAvisoMetas.setForeground(COLOR_ALERTA);
            panelAvisoMetas.setBackground(COLOR_FONDO_ALERTA);
        } else {
            lblAvisoMetas.setText(resumen + " | Sin tareas vencidas.");
            lblAvisoMetas.setForeground(COLOR_OK);
            panelAvisoMetas.setBackground(COLOR_FONDO_OK);
        }
    }

    private void inicializarVentanaActividades() {
        ventanaActividades = new JFrame("UnsaLife - Actividades");
        ventanaActividades.setSize(1020, 560);
        ventanaActividades.setLayout(new BorderLayout(10, 8));
        ventanaActividades.setDefaultCloseOperation(HIDE_ON_CLOSE);
        ventanaActividades.getContentPane().setBackground(COLOR_FONDO);

        txtTituloAct = new JTextField(15);
        txtDescripcionAct = new JTextField(15);
        panelFechaAct = new PanelFecha(sesion.getHoy(), true);
        cmbActividades = new JComboBox<>();
        chkSoloPendientesAct = new JCheckBox("Mostrar solo actividades pendientes");
        chkSoloPendientesAct.setBackground(COLOR_FONDO_BLOQUE);

        btnCrearAct = new JButton("Registrar actividad");
        btnCompletarAct = new JButton("Marcar como completada");
        btnVolverAct = new JButton("Volver");

        estilizarBotonPrimario(btnCrearAct);
        estilizarBotonSecundario(btnCompletarAct);
        estilizarBotonSalir(btnVolverAct);

        JPanel contenedorIzquierdo = new JPanel(new BorderLayout());
        contenedorIzquierdo.setBackground(COLOR_FONDO);

        JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 10));
        panelIzquierdo.setBackground(COLOR_FONDO);

        // Bloque 1: Nueva actividad (botón centrado)
        JPanel bloque1 = new JPanel(new BorderLayout(0, 4));
        bloque1.setBackground(COLOR_PANEL);

        JPanel filaTitulo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        filaTitulo.setBackground(COLOR_PANEL);
        JLabel lblSec1 = new JLabel("1. Nueva actividad:");
        lblSec1.setForeground(COLOR_PRIMARIO);
        lblSec1.setFont(FUENTE_SECCION);
        filaTitulo.add(lblSec1);

        JPanel camposAct = new JPanel(new GridLayout(2, 2, 6, 4));
        camposAct.setBackground(COLOR_PANEL);
        camposAct.add(new JLabel("   Título:"));
        camposAct.add(txtTituloAct);
        camposAct.add(new JLabel("   Descripción:"));
        camposAct.add(txtDescripcionAct);

        JPanel bloque1Sur = new JPanel(new GridLayout(2, 1, 0, 2));
        bloque1Sur.setBackground(COLOR_PANEL);
        JPanel filaFecha = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 2));
        filaFecha.setBackground(COLOR_PANEL);
        filaFecha.add(new JLabel("Fecha:"));
        filaFecha.add(panelFechaAct);

        JPanel filaBtnAct = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        filaBtnAct.setBackground(COLOR_PANEL);
        filaBtnAct.add(btnCrearAct);

        bloque1Sur.add(filaFecha);
        bloque1Sur.add(filaBtnAct);

        bloque1.add(filaTitulo, BorderLayout.NORTH);
        bloque1.add(camposAct, BorderLayout.CENTER);
        bloque1.add(bloque1Sur, BorderLayout.SOUTH);
        panelIzquierdo.add(bloque1, BorderLayout.NORTH);

        // Bloque 2: Gestionar actividades (botón centrado)
        JPanel bloque2 = new JPanel(new GridLayout(0, 1, 0, 3));
        bloque2.setBackground(COLOR_FONDO_BLOQUE);

        JPanel gFila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        gFila1.setBackground(COLOR_FONDO_BLOQUE);
        JLabel lblSec2 = new JLabel("2. Gestionar:");
        lblSec2.setForeground(COLOR_PRIMARIO);
        lblSec2.setFont(FUENTE_SECCION);
        gFila1.add(lblSec2);

        JPanel gFila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        gFila2.setBackground(COLOR_FONDO_BLOQUE);
        gFila2.add(new JLabel("Actividad:"));
        gFila2.add(cmbActividades);

        JPanel gFila3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        gFila3.setBackground(COLOR_FONDO_BLOQUE);
        gFila3.add(btnCompletarAct);

        JPanel gFila4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 3));
        gFila4.setBackground(COLOR_FONDO_BLOQUE);
        gFila4.add(chkSoloPendientesAct);

        bloque2.add(gFila1);
        bloque2.add(gFila2);
        bloque2.add(gFila3);
        bloque2.add(gFila4);
        panelIzquierdo.add(bloque2, BorderLayout.CENTER);

        contenedorIzquierdo.add(panelIzquierdo, BorderLayout.NORTH);
        ventanaActividades.add(contenedorIzquierdo, BorderLayout.WEST);

        // Panel derecho con resumen y tabla
        JPanel centro = new JPanel(new BorderLayout(0, 6));
        centro.setBackground(COLOR_FONDO);

        JPanel franjaResumen = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        franjaResumen.setBackground(COLOR_PANEL);
        lblResumenAct = new JLabel("Resumen de actividades");
        lblResumenAct.setForeground(COLOR_PRIMARIO);
        lblResumenAct.setFont(FUENTE_SECCION);
        franjaResumen.add(lblResumenAct);
        centro.add(franjaResumen, BorderLayout.NORTH);

        JPanel envolturaTablaAct = new JPanel(new BorderLayout());
        envolturaTablaAct.setBackground(COLOR_FONDO);

        JPanel panelTablaActividades = new JPanel(new GridLayout(MAX_ACTIVIDADES + 1, 5, 2, 2));
        panelTablaActividades.setBackground(COLOR_FONDO);
        panelTablaActividades.add(crearEncabezadoTabla("Código"));
        panelTablaActividades.add(crearEncabezadoTabla("Actividad"));
        panelTablaActividades.add(crearEncabezadoTabla("Descripción"));
        panelTablaActividades.add(crearEncabezadoTabla("Fecha"));
        panelTablaActividades.add(crearEncabezadoTabla("Estado"));

        celdasActividades = new JTextField[MAX_ACTIVIDADES][5];
        int[] alineaciones = {JTextField.CENTER, JTextField.LEFT, JTextField.LEFT, JTextField.CENTER, JTextField.CENTER};
        for (int f = 0; f < MAX_ACTIVIDADES; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            for (int c = 0; c < 5; c++) {
                celdasActividades[f][c] = crearCeldaTabla("", fondo, Color.BLACK, alineaciones[c]);
                panelTablaActividades.add(celdasActividades[f][c]);
            }
        }
        envolturaTablaAct.add(panelTablaActividades, BorderLayout.NORTH);
        centro.add(envolturaTablaAct, BorderLayout.CENTER);
        ventanaActividades.add(centro, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        panelSur.setBackground(COLOR_FONDO);
        panelSur.add(btnVolverAct);
        ventanaActividades.add(panelSur, BorderLayout.SOUTH);

        EscuchaActividades escucha = new EscuchaActividades();
        btnCrearAct.addActionListener(escucha);
        btnCompletarAct.addActionListener(escucha);
        chkSoloPendientesAct.addActionListener(escucha);
        btnVolverAct.addActionListener(escucha);

        ventanaActividades.setLocationRelativeTo(null);
    }

    private void crearActividad() {
        String titulo = txtTituloAct.getText().trim();
        String descripcion = txtDescripcionAct.getText().trim();
        Fecha fecha = panelFechaAct.getFecha();

        if (titulo.isEmpty()) {
            mensaje(ventanaActividades, "Escribe el título de la actividad.");
        } else if (fecha == null) {
            mensaje(ventanaActividades, "Selecciona una fecha válida.");
        } else {
            Actividad actividad = new Actividad(
                    sesion.generarId("ACT"), titulo, descripcion, fecha);
            sesion.getEstudiante().agregarActividad(actividad);
            guardarCambios(ventanaActividades, "Actividad " + actividad.getId() + " registrada: " + titulo,
                    sesion.guardarActividad(actividad));
            txtTituloAct.setText("");
            txtDescripcionAct.setText("");
            actualizarActividades();
            mensaje(ventanaActividades, "Actividad registrada correctamente.");
        }
    }

    private void completarActividad() {
        if (cmbActividades.getSelectedItem() == null) {
            mensaje(ventanaActividades, "No hay actividades pendientes.");
            return;
        }
        String id = idDe(cmbActividades.getSelectedItem());
        Actividad actividad = sesion.getEstudiante().buscarActividad(id);
        if (actividad != null) {
            actividad.marcarCompletada();
            guardarCambios(ventanaActividades, "Actividad " + actividad.getId() + " completada",
                    sesion.completarActividad(actividad));
            actualizarActividades();
            mensaje(ventanaActividades, "Actividad completada.");
        }
    }

    private void actualizarActividades() {
        Estudiante estudiante = sesion.getEstudiante();
        Fecha hoy = sesion.getHoy();
        boolean soloPendientes = chkSoloPendientesAct.isSelected();
        cmbActividades.removeAllItems();

        int total = estudiante.getActividades().size();
        int pendientes = 0;
        int completadas = 0;
        int paraHoy = 0;

        for (Actividad a : estudiante.getActividades()) {
            if (a.isCompletada()) {
                completadas++;
            } else {
                pendientes++;
                cmbActividades.addItem(a.getId() + " | " + a.getTitulo());
                if (a.getFecha().equals(hoy)) {
                    paraHoy++;
                }
            }
        }
        lblResumenAct.setText("Total: " + total + "   |   Para hoy: " + paraHoy
                + "   |   Pendientes: " + pendientes + "   |   Completadas: " + completadas);

        int fila = 0;
        for (Actividad actividad : estudiante.getActividades()) {
            if ((!soloPendientes || !actividad.isCompletada()) && fila < MAX_ACTIVIDADES) {
                String desc = actividad.getDescripcion().isEmpty() ? "(sin descripción)" : actividad.getDescripcion();
                String fechaTxt = actividad.getFecha().toString();
                if (!actividad.isCompletada() && actividad.getFecha().equals(hoy)) {
                    fechaTxt = fechaTxt + " [HOY]";
                }
                String estadoTxt = actividad.isCompletada() ? "Completada" : "Pendiente";
                Color colorEstado = actividad.isCompletada() ? COLOR_OK : COLOR_AVISO;

                celdasActividades[fila][0].setText(actividad.getId());
                celdasActividades[fila][0].setForeground(COLOR_PRIMARIO);
                celdasActividades[fila][1].setText("  " + actividad.getTitulo());
                celdasActividades[fila][2].setText("  " + desc);
                celdasActividades[fila][3].setText(fechaTxt);
                celdasActividades[fila][4].setText(estadoTxt);
                celdasActividades[fila][4].setForeground(colorEstado);
                for (int c = 0; c < 5; c++) {
                    celdasActividades[fila][c].setVisible(true);
                }
                fila++;
            }
        }
        for (int f = fila; f < MAX_ACTIVIDADES; f++) {
            for (int c = 0; c < 5; c++) {
                celdasActividades[f][c].setText("");
                celdasActividades[f][c].setVisible(false);
            }
        }
    }

    private void inicializarVentanaReportes() {
        ventanaReportes = new JFrame("UnsaLife - Reportes mensuales");
        ventanaReportes.setSize(1020, 560);
        ventanaReportes.setLayout(new BorderLayout(10, 8));
        ventanaReportes.setDefaultCloseOperation(HIDE_ON_CLOSE);
        ventanaReportes.getContentPane().setBackground(COLOR_FONDO);

        rbGenerar = new JRadioButton("Generar reporte del mes", true);
        rbVer = new JRadioButton("Ver reportes ya generados");
        rbGenerar.setBackground(COLOR_PANEL);
        rbVer.setBackground(COLOR_PANEL);

        grupoModo = new ButtonGroup();
        grupoModo.add(rbGenerar);
        grupoModo.add(rbVer);

        pfReporte = new PanelFecha(sesion.getHoy(), false);
        pfReporte.setBackground(COLOR_FONDO_BLOQUE);
        chkGrafico = new JCheckBox("Incluir desglose por categoría", true);
        chkGrafico.setBackground(COLOR_FONDO_BLOQUE);

        btnAceptarRep = new JButton("Aceptar");
        btnExportarRep = new JButton("Exportar a .txt");
        btnVolverRep = new JButton("Volver");
        estilizarBotonPrimario(btnAceptarRep);
        estilizarBotonSecundario(btnExportarRep);
        estilizarBotonSalir(btnVolverRep);

        JPanel contenedorIzquierdo = new JPanel(new BorderLayout());
        contenedorIzquierdo.setBackground(COLOR_FONDO);

        JPanel panelIzquierdo = new JPanel(new BorderLayout(0, 10));
        panelIzquierdo.setBackground(COLOR_FONDO);

        // Bloque 1: Modo de consulta
        JPanel bloque1 = new JPanel(new GridLayout(0, 1, 0, 2));
        bloque1.setBackground(COLOR_PANEL);

        JPanel fila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 3));
        fila1.setBackground(COLOR_PANEL);
        JLabel lblModo = new JLabel("1. Modo de consulta:");
        lblModo.setForeground(COLOR_PRIMARIO);
        lblModo.setFont(FUENTE_SECCION);
        fila1.add(lblModo);

        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        fila2.setBackground(COLOR_PANEL);
        fila2.add(rbGenerar);

        JPanel fila3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 2));
        fila3.setBackground(COLOR_PANEL);
        fila3.add(rbVer);

        bloque1.add(fila1);
        bloque1.add(fila2);
        bloque1.add(fila3);
        panelIzquierdo.add(bloque1, BorderLayout.NORTH);

        // Bloque 2: Período y acciones (botones centrados)
        JPanel bloque2 = new JPanel(new GridLayout(0, 1, 0, 3));
        bloque2.setBackground(COLOR_FONDO_BLOQUE);

        JPanel pFila1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 3));
        pFila1.setBackground(COLOR_FONDO_BLOQUE);
        JLabel lblParam = new JLabel("2. Período y opciones:");
        lblParam.setForeground(COLOR_PRIMARIO);
        lblParam.setFont(FUENTE_SECCION);
        pFila1.add(lblParam);

        JPanel pFila2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 3));
        pFila2.setBackground(COLOR_FONDO_BLOQUE);
        pFila2.add(new JLabel("Período:"));
        pFila2.add(pfReporte);

        JPanel pFila3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 3));
        pFila3.setBackground(COLOR_FONDO_BLOQUE);
        pFila3.add(chkGrafico);

        JPanel pFila4 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        pFila4.setBackground(COLOR_FONDO_BLOQUE);
        pFila4.add(btnAceptarRep);
        pFila4.add(btnExportarRep);

        bloque2.add(pFila1);
        bloque2.add(pFila2);
        bloque2.add(pFila3);
        bloque2.add(pFila4);
        panelIzquierdo.add(bloque2, BorderLayout.CENTER);

        contenedorIzquierdo.add(panelIzquierdo, BorderLayout.NORTH);
        ventanaReportes.add(contenedorIzquierdo, BorderLayout.WEST);

        // Panel derecho con resumen y tabla
        JPanel centro = new JPanel(new BorderLayout(0, 6));
        centro.setBackground(COLOR_FONDO);

        JPanel franjaResumen = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        franjaResumen.setBackground(COLOR_PANEL);
        lblResumenRep = new JLabel("Elige una opción y pulsa Aceptar.");
        lblResumenRep.setForeground(COLOR_PRIMARIO);
        lblResumenRep.setFont(FUENTE_SECCION);
        franjaResumen.add(lblResumenRep);
        centro.add(franjaResumen, BorderLayout.NORTH);

        JPanel envolturaTablaRep = new JPanel(new BorderLayout());
        envolturaTablaRep.setBackground(COLOR_FONDO);

        JPanel panelTablaReporte = new JPanel(new GridLayout(MAX_FILAS_REP + 1, 5, 2, 2));
        panelTablaReporte.setBackground(COLOR_FONDO);

        encabezadosReporte = new JTextField[5];
        String[] titulos = {"Categoría", "Monto Gastado", "Porcentaje", "-", "-"};
        for (int c = 0; c < 5; c++) {
            encabezadosReporte[c] = crearEncabezadoTabla(titulos[c]);
            encabezadosReporte[c].setVisible(c < 3);
            panelTablaReporte.add(encabezadosReporte[c]);
        }

        celdasReporte = new JTextField[MAX_FILAS_REP][5];
        for (int f = 0; f < MAX_FILAS_REP; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            for (int c = 0; c < 5; c++) {
                celdasReporte[f][c] = crearCeldaTabla("", fondo, Color.BLACK, JTextField.CENTER);
                celdasReporte[f][c].setVisible(false);
                panelTablaReporte.add(celdasReporte[f][c]);
            }
        }
        envolturaTablaRep.add(panelTablaReporte, BorderLayout.NORTH);
        centro.add(envolturaTablaRep, BorderLayout.CENTER);
        ventanaReportes.add(centro, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        panelSur.setBackground(COLOR_FONDO);
        panelSur.add(btnVolverRep);
        ventanaReportes.add(panelSur, BorderLayout.SOUTH);

        EscuchaReportes escucha = new EscuchaReportes();
        rbGenerar.addActionListener(escucha);
        rbVer.addActionListener(escucha);
        btnAceptarRep.addActionListener(escucha);
        btnExportarRep.addActionListener(escucha);
        btnVolverRep.addActionListener(escucha);

        ventanaReportes.setLocationRelativeTo(null);
    }

    private void generarReporte() {
        Fecha fecha = pfReporte.getFecha();
        Estudiante est = sesion.getEstudiante();
        ReporteMensual reporte = est.generarReporte(fecha, sesion.gastosPorCategoria(fecha));
        ultimoReporte = reporte;
        guardarCambios(ventanaReportes, "Reporte " + reporte.getIdReporte() + " generado", sesion.guardarReporte(reporte));
        Presupuesto p = est.buscarPresupuesto(fecha);

        String estadoPres = "Sin presupuesto";
        if (p != null) {
            estadoPres = p.verificarLimite()
                    ? "Saldo: " + dinero(p.calcularSaldoRestante())
                    : "Excedido: " + dinero(-p.calcularSaldoRestante());
        }
        lblResumenRep.setText("Período: " + Fecha.textoMesAnio(fecha.getMes(), fecha.getAnio())
                + " | Gastado: " + dinero(reporte.getTotalGastos())
                + " (" + estadoPres + ")"
                + " | Metas cumplidas: " + reporte.getMetasCumplidas()
                + " | Actividades realizadas: " + reporte.getActividadesRealizadas());

        String[] titulos = {"Categoría", "Monto Gastado", "Porcentaje del Total", "-", "-"};
        for (int c = 0; c < 5; c++) {
            encabezadosReporte[c].setText(titulos[c]);
            encabezadosReporte[c].setVisible(c < 3);
        }

        int fila = 0;
        if (chkGrafico.isSelected() && p != null && !p.getGastos().isEmpty()) {
            HashMap<String, Double> porCategoria = new HashMap<>();
            for (Gasto g : p.getGastos()) {
                double acum = porCategoria.containsKey(g.getCategoria()) ? porCategoria.get(g.getCategoria()) : 0.0;
                porCategoria.put(g.getCategoria(), acum + g.getMonto());
            }

            for (String cat : porCategoria.keySet()) {
                if (fila < MAX_FILAS_REP) {
                    double monto = porCategoria.get(cat);
                    double porc = Math.round((monto * 100.0 / reporte.getTotalGastos()) * 10) / 10.0;

                    celdasReporte[fila][0].setText(cat);
                    celdasReporte[fila][0].setForeground(COLOR_PRIMARIO);
                    celdasReporte[fila][1].setText(dinero(monto));
                    celdasReporte[fila][2].setText(porc + " %");
                    celdasReporte[fila][2].setForeground(COLOR_OK);
                    for (int c = 0; c < 5; c++) {
                        celdasReporte[fila][c].setVisible(c < 3);
                    }
                    fila++;
                }
            }
        }
        for (int f = fila; f < MAX_FILAS_REP; f++) {
            for (int c = 0; c < 5; c++) {
                celdasReporte[f][c].setText("");
                celdasReporte[f][c].setVisible(false);
            }
        }
    }

    private void verReportes() {
        lblResumenRep.setText("Reportes generados y guardados.");
        String[] titulos = {"Código", "Período", "Total Gastos", "Metas Cumplidas", "Actividades Realizadas"};
        for (int c = 0; c < 5; c++) {
            encabezadosReporte[c].setText(titulos[c]);
            encabezadosReporte[c].setVisible(true);
        }

        int fila = 0;
        for (ReporteMensual r : sesion.getEstudiante().getReportes()) {
            if (fila < MAX_FILAS_REP) {
                celdasReporte[fila][0].setText(r.getIdReporte());
                celdasReporte[fila][0].setForeground(COLOR_PRIMARIO);
                celdasReporte[fila][1].setText(Fecha.textoMesAnio(r.getMes(), r.getAnio()));
                celdasReporte[fila][2].setText(dinero(r.getTotalGastos()));
                celdasReporte[fila][3].setText("" + r.getMetasCumplidas());
                celdasReporte[fila][3].setForeground(COLOR_OK);
                celdasReporte[fila][4].setText("" + r.getActividadesRealizadas());
                celdasReporte[fila][4].setForeground(COLOR_PRIMARIO);
                for (int c = 0; c < 5; c++) {
                    celdasReporte[fila][c].setVisible(true);
                }
                fila++;
            }
        }
        for (int f = fila; f < MAX_FILAS_REP; f++) {
            for (int c = 0; c < 5; c++) {
                celdasReporte[f][c].setText("");
                celdasReporte[f][c].setVisible(false);
            }
        }
    }

    private void exportarReporte() {
        if (ultimoReporte == null) {
            mensaje(ventanaReportes, "Primero genera un reporte del mes (opción \"Generar reporte del mes\" y Aceptar).");
            return;
        }
        String archivo = sesion.getArchivoReporte(ultimoReporte);
        if (sesion.exportarReporte(ultimoReporte)) {
            sesion.registrarHistorial("Reporte " + ultimoReporte.getIdReporte() + " exportado a " + archivo);
            mensaje(ventanaReportes, "Reporte exportado en el archivo:\n" + archivo);
        } else {
            mensaje(ventanaReportes, "No se pudo escribir el archivo " + archivo + ".");
        }
    }

    private void inicializarVentanaHistorial() {
        ventanaHistorial = new JFrame("UnsaLife - Historial de acciones");
        ventanaHistorial.setSize(920, 540);
        ventanaHistorial.setLayout(new BorderLayout(8, 8));
        ventanaHistorial.setDefaultCloseOperation(HIDE_ON_CLOSE);
        ventanaHistorial.getContentPane().setBackground(COLOR_FONDO);

        JPanel franjaResumen = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        franjaResumen.setBackground(COLOR_PANEL);
        lblResumenHist = new JLabel("Aún no hay acciones registradas.");
        lblResumenHist.setForeground(COLOR_PRIMARIO);
        lblResumenHist.setFont(FUENTE_SECCION);
        franjaResumen.add(lblResumenHist);
        ventanaHistorial.add(franjaResumen, BorderLayout.NORTH);

        JPanel envolturaTablaHist = new JPanel(new BorderLayout());
        envolturaTablaHist.setBackground(COLOR_FONDO);

        JPanel panelTabla = new JPanel(new GridLayout(MAX_FILAS_HIST + 1, 1, 2, 2));
        panelTabla.setBackground(COLOR_FONDO);
        panelTabla.add(crearEncabezadoTabla("Fecha y hora  |  Acción"));
        celdasHistorial = new JTextField[MAX_FILAS_HIST];
        for (int f = 0; f < MAX_FILAS_HIST; f++) {
            Color fondo = (f % 2 == 0) ? COLOR_PANEL : COLOR_FILA_IMPAR;
            celdasHistorial[f] = crearCeldaTabla("", fondo, Color.BLACK, JTextField.LEFT);
            celdasHistorial[f].setVisible(false);
            panelTabla.add(celdasHistorial[f]);
        }
        envolturaTablaHist.add(panelTabla, BorderLayout.NORTH);
        ventanaHistorial.add(envolturaTablaHist, BorderLayout.CENTER);

        btnVolverHist = new JButton("Volver");
        estilizarBotonSalir(btnVolverHist);
        JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 6));
        panelSur.setBackground(COLOR_FONDO);
        panelSur.add(btnVolverHist);
        ventanaHistorial.add(panelSur, BorderLayout.SOUTH);

        btnVolverHist.addActionListener(new EscuchaHistorial());

        ventanaHistorial.setLocationRelativeTo(null);
    }

    private void actualizarHistorial() {
        ArrayList<String> lineas = sesion.leerHistorial();
        int total = lineas.size();
        if (total == 0) {
            lblResumenHist.setText("Aún no hay acciones registradas.");
        } else {
            int mostradas = Math.min(total, MAX_FILAS_HIST);
            lblResumenHist.setText("Mostrando las últimas " + mostradas + " de " + total
                    + " acciones (la más reciente arriba). Base de datos: " + sesion.getNombreBD());
        }
        int fila = 0;
        for (int i = total - 1; i >= 0 && fila < MAX_FILAS_HIST; i--) {
            celdasHistorial[fila].setText("  " + lineas.get(i));
            celdasHistorial[fila].setVisible(true);
            fila++;
        }
        for (int f = fila; f < MAX_FILAS_HIST; f++) {
            celdasHistorial[f].setText("");
            celdasHistorial[f].setVisible(false);
        }
    }

    private class EscuchaIngresar implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String nombre = txtNombre.getText().trim();
            String correo = txtCorreo.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(Main.this, "Escribe tu nombre.");
            } else if (correo.indexOf('@') < 1 || correo.length() < 5) {
                JOptionPane.showMessageDialog(Main.this, "Escribe un correo válido (ej. nombre@unsa.edu.pe).");
            } else if (tieneCaracteresNoPermitidos(correo)) {
                JOptionPane.showMessageDialog(Main.this, "El correo no puede contener los caracteres \\ / : * ? \" < > |");
            } else {
                int resultado = sesion.cargar(correo);
                if (resultado == 2) {
                    JOptionPane.showMessageDialog(Main.this, "No se pudo leer la base de datos " + sesion.getNombreBD()
                            + ".\n" + sesion.getError() + "\n"
                            + "Revisa que MySQL esté encendido, que ya ejecutaste unsalife.sql\n"
                            + "y que el usuario y la clave de BaseDatos.java sean correctos.");
                    return;
                }
                if (resultado == 0) {
                    Estudiante est = sesion.getEstudiante();
                    cargarDatosEstudiante();
                    sesion.registrarHistorial("Inicio de sesión");
                    mensaje(Main.this, "Bienvenido de nuevo, " + est.getNombre() + ".\nSe cargaron tus datos guardados:\n"
                            + "  Presupuestos: " + est.getPresupuestos().size() + "\n"
                            + "  Metas: " + est.getMetas().size() + "\n"
                            + "  Actividades: " + est.getActividades().size() + "\n"
                            + "  Reportes: " + est.getReportes().size());
                } else {
                    sesion.iniciarEstudiante(nombre, correo);
                    cargarDatosEstudiante();
                    guardarCambios(Main.this, "Cuenta creada para " + nombre, sesion.guardarEstudiante());
                }
                actualizarResumenPrincipal();
                ventanaPrincipal.setVisible(true);
                setVisible(false);
            }
        }
    }

    private class EscuchaMenu implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnGastos) {
                cargarEstadoInicialGastos();
                ventanaGastos.setVisible(true);
            } else if (e.getSource() == btnMetas) {
                actualizarMetas();
                ventanaMetas.setVisible(true);
            } else if (e.getSource() == btnActividades) {
                actualizarActividades();
                ventanaActividades.setVisible(true);
            } else if (e.getSource() == btnReportes) {
                ventanaReportes.setVisible(true);
            } else if (e.getSource() == btnHistorial) {
                actualizarHistorial();
                ventanaHistorial.setVisible(true);
            } else if (e.getSource() == btnActualizar) {
                actualizarResumenPrincipal();
            } else if (e.getSource() == btnSalir) {
                System.exit(0);
            }
        }
    }

    private class EscuchaGastos implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnCrearPresupuesto) {
                crearPresupuesto();
            } else if (e.getSource() == btnRegistrarGasto) {
                registrarGasto();
            } else if (e.getSource() == btnVerDetalle) {
                verDetallePresupuesto();
            } else if (e.getSource() == btnVerTodos) {
                verTodosPresupuestos();
            } else if (e.getSource() == btnVolverGastos) {
                ventanaGastos.setVisible(false);
            }
        }
    }

    private class EscuchaMetas implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnCrearMeta) {
                crearMeta();
            } else if (e.getSource() == btnAgregarTarea) {
                agregarTarea();
            } else if (e.getSource() == btnCompletarTarea) {
                completarTarea();
            } else if (e.getSource() == chkSoloPendientesTareas) {
                actualizarMetas();
            } else if (e.getSource() == btnVolverMetas) {
                ventanaMetas.setVisible(false);
            }
        }
    }

    private class EscuchaActividades implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnCrearAct) {
                crearActividad();
            } else if (e.getSource() == btnCompletarAct) {
                completarActividad();
            } else if (e.getSource() == chkSoloPendientesAct) {
                actualizarActividades();
            } else if (e.getSource() == btnVolverAct) {
                ventanaActividades.setVisible(false);
            }
        }
    }

    private class EscuchaReportes implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == rbGenerar) {
                pfReporte.setHabilitado(true);
                chkGrafico.setEnabled(true);
            } else if (e.getSource() == rbVer) {
                pfReporte.setHabilitado(false);
                chkGrafico.setEnabled(false);
            } else if (e.getSource() == btnAceptarRep) {
                if (rbGenerar.isSelected()) {
                    generarReporte();
                } else {
                    verReportes();
                }
            } else if (e.getSource() == btnExportarRep) {
                exportarReporte();
            } else if (e.getSource() == btnVolverRep) {
                ventanaReportes.setVisible(false);
            }
        }
    }

    private class EscuchaHistorial implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == btnVolverHist) {
                ventanaHistorial.setVisible(false);
            }
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
