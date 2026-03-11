package br.com.gpmendes7.factorymethod.factory;

import br.com.gpmendes7.factorymethod.buttons.Button;
import br.com.gpmendes7.factorymethod.buttons.HtmlButton;

public class HtmlDialog extends Dialog {

    @Override
    public Button createButton() {
        return new HtmlButton();
    }

}
