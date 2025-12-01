package punto1.factory;

import punto1.reportes.Reporte;
import punto1.reportes.ReporteExcel;
import punto1.reportes.ReporteHTML;
import punto1.reportes.ReportePDF;

public class ReporteFactory {
    public Reporte crearReporte(String tipo) {
        switch (tipo.toLowerCase()) {
            case "pdf":
                return new ReportePDF();
            case "excel":
                return new ReporteExcel();
            case "html":
                return new ReporteHTML();
            default:
                throw new IllegalArgumentException("Tipo de reporte desconocido " + tipo + ". Intentalo nuevmente: ");
        }
    }
}
