package com.pimenta;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;

public class AsymmetricEncryptionSignExample {
    public static void main(String[] args) throws Exception {

        // ------------------------------------------------------------------
        // 1 Generate RSA key pair
        // ------------------------------------------------------------------
        KeyPair keyPair = generateRsaKeyPair();
        PrivateKey privateKey = keyPair.getPrivate();
        PublicKey publicKey  = keyPair.getPublic();

        String message = "Top secret instructions 💣";

        // ------------------------------------------------------------------
        // 2 SIGN the message (provides integrity + authenticity)
        // ------------------------------------------------------------------
        String signatureBase64 = sign(message, privateKey);

        System.out.println("Signature: " + signatureBase64);

        // ------------------------------------------------------------------
        // 3 ENCRYPT the message using PUBLIC key (confidentiality)
        // ------------------------------------------------------------------
        String encryptedBase64 = encrypt(message, publicKey);

        System.out.println("Encrypted: " + encryptedBase64);

        // ==================================================================
        // SIMULATE RECEIVER SIDE
        // ==================================================================

        // ------------------------------------------------------------------
        // 4 DECRYPT using PRIVATE key
        // ------------------------------------------------------------------
        String decryptedMessage = decrypt(encryptedBase64, privateKey);
        System.out.println("Decrypted: " + decryptedMessage);

        // ------------------------------------------------------------------
        // 5 VERIFY SIGNATURE using PUBLIC key
        // ------------------------------------------------------------------
        boolean valid = verify(decryptedMessage, signatureBase64, publicKey);
        System.out.println("Is signature valid? " + valid);
    }

    // =====================================================
    // RSA KEY GENERATION
    // =====================================================
    public static KeyPair generateRsaKeyPair() throws Exception {
        KeyPairGenerator keyGen = KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(2048);   // Secure size
        return keyGen.generateKeyPair();
    }

    // =====================================================
    // RSA SIGNATURE (private key)
    // =====================================================
    public static String sign(String message, PrivateKey privateKey) throws Exception {
        Signature signature = Signature.getInstance("SHA256withRSA");

        signature.initSign(privateKey);
        signature.update(message.getBytes(StandardCharsets.UTF_8));

        byte[] signedBytes = signature.sign();
        return Base64.getEncoder().encodeToString(signedBytes);
    }

    // =====================================================
    // VERIFY SIGNATURE (public key)
    // =====================================================
    public static boolean verify(String message, String signatureBase64, PublicKey publicKey) throws Exception {
        Signature signature = Signature.getInstance("SHA256withRSA");

        signature.initVerify(publicKey);
        signature.update(message.getBytes(StandardCharsets.UTF_8));

        byte[] decodedSig = Base64.getDecoder().decode(signatureBase64);
        return signature.verify(decodedSig);
    }

    // =====================================================
    // RSA ENCRYPTION (public key)
    // =====================================================
    public static String encrypt(String plaintext, PublicKey publicKey) throws Exception {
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
