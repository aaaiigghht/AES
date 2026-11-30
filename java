import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.security.SecureRandom;
import java.util.Base64;
import java.nio.charset.StandardCharsets;

class Main {
    public static void main(String[] args) throws Exception {

        String text = "Hello, World!";

        // генерація 256-бітного ключа
        KeyGenerator generator = KeyGenerator.getInstance("AES");
        generator.init(256);
        SecretKey key = generator.generateKey();

        // генерація початкового вектора
        byte[] iv = new byte[16];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");

        // зашифрування
        cipher.init(Cipher.ENCRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] encrypted = cipher.doFinal(
                text.getBytes(StandardCharsets.UTF_8));

        // розшифрування
        cipher.init(Cipher.DECRYPT_MODE, key, new IvParameterSpec(iv));
        byte[] decrypted = cipher.doFinal(encrypted);

        System.out.println("Original: " + text);
        System.out.println("Encrypted: " +
                Base64.getEncoder().encodeToString(encrypted));
        System.out.println("Decrypted: " +
                new String(decrypted, StandardCharsets.UTF_8));
    }
}
