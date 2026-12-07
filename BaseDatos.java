import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

public class BaseDatos {

    // Datos de conexion: cada integrante cambia el usuario y la clave por los de su MySQL.
    private String nombreBD = "unsalife";
    private String url = "jdbc:mysql://localhost:3306/unsalife?useSSL=false&allowPublicKeyRetrieval=true";
    private String usuario = "root";
    private String clave = "admin";

    private Connection conexion;
    private String error = "";

    public String getNombreBD() {
        return nombreBD;
    }

    public String getError() {
        return error;
    }

    // ---------------------------------------------------------------
    // Conexion (pasos vistos en clase: driver, URL, DriverManager)
    // ---------------------------------------------------------------
    public boolean conectar() {
        if (conexion != null) {
            try {
                if (!conexion.isClosed()) {
                    return true;
                }
            } catch (SQLException sqle) {
                conexion = null;
            }
        }
        try {
            // cargamos el driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // creamos el objeto Connection a traves de DriverManager
            conexion = DriverManager.getConnection(url, usuario, clave);
            return true;
        } catch (ClassNotFoundException cnfe) {
            error = "No se encontró el driver de MySQL (mysql-connector-j). Agrégalo al proyecto.";
        } catch (SQLException sqle) {
            error = "No se pudo conectar a MySQL: " + sqle.getMessage();
        }
        conexion = null;
        return false;
    }

    // ---------------------------------------------------------------
    // Metodos auxiliares de SQL
    // ---------------------------------------------------------------

    // Convierte un String de Java en un literal de SQL: lo recorta al largo de la
    // columna y duplica las comillas simples para que no rompan la sentencia.
    private String texto(String valor, int maximo) {
        if (valor.length() > maximo) {
            valor = valor.substring(0, maximo);
        }
        valor = valor.replace("\\", "\\\\");
        valor = valor.replace("'", "''");
        return "'" + valor + "'";
    }

    private String dinero(double valor) {
        return "" + (Math.round(valor * 100) / 100.0);
    }

    private String booleano(boolean valor) {
        if (valor) {
            return "TRUE";
        }
        return "FALSE";
    }

    // Ejecuta INSERT, UPDATE o DELETE. Devuelve las filas afectadas o -1 si falla.
    private int ejecutar(String sql) {
        if (!conectar()) {
            return -1;
        }
        try {
            Statement miStatement = conexion.createStatement();
            int filas = miStatement.executeUpdate(sql);
            miStatement.close();
            return filas;
        } catch (SQLException sqle) {
            error = sqle.getMessage();
            return -1;
        }
    }

    // ---------------------------------------------------------------
    // Contadores de codigos
    // ---------------------------------------------------------------
    public HashMap<String, Integer> leerContadores() throws SQLException {
        HashMap<String, Integer> contadores = new HashMap<>();
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery("SELECT prefijo, ultimo FROM contador");
        while (losDatos.next()) {
            contadores.put(losDatos.getString("prefijo"), losDatos.getInt("ultimo"));
        }
        losDatos.close();
        miStatement.close();
        return contadores;
    }

    public boolean guardarContador(String prefijo, int ultimo) {
        int filas = ejecutar("UPDATE contador SET ultimo = " + ultimo + " WHERE prefijo = " + texto(prefijo, 10));
        if (filas == 0) {
            filas = ejecutar("INSERT INTO contador (prefijo, ultimo) VALUES (" + texto(prefijo, 10) + ", " + ultimo + ")");
        }
        return filas >= 0;
    }

    // ---------------------------------------------------------------
    // INSERT / UPDATE / DELETE
    // ---------------------------------------------------------------
    public boolean insertarEstudiante(Estudiante e) {
        return ejecutar("INSERT INTO estudiante (idEstudiante, nombre, correo) VALUES ("
                + texto(e.getIdEstudiante(), 20) + ", " + texto(e.getNombre(), 100) + ", "
                + texto(e.getCorreo(), 100) + ")") >= 0;
    }

    public boolean insertarPresupuesto(Presupuesto p, String idEstudiante) {
        return ejecutar("INSERT INTO presupuesto (idPresupuesto, montoLimite, mes, anio, idEstudiante) VALUES ("
                + texto(p.getIdPresupuesto(), 20) + ", " + dinero(p.getMontoLimite()) + ", "
                + p.getMes() + ", " + p.getAnio() + ", " + texto(idEstudiante, 20) + ")") >= 0;
    }

