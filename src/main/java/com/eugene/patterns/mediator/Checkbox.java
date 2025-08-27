package com.eugene.patterns.mediator;

public class Checkbox implements UIComponent{
    private FormMediator formMediator;
    private boolean checked = false;

    public void setChecked(boolean checked) {
        this.checked = checked;
        changed();
    }

    @Override
    public void setMediator(FormMediator formMediator) {
        this.formMediator = formMediator;
    }

    public boolean isChecked() {
        return checked;
    }

    @Override
    public void changed() {
        formMediator.notifyChange(this);
    }
}
