package punto1;

import punto1.factory.ReporteFactory;
import punto1.reportes.Reporte;

public class Main {
    public static void main(String[] args) {
        System.out.println("Se elige en formato PDF: ");
        Reporte r1 = new ReporteFactory().crearReporte("pdf");
        System.out.println(r1.generarContenido());

        System.out.println("Se elige en formato Excel:");
        Reporte r2 = new ReporteFactory().crearReporte("excel");
        System.out.println(r2.generarContenido());

        System.out.println("Se elige en formato HTML");
        Reporte r3 = new ReporteFactory().crearReporte("html");
        System.out.println(r3.generarContenido());

        System.out.println("Se elige en formato Excel nuevamente:");
        Reporte r4 = new ReporteFactory().crearReporte("excel");
        System.out.println(r4.generarContenido());
    }
}
