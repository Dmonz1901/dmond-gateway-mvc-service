package krungthai.gm.rcm.gateway.service.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.SneakyThrows;

import java.util.List;

public class ObjectMapperUtils {

    public static final ObjectMapper objectMapper = new ObjectMapper();

    private ObjectMapperUtils() {
        throw new IllegalStateException("ObjectMapperUtils class");
    }

    @SneakyThrows
    public static String writeValueAsString(Object object) {
        objectMapper.registerModule(new JavaTimeModule());
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
    }

    @SneakyThrows
    public static String writeValueAsString(String object) {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
    }

    @SneakyThrows
    public static <T> List<T> readStringAsList(String object, Class<T> type) {
        objectMapper.registerModule(new JavaTimeModule());
        return objectMapper.readValue(object, objectMapper.getTypeFactory().constructCollectionType(List.class, type));
    }

    @SneakyThrows
    public static <T> List<T> readStringAsList(String json, TypeReference<List<T>> typeReference) {
        objectMapper.registerModule(new JavaTimeModule());
        return objectMapper.readValue(json, typeReference);
    }

    @SneakyThrows
    public static <T> T stringToObject(String jsonString, Class<T> clazz) {
        return objectMapper.readValue(jsonString, clazz);
    }

    @SneakyThrows
    public static <T> T stringToObject(String jsonString, TypeReference<T> valueTypeRef) {
        return objectMapper.readValue(jsonString, valueTypeRef);
    }

    @SneakyThrows
    public static byte[] objectToBytes(Object obj) {
        return objectMapper.writeValueAsBytes(obj);
    }


}
