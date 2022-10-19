package com.example.android.Models;

public class MessageModel {
    private String email;
    private String message;
    private String time;

    public MessageModel() {

    }

    public MessageModel(String email, String message, String time) {
        this.email = email;
        this.message = message;
        this.time = time;
    }


    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }



}
