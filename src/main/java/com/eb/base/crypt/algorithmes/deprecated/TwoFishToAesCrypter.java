package com.eb.base.crypt.algorithmes.deprecated;

import com.eb.base.crypt.algorithmes.AbstractCrypter;
import com.eb.base.crypt.algorithmes.Aes256_Crypter;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

@Deprecated
public class TwoFishToAesCrypter extends AbstractCrypter {

    private static final byte[] AES256_PREFIX = "AES256".getBytes(StandardCharsets.UTF_8);
    private final Aes256_Crypter aesCrypter;
    private final Twofish_Crypter_Deprecated twofishCrypter;

    public TwoFishToAesCrypter() {
        this.aesCrypter = new Aes256_Crypter();
        this.twofishCrypter = new Twofish_Crypter_Deprecated();
    }

    @Override
    public byte[] encryptBytes(byte[] newBytes, String newKeys) {
        // Füge den Präfix vor die zu verschlüsselnden Bytes hinzu
        byte[] prefixedData = new byte[AES256_PREFIX.length + newBytes.length];
        System.arraycopy(AES256_PREFIX, 0, prefixedData, 0, AES256_PREFIX.length);
        System.arraycopy(newBytes, 0, prefixedData, AES256_PREFIX.length, newBytes.length);

        // Verschlüssele mit AES256
        return aesCrypter.encryptBytes(prefixedData, newKeys);
    }

    @Override
    public byte[] decrypt_bytes(byte[] newResult, String newKeys) {
        try {

            /*
            byte[] res = twofishCrypter.decrypt_bytes(newResult, newKeys);
            if (true)
                return res;

             */

            // Versuche zuerst mit AES256 zu entschlüsseln
            byte[] decryptedAes = aesCrypter.decrypt_bytes(newResult, newKeys);

            // Prüfe, ob der Präfix vorhanden ist
            if (decryptedAes.length >= AES256_PREFIX.length) {
                byte[] prefix = Arrays.copyOfRange(decryptedAes, 0, AES256_PREFIX.length);
                if (Arrays.equals(prefix, AES256_PREFIX)) {
                    // Präfix gefunden, gib die Daten nach dem Präfix zurück
                    return Arrays.copyOfRange(decryptedAes, AES256_PREFIX.length, decryptedAes.length);
                }
            }

            // Wenn kein AES256-Präfix gefunden wurde, versuche Twofish
            return decryptWithOldTwoFish(newResult, newKeys);

        } catch (Exception e) {
            // Bei Fehler auch Twofish versuchen
            try {
                return decryptWithOldTwoFish(newResult, newKeys);
            } catch (Exception ex) {
                throw new RuntimeException("Decryption failed with both AES256 and Twofish", ex);
            }
        }
    }

    private byte[] decryptWithOldTwoFish(byte[] newResult, String newKeys) {
        lastDecryptionUsedFallback = true;
        System.out.println("Fallback AES256 nach Twofish");
        return twofishCrypter.decrypt_bytes(newResult, newKeys);
    }
}