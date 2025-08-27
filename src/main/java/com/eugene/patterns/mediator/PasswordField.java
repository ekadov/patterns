package com.eugene.patterns.mediator;

public class PasswordField implements UIComponent{
    private FormMediator formMediator;
    private String value = "";

    public void setValue(String value) {
        this.value = value;
        changed();
    }

    @Override
    public void setMediator(FormMediator formMediator) {
        this.formMediator = formMediator;
    }

    public boolean isFilled() {
        return !value.isEmpty();
    }

    @Override
    public void changed() {
        formMediator.notifyChange(this);
    }
}
