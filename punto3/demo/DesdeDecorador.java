package punto3.demo;

import punto3.config.ConfiguracionSistema;

public class DesdeDecorador {

    public void aplicar() {
        ConfiguracionSistema c = ConfiguracionSistema.getInstancia();
        System.out.println("Decorador usa la marca de agua: " + c.isMostrarMarcaAgua());
    }
}
