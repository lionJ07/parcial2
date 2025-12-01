package punto2;

import punto1.reportes.Reporte;
import punto1.reportes.ReportePDF;
import punto2.decoradores.EncabezadoDecorador;
import punto2.decoradores.MarcaAguaDecorador;
import punto2.decoradores.PieConFechaDecorador;

public class Main {
    public static void main(String[] args) {

        Reporte r1 = new EncabezadoDecorador(new ReportePDF());

        Reporte r2 = new MarcaAguaDecorador(new PieConFechaDecorador(new ReportePDF()));

        Reporte r3 = new MarcaAguaDecorador(new EncabezadoDecorador(new PieConFechaDecorador(new ReportePDF())));

        System.out.println("Reporte 1:\n" + r1.generarContenido());
        System.out.println("\nReporte 2:\n" + r2.generarContenido());
        System.out.println("\nReporte 3:\n" + r3.generarContenido());
    }
}
