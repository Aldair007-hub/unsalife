import java.io.*;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public class Sesion {

    private Estudiante estudiante;
    private Fecha hoy;
    private HashMap<String, Integer> contadores = new HashMap<>();
    private BaseDatos bd = new BaseDatos();

    public Sesion() {
        this.hoy = new Fecha(new Date());
        this.estudiante = new Estudiante("", "", "");
    }

    public Sesion(String nombre, String correo) {
        this.hoy = new Fecha(new Date());
        this.estudiante = new Estudiante(generarId("EST"), nombre, correo);
    }

    public void iniciarEstudiante(String nombre, String correo) {
        this.estudiante = new Estudiante(generarId("EST"), nombre, correo);
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Fecha getHoy() {
        return hoy;
    }

    public String getNombreBD() {
        return bd.getNombreBD() + " (MySQL)";
    }

    public String getError() {
        return bd.getError();
    }

    private int siguienteNumero(String prefijo) {
        int numero = 1;
        if (contadores.containsKey(prefijo)) {
            numero = contadores.get(prefijo) + 1;
        }
        contadores.put(prefijo, numero);
        return numero;
    }

    public String generarId(String prefijo) {
        return prefijo + "-" + siguienteNumero(prefijo);
    }

    private boolean guardarContador(String prefijo) {
        return bd.guardarContador(prefijo, contadores.get(prefijo));
    }

    public int cargar(String correo) {
        if (!bd.conectar()) {
            return 2;
        }
        try {
            HashMap<String, Integer> leidos = bd.leerContadores();
            Estudiante leido = bd.leerEstudiante(correo);
            contadores = leidos;
            if (leido == null) {
                return 1;
            }
            estudiante = leido;
            return 0;
        } catch (SQLException e) {
            return 2;
        }
    }

    public boolean guardarEstudiante() {
        return bd.insertarEstudiante(estudiante) && guardarContador("EST");
    }

    public boolean guardarPresupuesto(Presupuesto p) {
        return bd.insertarPresupuesto(p, estudiante.getIdEstudiante()) && guardarContador("PRE");
    }

    public boolean guardarGasto(Gasto g, String idPresupuesto) {
        return bd.insertarGasto(g, idPresupuesto) && guardarContador("GAS");
    }

    public boolean guardarMeta(MetaAcademica m) {
        return bd.insertarMeta(m, estudiante.getIdEstudiante()) && guardarContador("META");
    }

    public boolean guardarTarea(Tarea t, MetaAcademica m) {
        return bd.insertarTarea(t, m.getIdMeta()) && guardarContador("TAR");
    }

    public boolean completarTarea(Tarea t) {
        return bd.completarTarea(t.getId());
    }

    public boolean guardarActividad(Actividad a) {
        return bd.insertarActividad(a, estudiante.getIdEstudiante()) && guardarContador("ACT");
    }

    public boolean completarActividad(Actividad a) {
        return bd.completarActividad(a.getId());
    }

    public boolean guardarReporte(ReporteMensual r) {
        return bd.guardarReporte(r, estudiante.getIdEstudiante());
    }

    public HashMap<String, Double> gastosPorCategoria(Fecha fecha) {
        if (!bd.conectar()) {
            return estudiante.gastosPorCategoria(fecha);
        }
        try {
            return bd.gastosPorCategoria(estudiante.getIdEstudiante(), fecha.getMes(), fecha.getAnio());
        } catch (SQLException e) {
            return estudiante.gastosPorCategoria(fecha);
        }
    }

    public boolean registrarHistorial(String accion) {
        int numero = siguienteNumero("HIS");
        return bd.insertarHistorial(numero, estudiante.getIdEstudiante(), accion) && guardarContador("HIS");
    }

    public ArrayList<String> leerHistorial() {
        if (!bd.conectar()) {
            return new ArrayList<String>();
        }
        try {
            return bd.leerHistorial(estudiante.getIdEstudiante());
        } catch (SQLException e) {
            return new ArrayList<String>();
        }
    }
    public String getArchivoReporte(ReporteMensual reporte) {
        String mes = "" + reporte.getMes();
        if (reporte.getMes() < 10) {
            mes = "0" + mes;
        }
        return "reporte_" + estudiante.getCorreo().trim().toLowerCase() + "_" + reporte.getAnio() + "-" + mes + ".txt";
    }

    public boolean exportarReporte(ReporteMensual reporte) {
        try {
            PrintWriter fileOut = new PrintWriter(getArchivoReporte(reporte));
            fileOut.println("UNSALIFE - REPORTE MENSUAL");
            fileOut.println("Estudiante: " + estudiante.getNombre() + " (" + estudiante.getCorreo() + ")");
            fileOut.println("Exportado el: " + new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date()));
            fileOut.println();
            fileOut.println(reporte);
            fileOut.println();
            fileOut.print(reporte.generarGrafico());
            fileOut.close();
            return true;
        } catch (FileNotFoundException e) {
            return false;
        }
    }
}
