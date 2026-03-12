package br.com.gpmendes7.abstractfactory;

import br.com.gpmendes7.abstractfactory.app.Application;
import br.com.gpmendes7.abstractfactory.factories.GUIFactory;
import br.com.gpmendes7.abstractfactory.factories.MacOsFactory;
import br.com.gpmendes7.abstractfactory.factories.WindowsFactory;

public class Demo {

    private static Application configureApplication() {
        Application app;
        GUIFactory factory;
        String osName = System.getProperty("os.name").toLowerCase();
        if(osName.contains("mac")) {
            factory = new MacOsFactory();
        } else {
            factory = new WindowsFactory();
        }
        app = new Application(factory);
        return app;
    }

    public static void main(String[] args) {
        Application app = configureApplication();
        app.paint();
    }

}
