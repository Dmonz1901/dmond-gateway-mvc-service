package krungthai.gm.rcm.gateway.service.utils;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.DirectDecrypter;
import com.nimbusds.jose.crypto.DirectEncrypter;
import com.nimbusds.jwt.EncryptedJWT;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.json.JsonParser;
import org.springframework.boot.json.JsonParserFactory;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.Map;
import java.util.function.Function;

public class JwtUtils {

    public static final String USERNAME = "username";
    private static JwtUtils instance;

    private final SecretKey secretKey;

    @Autowired
    public JwtUtils(SecretKey secretKey) {
        this.secretKey = secretKey;
        instance = this; // Set the singleton instance
    }

    private JwtUtils() {
        throw new IllegalStateException("JwtUtils class");
    }

    public static JWTClaimsSet getClaimsFromToken(String token) throws ParseException {
        SignedJWT signedJWT = SignedJWT.parse(token);
        return signedJWT.getJWTClaimsSet();
    }

    public static String encrypt(String jwtClaims) throws ParseException, NoSuchAlgorithmException, JOSEException {
        // header
        JWEHeader header = new JWEHeader(JWEAlgorithm.DIR, EncryptionMethod.A128CBC_HS256);
        JWEObject jwt = new JWEObject(header, getClaimsFromToken(jwtClaims).toPayload());
        jwt.encrypt(new DirectEncrypter(generateKey()));
        return jwt.serialize();
    }

    public static String decrypt(String jweString) throws ParseException, NoSuchAlgorithmException, JOSEException {
        EncryptedJWT jwt = EncryptedJWT.parse(jweString);
        jwt.decrypt(new DirectDecrypter(generateKey()));
        return jwt.getPayload().toSignedJWT().getJWTClaimsSet().getSubject();
    }

    private static SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(256);
        return keyGen.generateKey();
    }

    static String extractJti(String token) {
        return extractClaim(token, claims -> claims.get("jti", String.class));
    }

    public static String extractUsername(String token) {
        return extractClaim(token, claims -> claims.get(USERNAME, String.class));
    }

    public static Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public static <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    public static Claims extractAllClaims(String token) {
        return Jwts.parser().verifyWith(instance.secretKey).build().parseSignedClaims(token).getPayload();
    }

    public static Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public static Map<String, Object> extractAccessToken(String accessToken) {
        String[] chunks = accessToken.split("\\.");

        Base64.Decoder decoder = Base64.getUrlDecoder();
        String payload = new String(decoder.decode(chunks[1]));
        JsonParser jsonParser = JsonParserFactory.getJsonParser();
        return jsonParser.parseMap(payload);
    }

    public static boolean isTokenExpired(long tokenExpiresIn) {
        // Convert the timestamp to an Instant
        Instant tokenExpirationTime = Instant.ofEpochSecond(tokenExpiresIn);

        // Get the current time
        Instant currentTime = Instant.now();

        // Check if the current time is after the token expiration time
        return currentTime.isAfter(tokenExpirationTime);
    }

    public static Boolean isExpire(String tokenAccess) {
        Integer expire = 0;
        boolean isExpire = true;
        if (tokenAccess != null) {
            String token = tokenAccess.substring(7);
            expire = (Integer) extractAccessToken(token).get("exp");
        }
        if (null != expire) {
            Date expireDate = new Date(expire * 1000L);
            isExpire = expireDate.before(new Date());
        }
        return isExpire;
    }

    public static String getUsername(String tokenAccess) {
        String username = null;
        if (tokenAccess != null) {
            String token = tokenAccess.substring(7);
            username = (String) extractAccessToken(token).get("sub");
        }
        return username;
    }

    public static String getJti(String tokenAccess) {
        String username = null;
        if (tokenAccess != null) {
            String token = tokenAccess.substring(7);
            username = (String) extractAccessToken(token).get("jti");
        }
        return username;
    }

}
