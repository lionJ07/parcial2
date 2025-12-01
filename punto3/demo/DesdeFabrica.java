package punto3.demo;

import punto3.config.ConfiguracionSistema;

public class DesdeFabrica {

    public void producir() {
        ConfiguracionSistema c = ConfiguracionSistema.getInstancia();
        System.out.println("Fábrica usa el formato: " + c.getFormatoPorDefecto());
    }
}
