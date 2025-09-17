package krungthai.gm.rcm.gateway.service.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.Util;
import feign.codec.DecodeException;
import feign.codec.Decoder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

@Slf4j
public class DynamicObjectDecoder implements Decoder {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Object decode(Response response, Type type) throws IOException, DecodeException {
        Collection<String> contentTypes = response.headers().getOrDefault("Content-Type", List.of());
        String contentType = contentTypes.isEmpty() ? "" : contentTypes.iterator().next();
        log.info("ContentType: {}", contentType);

        byte[] body = Util.toByteArray(response.body().asInputStream());

        if (contentType.contains(MediaType.APPLICATION_JSON_VALUE)) {
            Object jsonObject = objectMapper.readValue(body, Object.class);
            return ResponseEntity
                    .status(response.status())
                    .headers(convertHeaders(response.headers()))
                    .body(jsonObject);
        } else if (contentType.contains(MediaType.APPLICATION_PDF_VALUE) || contentType.contains(MediaType.APPLICATION_OCTET_STREAM_VALUE)) {
            return ResponseEntity
                    .status(response.status())
                    .headers(convertHeaders(response.headers()))
                    .body(body);
        } else {
            return ResponseEntity
                    .status(response.status())
                    .headers(convertHeaders(response.headers()))
                    .body(new String(body, StandardCharsets.UTF_8)); // fallback as plain text
        }
    }

    private HttpHeaders convertHeaders(Map<String, Collection<String>> feignHeaders) {
        HttpHeaders headers = new HttpHeaders();
        feignHeaders.forEach((key, values) -> headers.put(key, new ArrayList<>(values)));
        return headers;
    }
}
