package com.ritesh.springSecurity;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();
        String password = "a@123";
        System.out.println(encoder.encode(password));
    }
}
