package com.example.android._data.dao;

import com.google.firebase.auth.FirebaseAuth;

public class UserAuthDAO {
    private UserAuthDAO userAuthDAO = null;
    private FirebaseAuth mAuth;

    private UserAuthDAO() {
        mAuth = FirebaseAuth.getInstance();
    }
}
