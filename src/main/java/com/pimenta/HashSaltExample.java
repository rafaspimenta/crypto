package com.pimenta;

import org.bouncycastle.crypto.generators.SCrypt;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class HashSaltExample {

    static Map<String, String> _users = new HashMap<>();

    static void main(String[] args) {
        String email = "rafael@gmail.com";
        String password = "StringPassword";

        signup(email, password);

    }

    private static void signup(String email, String password) {
        byte[] salt = new byte[16];
        new SecureRandom().nextBytes(salt);

        byte[] hash = SCrypt.generate(password.getBytes(StandardCharsets.UTF_8),
                salt,
                1024,
                8,
                1,
                32);

        String base64Salt = Base64.getEncoder().encodeToString(salt);
        String base64Pass = Base64.getEncoder().encodeToString(hash);

        _users.put(email, base64Salt + ":" + base64Pass);

        System.out.printf("Encrypted pass %s:%s%n", base64Salt, base64Pass);

        login(email, password);
    }

    private static void login(String email, String password) {
        var pass = _users.get(email);
        if (pass == null) {
            System.out.println("User not found");
            return;
        }

        var base64Salt = pass.split(":")[0];
        var base64Password = pass.split(":")[1];

        var salt = Base64.getDecoder().decode(base64Salt);
        var passwordHash = Base64.getDecoder().decode(base64Password);

        byte[] hash = SCrypt.generate(password.getBytes(StandardCharsets.UTF_8),
                salt,
                1024,
                8,
                1,
                32);

        System.out.printf("Logged in: %b%n", MessageDigest.isEqual(passwordHash, hash));
    }
}
