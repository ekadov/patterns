package com.eugene.patterns.mediator;

public class Main {
    public static void main(String[] args) {
        EmailField emailField = new EmailField();
        PasswordField passwordField = new PasswordField();
        Checkbox checkbox = new Checkbox();
        SubmitButton submitButton = new SubmitButton();

        RegistrationFromClient registrationFromClient =
                new RegistrationFromClient(checkbox, emailField, passwordField, submitButton);

        emailField.setValue("eugene@mail.ru");
        passwordField.setValue("password123");
        checkbox.setChecked(true);

        registrationFromClient.notifyChange(submitButton);
    }
}
