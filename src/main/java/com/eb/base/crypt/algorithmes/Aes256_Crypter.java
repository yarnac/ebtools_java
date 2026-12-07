package com.eb.base.crypt.algorithmes;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

public class Aes256_Crypter extends AbstractCrypter {

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";

    @Override
    public byte[] encryptBytes(byte[] newBytes, String newKeys) {
        try {
            SecretKey key = generateKey(newKeys);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.ENCRYPT_MODE, key);

            byte[] iv = cipher.getIV();
            byte[] encrypted = cipher.doFinal(newBytes);

            // IV + encrypted data
            byte[] result = new byte[iv.length + encrypted.length];
            System.arraycopy(iv, 0, result, 0, iv.length);
            System.arraycopy(encrypted, 0, result, iv.length, encrypted.length);
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Encryption failed", e);
        }
    }

    @Override
    public byte[] decrypt_bytes(byte[] newResult, String newKeys) {
        try {
            SecretKey key = generateKey(newKeys);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);

            // Extract IV (first 16 bytes)
            byte[] iv = Arrays.copyOfRange(newResult, 0, 16);
            byte[] encrypted = Arrays.copyOfRange(newResult, 16, newResult.length);

            IvParameterSpec ivSpec = new IvParameterSpec(iv);
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
            return cipher.doFinal(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("Decryption failed", e);
        }
    }

    private SecretKey generateKey(String password) throws NoSuchAlgorithmException {
        byte[] keyBytes = getSha256BitKeyBytes(password);
        return new SecretKeySpec(keyBytes, ALGORITHM);
    }
}
