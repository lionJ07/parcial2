package punto1.reportes;

import punto3.config.ConfiguracionSistema;

public class ReportePDF implements Reporte {

    @Override
    public String generarContenido() {

        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();

        return "Se generó en formato PDF" + " / Directorio: " + config.getDirectorioSalida() + " / Marca de agua: " + config.isMostrarMarcaAgua();
    }
}

