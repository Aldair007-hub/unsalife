import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class Estudiante implements Serializable {

    private String idEstudiante;
    private String nombre;
    private String correo;
    private ArrayList<ReporteMensual> reportes = new ArrayList<>();

    public Estudiante(String idEstudiante, String nombre, String correo) {
        this.idEstudiante = idEstudiante;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public ArrayList<ReporteMensual> getReportes() {
        return reportes;
    }

    public HashMap<String, Double> gastosPorCategoria(Fecha fecha) {
        HashMap<String, Double> porCategoria = new HashMap<>();
        Presupuesto p = buscarPresupuesto(fecha);
        if (p != null) {
            for (Gasto g : p.getGastos()) {
                double acumulado = 0;
                if (porCategoria.containsKey(g.getCategoria())) {
                    acumulado = porCategoria.get(g.getCategoria());
                }
                porCategoria.put(g.getCategoria(), acumulado + g.getMonto());
            }
        }
        return porCategoria;
    }

    public ReporteMensual generarReporte(Fecha fecha) {
        return generarReporte(fecha, gastosPorCategoria(fecha));
    }

    public ReporteMensual generarReporte(Fecha fecha, HashMap<String, Double> porCategoria) {
        int mes = fecha.getMes();
        int anio = fecha.getAnio();
        double total = 0;
        Presupuesto p = buscarPresupuesto(fecha);
        if (p != null) {
            total = p.calcularTotalGastado();
        }

        int metasCumplidas = 0;
        for (MetaAcademica m : metas) {
            Fecha limite = m.getFechaLimite();
            if (m.estaCumplida() && limite.getMes() == mes && limite.getAnio() == anio) {
                metasCumplidas++;
            }
        }

        int actividadesRealizadas = 0;
        for (Actividad a : actividades) {
            if (a.isCompletada() && a.getMes() == mes && a.getAnio() == anio) {
                actividadesRealizadas++;
            }
        }

        String id = "REP-" + anio + "-" + mes;
        ReporteMensual reporte = new ReporteMensual(id, mes, anio, total, metasCumplidas, actividadesRealizadas, porCategoria);

        for (int i = 0; i < reportes.size(); i++) {
            if (reportes.get(i).getIdReporte().equals(id)) {
                reportes.remove(i);
                break;
            }
        }
        reportes.add(reporte);
        return reporte;
    }

    public String toString() {
        return idEstudiante + " | " + nombre + " | " + correo;
    }

    private ArrayList<Actividad> actividades = new ArrayList<>();

    public ArrayList<Actividad> getActividades() {
        return actividades;
    }

    public void agregarActividad(Actividad a) {
        actividades.add(a);
    }

    public Actividad buscarActividad(String id) {
        for (Actividad a : actividades) {
            if (a.getId().equalsIgnoreCase(id)) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<ElementoPlanificable> getElementos() {
        ArrayList<ElementoPlanificable> elementos = new ArrayList<>();
        for (Actividad a : actividades) {
            elementos.add(a);
        }
        for (MetaAcademica m : metas) {
            for (Tarea t : m.getTareas()) {
                elementos.add(t);
            }
        }
        return elementos;
    }

    public ElementoPlanificable buscarElemento(String id) {
        for (ElementoPlanificable e : getElementos()) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    private ArrayList<Presupuesto> presupuestos = new ArrayList<>();

    public ArrayList<Presupuesto> getPresupuestos() {
        return presupuestos;
    }

    public Presupuesto buscarPresupuesto(Fecha fecha) {
        int mes = fecha.getMes();
        int anio = fecha.getAnio();
        for (Presupuesto p : presupuestos) {
            if (p.getMes() == mes && p.getAnio() == anio) {
                return p;
            }
        }
        return null;
    }

    public boolean crearPresupuesto(Presupuesto p) {
        Fecha fecha = new Fecha(p.getMes(), p.getAnio());
        if (buscarPresupuesto(fecha) != null) {
            return false;
        }
        presupuestos.add(p);
        return true;
    }

    public boolean registrarGasto(Gasto g) {
        Fecha fecha = new Fecha(g.getFecha().getMes(), g.getFecha().getAnio());
        Presupuesto p = buscarPresupuesto(fecha);
        if (p == null) {
            return false;
        }
        p.agregarGasto(g);
        return true;
    }

    private ArrayList<MetaAcademica> metas = new ArrayList<>();

    public ArrayList<MetaAcademica> getMetas() {
        return metas;
    }

    public void crearMeta(MetaAcademica m) {
        metas.add(m);
    }

    public MetaAcademica buscarMeta(String idMeta) {
        for (MetaAcademica m : metas) {
            if (m.getIdMeta().equalsIgnoreCase(idMeta)) {
                return m;
            }
        }
        return null;
    }
}
