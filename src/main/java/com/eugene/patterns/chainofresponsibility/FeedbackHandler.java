package com.eugene.patterns.chainofresponsibility;

public class FeedbackHandler extends Handler {
    @Override
    public void handle(String request) {
        if (request.contains("feedback")) {
            System.out.println("This is Feedback");
        } else if (next != null) {
            next.handle(request);
        }
    }
}
