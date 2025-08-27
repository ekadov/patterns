package com.eugene.patterns.mediator;

public class SubmitButton implements UIComponent{
    FormMediator formMediator;
    private boolean enabled = false;

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        System.out.println("Register button is " + (enabled ? "active" : "inactive"));
    }

    @Override
    public void setMediator(FormMediator formMediator) {

    }

    @Override
    public void changed() {

    }
}
