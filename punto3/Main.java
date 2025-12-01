package punto3;

import punto1.reportes.Reporte;
import punto1.reportes.ReportePDF;
import punto2.decoradores.MarcaAguaDecorador;
import punto3.config.ConfiguracionSistema;

public class Main {
    public static void main(String[] args) {

        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        config.setDirectorioSalida("reportes/");
        config.setFormatoPorDefecto("PDF");
        config.setMostrarMarcaAgua(true);

        Reporte reporte = new ReportePDF();

        Reporte decorado = new MarcaAguaDecorador(reporte);

        System.out.println(decorado.generarContenido());
    }
}
