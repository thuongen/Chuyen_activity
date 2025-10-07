package com.example.chuyen_activity;

import java.io.Serializable;


public class User implements Serializable {
    private String username;
    private String profileName;
    private String email;
    private String phone;


    public User(String username, String profileName, String email, String phone) {
        this.username = username;
        this.profileName = profileName;
        this.email = email;
        this.phone = phone;
    }


    public String getUsername() {
        return username;
    }

    public String getProfileName() {
        return profileName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    // -------------------------------------------------------------
}
