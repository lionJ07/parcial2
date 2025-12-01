package punto2.decoradores;

import punto1.reportes.Reporte;

public class PieConFechaDecorador extends ReporteDecorador {

    public PieConFechaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido() + "\nFecha: 01-12-2025";
    }
}
