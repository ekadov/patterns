package com.eugene.patterns.chainofresponsibility;

public class Main {
    public static void main(String[] args) {
        Handler spamHandler = new SpamHandler();
        Handler feedbackHandler = new FeedbackHandler();

        spamHandler.setNext(feedbackHandler);
        spamHandler.handle("spam request");
        spamHandler.handle("feedback request");
        spamHandler.handle("request");
    }
}
