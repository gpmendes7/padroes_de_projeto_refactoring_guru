package br.com.gpmendes7.abstractfactory.factories;

import br.com.gpmendes7.abstractfactory.buttons.Button;
import br.com.gpmendes7.abstractfactory.checkboxes.Checkbox;

public interface GUIFactory {

    Button createButtton();
    Checkbox createCheckBox();

}
