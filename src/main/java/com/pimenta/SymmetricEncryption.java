package com.pimenta;

import javax.crypto.*;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class SymmetricEncryption {
    private static final int KEY_SIZE = 256;     // AES-256
    private static final int IV_SIZE = 12;       // Recommended for GCM (96 bits)
    private static final int TAG_LENGTH = 128;   // Authentication tag (128 bits)

    public static void main(String args[]) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException, NoSuchPaddingException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException {
        SecretKey key = generateKey();

        String plaintext = "hello, this is a top secret message";

        EncryptedData encrypted = encrypt(plaintext, key);

        System.out.println("Ciphertext (Base64): " + encrypted.ciphertextBase64);
        System.out.println("IV (Base64):          " + encrypted.ivBase64);

        String decrypted = decrypt(encrypted, key);

        System.out.println("Decrypted: " + decrypted);
    }

    public static EncryptedData encrypt(String plaintext, SecretKey key)
            throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException,
            InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        // 1. Generate a fresh random IV — CRUCIAL for GCM security. Never reuse an IV with the same key.
        byte[] iv = randomBytes(IV_SIZE);

        // 2. Create a Cipher instance configured for AES in GCM mode
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        // 3. GCMParameterSpec holds:
        //    - authentication tag length
        //    - IV (nonce)
        GCMParameterSpec params = new GCMParameterSpec(TAG_LENGTH, iv);

        // 4. Initialize cipher for ENCRYPTION with key + IV
        cipher.init(Cipher.ENCRYPT_MODE, key, params);

        // 5. Encrypt the plaintext
        //    Ciphertext includes encrypted data + authentication tag
        byte[] ciphertext = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

        // 6. Return both ciphertext and IV (both required to decrypt)
        return new EncryptedData(
                Base64.getEncoder().encodeToString(ciphertext),
                Base64.getEncoder().encodeToString(iv)
        );
    }

    public static String decrypt(EncryptedData data, SecretKey key) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidAlgorithmParameterException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        // 1. Decode IV and ciphertext back to raw bytes
        byte[] iv = Base64.getDecoder().decode(data.ivBase64);
        byte[] ciphertext = Base64.getDecoder().decode(data.ciphertextBase64);

        // 2. Prepare Cipher for AES-GCM decryption
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        // 3. Use the SAME IV that was used during encryption
        GCMParameterSpec params = new GCMParameterSpec(TAG_LENGTH, iv);

        // 4. Initialize for decryption — same key, same IV
        cipher.init(Cipher.DECRYPT_MODE, key, params);

        // 5. Decrypt. If ciphertext was tampered, GCM will throw AEADBadTagException
        byte[] plaintext = cipher.doFinal(ciphertext);

        return new String(plaintext, StandardCharsets.UTF_8);
    }

    public static SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(KEY_SIZE);
        return keyGen.generateKey();
    }

    public static byte[] randomBytes(int size) {
        byte[] bytes = new byte[size];
        new SecureRandom().nextBytes(bytes);
        return bytes;
    }

    public static record EncryptedData(String ciphertextBase64, String ivBase64) {}
}
