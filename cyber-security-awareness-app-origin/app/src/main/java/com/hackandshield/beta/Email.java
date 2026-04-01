package com.hackandshield.beta;


public class Email {
    private String sender;
    private String subject;
    private String body;
    private boolean phishing;
    private String clue;
    private String Action;
    public Email() {
        // Default constructor required for Firebase
    }

    public Email(String sender, String subject, String body,  String clue, String Action) {
        this.sender = sender;
        this.subject = subject;
        this.body = body;
      //  this.phishing = phishing;
        this.clue = clue;
        this.Action = Action;
    }

    public String getSender() {
        return sender;
    }

    public String getSubject() {
        return subject;
    }

    public String getBody() {
        return body;
    }

//    public boolean isPhishing() {
//        return phishing;
//    }

    public String getClue() {
        return clue;
    }
    public String getAction() {
        return Action;
    }
}

