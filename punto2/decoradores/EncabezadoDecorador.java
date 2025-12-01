package punto2.decoradores;

import punto1.reportes.Reporte;

public class EncabezadoDecorador extends ReporteDecorador {

    public EncabezadoDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return "Encabezado Personalizado\n" + reporte.generarContenido();
    }
}
