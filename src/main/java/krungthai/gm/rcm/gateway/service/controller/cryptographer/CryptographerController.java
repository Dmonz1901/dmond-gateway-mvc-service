package krungthai.gm.rcm.gateway.service.controller.cryptographer;

import com.fasterxml.jackson.databind.ObjectMapper;
import krungthai.gm.rcm.gateway.service.utils.CryptographerUtils;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/cryptographer")
@RequiredArgsConstructor
public class CryptographerController {

    @PostMapping(value = "/encrypt", consumes = "application/json", produces = "application/octet-stream")
    public ResponseEntity<byte[]> encrypt(@RequestBody Object object) throws Exception {
        byte[] requestBodyJson = ObjectMapperUtils.objectToBytes(object);

        Map<String, String> encrypted = CryptographerUtils.encrypt(requestBodyJson);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.add("X-Enc-Salt", encrypted.get("salt"));
        headers.add("X-Enc-IV", encrypted.get("iv"));

        byte[] cipherBytes = Base64.getDecoder().decode(encrypted.get("ciphertext"));

        return new ResponseEntity<>(cipherBytes, headers, HttpStatus.OK);
    }

    @PostMapping(value = "/encryptToDatabase", consumes = {"application/json", "text/plain"})
    public ResponseEntity<String> encryptToDatabase(@RequestBody String input) throws Exception {
        String result = CryptographerUtils.encryptByteToDatabase(input);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

    @PostMapping(value = "/decrypt", consumes = "application/octet-stream", produces = "application/json")
    public Object decrypt(@RequestHeader("X-Enc-Salt") String salt,
                          @RequestHeader("X-Enc-IV") String iv,
                          @RequestBody byte[] request) throws Exception {
        Map<String, String> data = new HashMap<>();
        data.put("salt", salt);
        data.put("iv", iv);
        data.put("ciphertext", Base64.getEncoder().encodeToString(request));
        byte[] decrypted = CryptographerUtils.decrypt(data);
        String json = new String(decrypted, StandardCharsets.UTF_8);
        return new ObjectMapper().readValue(json, Object.class);
    }

    @PostMapping(value = "/decryptFromDatabase")
    public ResponseEntity<String> decryptFromDatabase(@RequestBody String encrypt) throws Exception {
        String result = CryptographerUtils.decryptFromDatabase(encrypt);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
