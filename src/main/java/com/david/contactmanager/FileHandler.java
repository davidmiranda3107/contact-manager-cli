package com.david.contactmanager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.List;

public class FileHandler {
    private static final String FILE = "contacts.json";
    private final Gson gson;

    public FileHandler() {
        gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDateTime.class,
                        (com.google.gson.JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) ->
                                new com.google.gson.JsonPrimitive(src.toString()))
                .registerTypeAdapter(LocalDateTime.class,
                        (com.google.gson.JsonDeserializer<LocalDateTime>) (json, typeOfT, context) ->
                                LocalDateTime.parse(json.getAsString()))
                .create();
    }

    public void save(List<Contact> contacts) {
        try (FileWriter fw = new FileWriter(FILE)) {
            gson.toJson(contacts, fw);
            System.out.println("Saved " + contacts.size() + " contacts to " + FILE);
        } catch (Exception e) {
            System.out.println("Error saving contacts: " + e.getMessage());
        }
    }

    public List<Contact> load() {
        try (FileReader fr = new FileReader(FILE)) {
            Type type = new TypeToken<List<Contact>>(){}.getType();
            List<Contact> list = gson.fromJson(fr, type);
            System.out.println("Loaded " + (list != null ? list.size() : 0) + " contacts from " + FILE);
            return list;
        } catch (Exception e) {
            System.out.println("No contacts file found or error reading. Starting with empty list.");
            return null;
        }
    }
}
