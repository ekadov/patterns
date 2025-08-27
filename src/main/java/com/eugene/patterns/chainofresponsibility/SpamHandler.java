package com.eugene.patterns.chainofresponsibility;

public class SpamHandler extends Handler {
    @Override
    public void handle(String request) {
        if (request.contains("spam")) {
            System.out.println("This message is SPAM");
        } else if (next != null) {
            next.handle(request);
        }
    }
}
