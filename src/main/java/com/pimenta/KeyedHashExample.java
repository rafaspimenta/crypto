package com.pimenta;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

public class KeyedHashExample {
    final static String algorithm = "HmacSHA256";
    final static String secret = "my-supper-secret";

    public static void main(String args[]) throws NoSuchAlgorithmException, InvalidKeyException {

        var mac = hmacSha256(secret, "hello");
        var macBase64 = Base64.getEncoder().encodeToString(mac);
        var authentic = verifyHmac(secret, "hello", macBase64);
        System.out.printf("Is MAC sender authentic: %b%n", authentic);
    }

    private static byte[] hmacSha256(String key, String message) throws NoSuchAlgorithmException, InvalidKeyException {
        var secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), algorithm);
        Mac mac = Mac.getInstance(algorithm);
        mac.init(secretKey);

        return mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
    }

    private static boolean verifyHmac(String key, String message, String receivedMacBase64) throws NoSuchAlgorithmException, InvalidKeyException {
        var receivedMac = Base64.getDecoder().decode(receivedMacBase64);
        byte[] computedMac = hmacSha256(key, message);
        return MessageDigest.isEqual(receivedMac, computedMac);
    }
}