    public boolean insertarGasto(Gasto g, String idPresupuesto) {
        String registro = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(g.getFechaRegistro());
        return ejecutar("INSERT INTO gasto (idGasto, monto, categoria, fecha, descripcion, fechaRegistro, idPresupuesto) VALUES ("
                + texto(g.getIdGasto(), 20) + ", " + dinero(g.getMonto()) + ", " + texto(g.getCategoria(), 50) + ", "
                + texto(g.getFecha().paraSQL(), 10) + ", " + texto(g.getDescripcion(), 255) + ", "
                + texto(registro, 19) + ", " + texto(idPresupuesto, 20) + ")") >= 0;
    }

    public boolean insertarMeta(MetaAcademica m, String idEstudiante) {
        return ejecutar("INSERT INTO meta_academica (idMeta, titulo, materia, fechaLimite, idEstudiante) VALUES ("
                + texto(m.getIdMeta(), 20) + ", " + texto(m.getTitulo(), 100) + ", " + texto(m.getMateria(), 100) + ", "
                + texto(m.getFechaLimite().paraSQL(), 10) + ", " + texto(idEstudiante, 20) + ")") >= 0;
    }

    public boolean insertarTarea(Tarea t, String idMeta) {
        return ejecutar("INSERT INTO tarea (idTarea, titulo, descripcion, fechaLimite, completada, idMeta) VALUES ("
                + texto(t.getId(), 20) + ", " + texto(t.getTitulo(), 100) + ", " + texto(t.getDescripcion(), 255) + ", "
                + texto(t.getFechaLimite().paraSQL(), 10) + ", " + booleano(t.isCompletada()) + ", "
                + texto(idMeta, 20) + ")") >= 0;
    }

    public boolean completarTarea(String idTarea) {
        return ejecutar("UPDATE tarea SET completada = TRUE WHERE idTarea = " + texto(idTarea, 20)) >= 0;
    }

    public boolean insertarActividad(Actividad a, String idEstudiante) {
        return ejecutar("INSERT INTO actividad (idActividad, titulo, descripcion, fecha, completada, idEstudiante) VALUES ("
                + texto(a.getId(), 20) + ", " + texto(a.getTitulo(), 100) + ", " + texto(a.getDescripcion(), 255) + ", "
                + texto(a.getFecha().paraSQL(), 10) + ", " + booleano(a.isCompletada()) + ", "
                + texto(idEstudiante, 20) + ")") >= 0;
    }

    public boolean completarActividad(String idActividad) {
        return ejecutar("UPDATE actividad SET completada = TRUE WHERE idActividad = " + texto(idActividad, 20)) >= 0;
    }

    // Si el reporte del mes ya existia se borra y se vuelve a insertar con los datos nuevos.
    public boolean guardarReporte(ReporteMensual r, String idEstudiante) {
        String est = texto(idEstudiante, 20);
        String rep = texto(r.getIdReporte(), 20);
        if (ejecutar("DELETE FROM reporte_categoria WHERE idEstudiante = " + est + " AND idReporte = " + rep) < 0) {
            return false;
        }
        if (ejecutar("DELETE FROM reporte_mensual WHERE idEstudiante = " + est + " AND idReporte = " + rep) < 0) {
            return false;
        }
        if (ejecutar("INSERT INTO reporte_mensual (idEstudiante, idReporte, mes, anio, totalGastos, metasCumplidas, actividadesRealizadas) VALUES ("
                + est + ", " + rep + ", " + r.getMes() + ", " + r.getAnio() + ", " + dinero(r.getTotalGastos()) + ", "
                + r.getMetasCumplidas() + ", " + r.getActividadesRealizadas() + ")") < 0) {
            return false;
        }
        HashMap<String, Double> categorias = r.getGastosPorCategoria();
        for (String categoria : categorias.keySet()) {
            if (ejecutar("INSERT INTO reporte_categoria (idEstudiante, idReporte, categoria, monto) VALUES ("
                    + est + ", " + rep + ", " + texto(categoria, 50) + ", " + dinero(categorias.get(categoria)) + ")") < 0) {
                return false;
            }
        }
        return true;
    }

