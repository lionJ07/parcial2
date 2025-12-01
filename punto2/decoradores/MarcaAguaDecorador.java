package punto2.decoradores;

import punto1.reportes.Reporte;
import punto3.config.ConfiguracionSistema;

public class MarcaAguaDecorador extends ReporteDecorador {

    public MarcaAguaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {

        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();

        if (!config.isMostrarMarcaAgua()) {
            return reporte.generarContenido();
        }

        return reporte.generarContenido() + "\n[Marca de Agua]";
    }
}



