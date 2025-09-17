package krungthai.gm.rcm.gateway.service.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorCode;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Component
public class CryptographerUtils {

    @Value("${app.cryptographer.pass-phrase}")
    private String passPhrase;

    private static CryptographerUtils utils;

    @PostConstruct
    public void init() {
        utils = this;
        utils.passPhrase = this.passPhrase;
    }

    private static final int KEY_SIZE_256 = 256;
    private static final int ITERATION_COUNT = 65536;
    private static final String CIPHER_MODE = "AES/GCM/NoPadding"; //"AES/CBC/PKCS5PADDING";

    public static Map<String, String> encrypt(byte[] plainByte) throws Exception {
        // Create random salt
        byte[] salt = new byte[16];
        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        // Derive key from password
        SecretKey key = generateKey(utils.passPhrase, salt);

        // Create IV
        byte[] iv = new byte[16]; // GCM recommends 12 bytes
        random.nextBytes(iv);
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);

        // Encrypt
        Cipher cipher = Cipher.getInstance(CIPHER_MODE);
        cipher.init(Cipher.ENCRYPT_MODE, key, gcmSpec);
        byte[] ciphertext = cipher.doFinal(plainByte);

        // Base64 encode output
        Map<String, String> result = new HashMap<>();
        result.put("ciphertext", Base64.getEncoder().encodeToString(ciphertext));
        result.put("iv", Base64.getEncoder().encodeToString(iv));
        result.put("salt", Base64.getEncoder().encodeToString(salt));
        return result;
    }

    public static byte[] decrypt(Map<String, String> input) throws Exception {
        byte[] salt = Base64.getDecoder().decode(input.get("salt"));
        byte[] iv = Base64.getDecoder().decode(input.get("iv"));
        byte[] ciphertext = Base64.getDecoder().decode(input.get("ciphertext"));

        SecretKey key = generateKey(utils.passPhrase, salt);
        GCMParameterSpec gcmSpec = new GCMParameterSpec(128, iv);

        Cipher cipher = Cipher.getInstance(CIPHER_MODE);
        cipher.init(Cipher.DECRYPT_MODE, key, gcmSpec);
        return cipher.doFinal(ciphertext);
    }

    public static String encryptToDatabase(String plaintext) throws Exception {
        Map<String, String> encrypted = encrypt(plaintext.getBytes(StandardCharsets.UTF_8));
        return encrypted.get("salt") + "::" + encrypted.get("iv") + "::" + encrypted.get("ciphertext");
    }

    public static String encryptByteToDatabase(String input) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        byte[] inputBytes;
        try {
            Object jsonObject = mapper.readValue(input, Object.class);
            inputBytes = mapper.writeValueAsBytes(jsonObject);
        } catch (JsonProcessingException e) {
            inputBytes = input.getBytes(StandardCharsets.UTF_8);
        }
        Map<String, String> encrypted = encrypt(inputBytes);
        return encrypted.get("salt") + "::" + encrypted.get("iv") + "::" + encrypted.get("ciphertext");
    }

    public static String decryptFromDatabase(String stored) throws Exception {
        try {
            String[] parts = stored.split("::");
            Map<String, String> data = new HashMap<>();
            data.put("salt", parts[0]);
            data.put("iv", parts[1]);
            data.put("ciphertext", parts[2]);
            byte[] plainByte = decrypt(data);
            return new String(plainByte, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            log.error("Error Decrypt : {}", stored);
            throw new ErrorException(ErrorFactory.build(ErrorCode.EC8017), ErrorCode.EC9500);
        }
    }

    private static SecretKey generateKey(String password, byte[] salt) throws Exception {
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATION_COUNT, KEY_SIZE_256);
        SecretKey tmp = factory.generateSecret(spec);
        return new SecretKeySpec(tmp.getEncoded(), "AES");
    }


