package br.com.gpmendes7.abstractfactory.factories;

import br.com.gpmendes7.abstractfactory.buttons.Button;
import br.com.gpmendes7.abstractfactory.buttons.MacOsButton;
import br.com.gpmendes7.abstractfactory.checkboxes.Checkbox;
import br.com.gpmendes7.abstractfactory.checkboxes.MacOsCheckbox;

public class MacOsFactory implements GUIFactory {

    @Override
    public Button createButtton() {
        return new MacOsButton();
    }

    @Override
    public Checkbox createCheckBox() {
        return new MacOsCheckbox();
    }

}
