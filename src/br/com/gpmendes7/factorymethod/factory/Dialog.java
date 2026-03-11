package br.com.gpmendes7.factorymethod.factory;

import br.com.gpmendes7.factorymethod.buttons.Button;

public abstract class Dialog {

    public void renderWindow() {
        Button okButton = createButton();
        okButton.render();
    }

    public abstract Button createButton();

}
