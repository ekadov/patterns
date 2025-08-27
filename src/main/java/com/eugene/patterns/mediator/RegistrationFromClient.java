package com.eugene.patterns.mediator;

public class RegistrationFromClient implements FormMediator{
    private Checkbox checkbox;
    private EmailField emailField;
    private PasswordField passwordField;
    private SubmitButton submitButton;

    public RegistrationFromClient(Checkbox checkbox, EmailField emailField, PasswordField passwordField, SubmitButton submitButton) {
        this.checkbox = checkbox;
        this.emailField = emailField;
        this.passwordField = passwordField;
        this.submitButton = submitButton;

        checkbox.setMediator(this);
        emailField.setMediator(this);
        passwordField.setMediator(this);
        submitButton.setMediator(this);
    }

    @Override
    public void notifyChange(UIComponent component) {
        boolean canSubmit = emailField.isFilled() && passwordField.isFilled() && checkbox.isChecked();
        submitButton.setEnabled(canSubmit);
    }
}
