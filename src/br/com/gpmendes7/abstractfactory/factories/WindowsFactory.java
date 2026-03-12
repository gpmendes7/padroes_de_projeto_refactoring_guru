package br.com.gpmendes7.abstractfactory.factories;

import br.com.gpmendes7.abstractfactory.buttons.Button;
import br.com.gpmendes7.abstractfactory.buttons.WindowsButton;
import br.com.gpmendes7.abstractfactory.checkboxes.Checkbox;
import br.com.gpmendes7.abstractfactory.checkboxes.WindowsCheckbox;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButtton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckBox() {
        return new WindowsCheckbox();
    }

}
