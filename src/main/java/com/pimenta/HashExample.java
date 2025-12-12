package com.pimenta;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class HashExample {
    static void main() throws NoSuchAlgorithmException {
        String input = "hello world";

        var messageDigest = MessageDigest.getInstance("SHA-256");

        byte[] hashBytes = messageDigest.digest(input.getBytes(StandardCharsets.UTF_8));
        System.out.printf("hex hash value: %s%n", convertToHex(hashBytes));

        var base64 = Base64.getEncoder().encodeToString(hashBytes);
        System.out.printf("base64 value: %s%n", base64);
    }

    private static String convertToHex(byte[] hashBytes) {
        StringBuilder hex = new StringBuilder();
        for (byte b : hashBytes) {
            hex.append(String.format("%02x", b));
        }

        return hex.toString();
    }
}
