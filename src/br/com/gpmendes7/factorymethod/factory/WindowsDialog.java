package br.com.gpmendes7.factorymethod.factory;

import br.com.gpmendes7.factorymethod.buttons.Button;
import br.com.gpmendes7.factorymethod.buttons.WindowsButton;

public class WindowsDialog extends Dialog {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }
}
