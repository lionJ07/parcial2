package punto2.decoradores;

import punto1.reportes.Reporte;

public abstract class ReporteDecorador implements Reporte {
    protected Reporte reporte;

    public ReporteDecorador(Reporte reporte) {
        this.reporte = reporte;
    }
}
