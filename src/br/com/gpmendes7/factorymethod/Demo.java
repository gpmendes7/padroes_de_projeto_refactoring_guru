package br.com.gpmendes7.factorymethod;

import br.com.gpmendes7.factorymethod.factory.Dialog;
import br.com.gpmendes7.factorymethod.factory.HtmlDialog;
import br.com.gpmendes7.factorymethod.factory.WindowsDialog;

public class Demo {

    private static Dialog dialog;

    public static void main(String[] args) {
        configure();
        runBusinessLogic();
    }

    static void configure() {
        if(System.getProperty("os.name").equals("Windows 11")) {
            dialog = new WindowsDialog();
        } else {
            dialog = new HtmlDialog();
        }
    }

    static void runBusinessLogic() {
        dialog.renderWindow();
    }

}
