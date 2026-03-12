package br.com.gpmendes7.abstractfactory.checkboxes;

public class MacOsCheckbox implements Checkbox {

    @Override
    public void paint() {
        System.out.println("You have created MacOsCheckbox.");
    }

}
