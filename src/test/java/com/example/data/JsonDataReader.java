package com.example.data;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;

/** Loads test data (inputs + expected outcomes) from JSON files on the classpath: src/test/resources/testdata. */
public final class JsonDataReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {}

    public static <T> T read(String file, TypeReference<T> type) {
        try (InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("testdata/" + file)) {
            if (in == null) throw new IllegalStateException("Missing test data file: testdata/" + file);
            return MAPPER.readValue(in, type);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot parse testdata/" + file, e);
        }
    }

}
