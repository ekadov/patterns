package com.eugene.patterns.abstractfactory;

public class Application {
    private Button button;
    private Checkbox checkbox;

    public Application(ElementFactory factory) {
        button = factory.createButton();
        checkbox = factory.createCheckbox();
    }

    public static void main(String[] args) {
        ElementFactory factory;

        factory = new WindowsFactory();
        Application application = new Application(factory);
        application.renderElement();

        factory = new MacFactory();
        application = new Application(factory);
        application.renderElement();
    }

    public void renderElement() {
        button.render();
        checkbox.render();
    }
}
