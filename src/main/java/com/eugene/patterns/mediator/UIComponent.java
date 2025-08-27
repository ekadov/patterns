package com.eugene.patterns.mediator;

public interface UIComponent {
    void setMediator(FormMediator formMediator);
    void changed();
}
