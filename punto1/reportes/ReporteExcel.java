package punto1.reportes;

public class ReporteExcel implements Reporte {
    @Override
    public String generarContenido() {
        return "Se generó en formato Excel";
    }
}
