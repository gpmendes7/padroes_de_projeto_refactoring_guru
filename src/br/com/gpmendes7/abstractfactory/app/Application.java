package br.com.gpmendes7.abstractfactory.app;

import br.com.gpmendes7.abstractfactory.buttons.Button;
import br.com.gpmendes7.abstractfactory.checkboxes.Checkbox;
import br.com.gpmendes7.abstractfactory.factories.GUIFactory;

public class Application {

    private Button button;
    private Checkbox checkbox;

    public Application(GUIFactory factory) {
        button = factory.createButtton();
        checkbox = factory.createCheckBox();
    }

    public void paint() {
        button.paint();
        checkbox.paint();
    }

}
