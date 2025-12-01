package punto1.reportes;

public class ReporteHTML implements Reporte {
    @Override
    public String generarContenido() {
        return "Se generó en formato HTML";
    }
}
