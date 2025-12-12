package com.pimenta;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

public class AsymmetricEncryptionExample {
    public static void main(String[] args) throws Exception {

        // ------------------------------------------------------------------
        // 1 Generate RSA key pair (public key + private key)
        // ------------------------------------------------------------------
        KeyPair keyPair = generateRsaKeyPair();
        PublicKey publicKey   = keyPair.getPublic();
        PrivateKey privateKey = keyPair.getPrivate();

        String message = "Just confidential data, no signature needed.";

        // ------------------------------------------------------------------
        // 2 ENCRYPT the message using PUBLIC key (confidentiality)
        // ------------------------------------------------------------------
        String encryptedBase64 = encrypt(message, publicKey);
        System.out.println("Encrypted: " + encryptedBase64);

        // ------------------------------------------------------------------
        // 3 DECRYPT using PRIVATE key
        // ------------------------------------------------------------------
        String decrypted = decrypt(encryptedBase64, privateKey);
        System.out.println("Decrypted: " + decrypted);
    }

    // =====================================================
    // RSA KEY GENERATION
    // =====================================================
    public static KeyPair generateRsaKeyPair() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048); // secure default
        return keyGen.generateKeyPair();
    }

    // =====================================================
    // RSA ENCRYPTION (public key)
    // =====================================================
    public static String encrypt(String plaintext, PublicKey publicKey) throws Exception {
        // OAEP padding = secure padding scheme for RSA encryption
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");

        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encrypted = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

        return Base64.getEncoder().encodeToString(encrypted);
    }

    // =====================================================
    // RSA DECRYPTION (private key)
    // =====================================================
    public static String decrypt(String ciphertextBase64, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");

        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(ciphertextBase64));

        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }
}
