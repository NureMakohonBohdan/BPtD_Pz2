package ua.nure.pz2;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

public class OneTimePad {

    private static final SecureRandom secureRandom = new SecureRandom();

    //Генерація випадкового ключа потрібної довжини

    public static byte[] generateKey(int length) {
        byte[] key = new byte[length];
        secureRandom.nextBytes(key);
        return key;
    }

    //XOR двох масивів однакової довжини

    public static byte[] xor(byte[] data, byte[] key) {
        if (data.length != key.length) {
            throw new IllegalArgumentException("Data and key must have the same length");
        }
        byte[] result = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = (byte) (data[i] ^ key[i]);
        }
        return result;
    }

    //Допоміжний метод: шифрування рядка.
    //Повертає об'єкт-результат з Base64-рядками шифртексту та ключа.

    public static OtpResult encrypt(String plaintext) {
        byte[] plainBytes = plaintext.getBytes(StandardCharsets.UTF_8);
        byte[] key = generateKey(plainBytes.length);
        byte[] cipherBytes = xor(plainBytes, key);

        String cipherBase64 = Base64.getEncoder().encodeToString(cipherBytes);
        String keyBase64 = Base64.getEncoder().encodeToString(key);

        return new OtpResult(cipherBase64, keyBase64);
    }

    //Дешифрування з Base64(шифртексту) і Base64(ключа)

    public static String decrypt(String cipherBase64, String keyBase64) {
        byte[] cipherBytes = Base64.getDecoder().decode(cipherBase64);
        byte[] keyBytes = Base64.getDecoder().decode(keyBase64);

        byte[] plainBytes = xor(cipherBytes, keyBytes);
        return new String(plainBytes, StandardCharsets.UTF_8);
    }

    //Простий клас-результат для зручності

    public static class OtpResult {
        private final String cipherBase64;
        private final String keyBase64;

        public OtpResult(String cipherBase64, String keyBase64) {
            this.cipherBase64 = cipherBase64;
            this.keyBase64 = keyBase64;
        }

        public String getCipherBase64() {
            return cipherBase64;
        }

        public String getKeyBase64() {
            return keyBase64;
        }
    }

    // Невелика перевірка роботи алгоритму (можна запустити окремо)

    public static void main(String[] args) {
        String message = "Привіт, одноразовий блокнот!";
        OtpResult result = encrypt(message);

        System.out.println("Оригінальне повідомлення: " + message);
        System.out.println("Шифртекст (Base64):       " + result.getCipherBase64());
        System.out.println("Ключ (Base64):            " + result.getKeyBase64());

        String decrypted = decrypt(result.getCipherBase64(), result.getKeyBase64());
        System.out.println("Розшифрований текст:      " + decrypted);
    }
}