    public boolean insertarHistorial(int numero, String idEstudiante, String accion) {
        String ahora = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        return ejecutar("INSERT INTO historial (idHistorial, idEstudiante, fechaHora, accion) VALUES ("
                + numero + ", " + texto(idEstudiante, 20) + ", " + texto(ahora, 19) + ", " + texto(accion, 255) + ")") >= 0;
    }

    // ---------------------------------------------------------------
    // SELECT
    // ---------------------------------------------------------------

    // Devuelve el estudiante con todos sus datos, o null si el correo no esta registrado.
    public Estudiante leerEstudiante(String correo) throws SQLException {
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT idEstudiante, nombre, correo FROM estudiante WHERE LOWER(correo) = "
                + texto(correo.trim().toLowerCase(), 100));
        if (!losDatos.next()) {
            losDatos.close();
            miStatement.close();
            return null;
        }
        Estudiante est = new Estudiante(losDatos.getString("idEstudiante"), losDatos.getString("nombre"),
                losDatos.getString("correo"));
        losDatos.close();
        miStatement.close();

        String id = texto(est.getIdEstudiante(), 20);
        leerPresupuestos(est, id);
        leerGastos(est, id);
        leerMetas(est, id);
        leerTareas(est, id);
        leerActividades(est, id);
        leerReportes(est, id);
        return est;
    }

    private void leerPresupuestos(Estudiante est, String id) throws SQLException {
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT idPresupuesto, montoLimite, mes, anio FROM presupuesto WHERE idEstudiante = " + id
                + " ORDER BY anio, mes");
        while (losDatos.next()) {
            est.crearPresupuesto(new Presupuesto(losDatos.getString("idPresupuesto"),
                    losDatos.getDouble("montoLimite"), losDatos.getInt("mes"), losDatos.getInt("anio")));
        }
        losDatos.close();
        miStatement.close();
    }

    private void leerGastos(Estudiante est, String id) throws SQLException {
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT g.idGasto, g.monto, g.categoria, g.fecha, g.descripcion, g.fechaRegistro, g.idPresupuesto "
                + "FROM gasto g INNER JOIN presupuesto p ON g.idPresupuesto = p.idPresupuesto "
                + "WHERE p.idEstudiante = " + id + " ORDER BY g.fechaRegistro");
        while (losDatos.next()) {
            Presupuesto p = null;
            for (Presupuesto x : est.getPresupuestos()) {
                if (x.getIdPresupuesto().equals(losDatos.getString("idPresupuesto"))) {
                    p = x;
                }
            }
            if (p != null) {
                Date registro = new Date();
                try {
                    registro = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")
                            .parse(losDatos.getString("fechaRegistro").substring(0, 19));
                } catch (ParseException pe) {
                    registro = new Date();
                }
                p.agregarGasto(new Gasto(losDatos.getString("idGasto"), losDatos.getDouble("monto"),
                        losDatos.getString("categoria"), new Fecha(losDatos.getString("fecha")),
                        losDatos.getString("descripcion"), registro));
            }
        }
        losDatos.close();
        miStatement.close();
    }

    // Se ordena por longitud y luego por codigo para que META-9 quede antes que META-10.
    private void leerMetas(Estudiante est, String id) throws SQLException {
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT idMeta, titulo, materia, fechaLimite FROM meta_academica WHERE idEstudiante = " + id
                + " ORDER BY LENGTH(idMeta), idMeta");
        while (losDatos.next()) {
            est.crearMeta(new MetaAcademica(losDatos.getString("idMeta"), losDatos.getString("titulo"),
                    losDatos.getString("materia"), new Fecha(losDatos.getString("fechaLimite"))));
        }
        losDatos.close();
        miStatement.close();
    }

    private void leerTareas(Estudiante est, String id) throws SQLException {
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT t.idTarea, t.titulo, t.descripcion, t.fechaLimite, t.completada, t.idMeta "
                + "FROM tarea t INNER JOIN meta_academica m ON t.idMeta = m.idMeta "
                + "WHERE m.idEstudiante = " + id + " ORDER BY LENGTH(t.idTarea), t.idTarea");
        while (losDatos.next()) {
            MetaAcademica meta = est.buscarMeta(losDatos.getString("idMeta"));
            if (meta != null) {
                Tarea t = new Tarea(losDatos.getString("idTarea"), losDatos.getString("titulo"),
                        losDatos.getString("descripcion"), new Fecha(losDatos.getString("fechaLimite")));
                if (losDatos.getInt("completada") == 1) {
                    t.marcarCompletada();
                }
                meta.agregarTarea(t);
            }
        }
        losDatos.close();
        miStatement.close();
    }

    private void leerActividades(Estudiante est, String id) throws SQLException {
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT idActividad, titulo, descripcion, fecha, completada FROM actividad "
                + "WHERE idEstudiante = " + id + " ORDER BY LENGTH(idActividad), idActividad");
        while (losDatos.next()) {
            Actividad a = new Actividad(losDatos.getString("idActividad"), losDatos.getString("titulo"),
                    losDatos.getString("descripcion"), new Fecha(losDatos.getString("fecha")));
            if (losDatos.getInt("completada") == 1) {
                a.marcarCompletada();
            }
            est.agregarActividad(a);
        }
        losDatos.close();
        miStatement.close();
    }

    private void leerReportes(Estudiante est, String id) throws SQLException {
        // primero los gastos por categoria de todos los reportes del estudiante
        HashMap<String, HashMap<String, Double>> categorias = new HashMap<>();
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT idReporte, categoria, monto FROM reporte_categoria WHERE idEstudiante = " + id);
        while (losDatos.next()) {
            String idReporte = losDatos.getString("idReporte");
            if (!categorias.containsKey(idReporte)) {
                categorias.put(idReporte, new HashMap<String, Double>());
            }
            categorias.get(idReporte).put(losDatos.getString("categoria"), losDatos.getDouble("monto"));
        }
        losDatos.close();

        losDatos = miStatement.executeQuery(
                "SELECT idReporte, mes, anio, totalGastos, metasCumplidas, actividadesRealizadas "
                + "FROM reporte_mensual WHERE idEstudiante = " + id + " ORDER BY anio, mes");
        while (losDatos.next()) {
            String idReporte = losDatos.getString("idReporte");
            HashMap<String, Double> porCategoria = categorias.get(idReporte);
            if (porCategoria == null) {
                porCategoria = new HashMap<>();
            }
            est.getReportes().add(new ReporteMensual(idReporte, losDatos.getInt("mes"), losDatos.getInt("anio"),
                    losDatos.getDouble("totalGastos"), losDatos.getInt("metasCumplidas"),
                    losDatos.getInt("actividadesRealizadas"), porCategoria));
        }
        losDatos.close();
        miStatement.close();
    }

    // Gastos del mes sumados por categoria: SELECT con JOIN, SUM y GROUP BY.
    public HashMap<String, Double> gastosPorCategoria(String idEstudiante, int mes, int anio) throws SQLException {
        HashMap<String, Double> porCategoria = new HashMap<>();
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT g.categoria, SUM(g.monto) AS total "
                + "FROM gasto g INNER JOIN presupuesto p ON g.idPresupuesto = p.idPresupuesto "
                + "WHERE p.idEstudiante = " + texto(idEstudiante, 20) + " AND p.mes = " + mes + " AND p.anio = " + anio + " "
                + "GROUP BY g.categoria");
        while (losDatos.next()) {
            porCategoria.put(losDatos.getString("categoria"), losDatos.getDouble("total"));
        }
        losDatos.close();
        miStatement.close();
        return porCategoria;
    }

    // Historial del estudiante, del mas antiguo al mas reciente.
    public ArrayList<String> leerHistorial(String idEstudiante) throws SQLException {
        ArrayList<String> lineas = new ArrayList<>();
        Statement miStatement = conexion.createStatement();
        ResultSet losDatos = miStatement.executeQuery(
                "SELECT fechaHora, accion FROM historial WHERE idEstudiante = " + texto(idEstudiante, 20)
                + " ORDER BY idHistorial");
        while (losDatos.next()) {
            String f = losDatos.getString("fechaHora");
            String fecha = f.substring(8, 10) + "/" + f.substring(5, 7) + "/" + f.substring(0, 4) + " " + f.substring(11, 19);
            lineas.add(fecha + " | " + losDatos.getString("accion"));
        }
        losDatos.close();
        miStatement.close();
        return lineas;
    }
}