//    @Value("${app.cryptographer.pass-phrase}")
//    private String passPhrase;
//
//    private static CryptographerUtils utils;
//
//    @PostConstruct
//    public void init()
//    {
//        utils = this;
//        utils.passPhrase = this.passPhrase;
//    }
//
//    private static final int KEY_SIZE_256 = 256;
//    private static final int ITERATION_COUNT = 1000;
//    private static final String CIPHER_MODE = "AES/CBC/PKCS5PADDING";
//
//
//    public static String encrypt(String ciphertext) {
//        try {
//            byte[] iv = new byte[16];
//            byte[] salt = new byte[16];
//            SecureRandom random = new SecureRandom();
//            random.nextBytes(iv);
//            random.nextBytes(salt);
//            String ivHex = String.valueOf(encHex(iv));
//            String saltHex = String.valueOf(encHex(salt));
//            SecretKey key = generateKey(saltHex, utils.passPhrase, KEY_SIZE_256);
//            byte[] encrypted = doFinal(Cipher.ENCRYPT_MODE, key,ivHex , ciphertext.getBytes());
//            assert encrypted != null;
//            String encText = new String(Base64.encodeBase64(encrypted));
//            return java.util.Base64.getEncoder().encodeToString((ivHex+"::"+saltHex+"::"+encText).getBytes());//new String(Base64.encodeBase64(encrypted));
//        } catch (Exception e) {
//            return null;
//        }
//    }
//
//    public static String decrypt(String message) {
//        String decryptedPassword = new String(java.util.Base64.getDecoder().decode(message));
//        List<String> descriptorStrList = Arrays.asList(decryptedPassword.split("::"));
//        if (descriptorStrList.size() == 3) {
//            return decrypt(descriptorStrList.get(1), descriptorStrList.get(0), utils.passPhrase, descriptorStrList.get(2));
//        }
//        return "";
//    }
//
//    public static String decrypt(String salt, String iv, String passphrase, String ciphertext) {
//        try {
//            SecretKey key = generateKey(salt, passphrase, KEY_SIZE_256);
//            byte[] decrypted = doFinal(Cipher.DECRYPT_MODE, key, iv, decodeBase64(ciphertext));
//            assert decrypted != null;
//            return new String(decrypted, StandardCharsets.UTF_8);
//        } catch (Exception e) {
//            return null;
//        }
//    }
//
//    private static byte[] doFinal(int encryptMode, SecretKey key, String iv, byte[] bytes) {
//        try {
//            Cipher cipher = Cipher.getInstance(CIPHER_MODE);
//            cipher.init(encryptMode, key, new IvParameterSpec(decHex(iv)));
//            return cipher.doFinal(bytes);
//        } catch (InvalidKeyException | InvalidAlgorithmParameterException | IllegalBlockSizeException | BadPaddingException | NoSuchAlgorithmException | NoSuchPaddingException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//
//    private static SecretKey generateKey(String salt, String passphrase,int keySize) {
//        try {
//            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
//            KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), decHex(salt), ITERATION_COUNT, keySize);
//            return new SecretKeySpec(factory.generateSecret(spec).getEncoded(), "AES");
//        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
//            return null;
//        }
//    }
//
//    public static String generateSecretKey(int keySize128) {
//        try {
//            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
//            keyGenerator.init(keySize128);
//            SecretKey key = keyGenerator.generateKey();
//            return java.util.Base64.getEncoder().encodeToString(key.getEncoded());
//        } catch (NoSuchAlgorithmException e) {
//            return null;
//        }
//    }
//
//    public static byte[] decodeBase64(String str) {
//        return Base64.decodeBase64(str);
//    }
//
//    public static byte[] encodeBase64(String str) {
//        return Base64.encodeBase64(str.getBytes());
//    }
//
//    public static byte[] decHex(String str) {
//        try {
//            return Hex.decodeHex(str.toCharArray());
//        } catch (DecoderException e) {
//            throw new IllegalStateException(e);
//        }
//    }
//
//    public static char[] encHex(byte[] str) {
//        return Hex.encodeHex(str);
//    }

}
