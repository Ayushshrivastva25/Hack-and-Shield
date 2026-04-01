package com.hackandshield.beta;



public class User {
    private String username;
    private String email;
    private String gender;
    private String work;

    // Default constructor (required for Firebase Realtime Database)
    public User() {
    }

    // New constructor with four parameters
    public User(String username, String email, String gender, String work) {
        this.username = username;
        this.email = email;
        this.gender = gender;
        this.work = work;
    }

    // Getters and setters (if needed)
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }
}
