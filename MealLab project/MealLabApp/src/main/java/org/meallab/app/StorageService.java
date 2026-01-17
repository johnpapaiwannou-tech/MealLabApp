package org.meallab.app;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import gr.meallab.api.model.Meal;

public class StorageService {

    private static final Gson gson = new Gson();
    private static final String DATA_DIR = "user-data";
    private static final String FAVORITES_FILE = DATA_DIR + "/favorites.json";
    private static final String COOKED_FILE = DATA_DIR + "/cooked.json";

    static {
        new File(DATA_DIR).mkdirs();
    }

    public static void saveFavorites(List<Meal> meals) {
        saveToFile(FAVORITES_FILE, meals);
    }

    public static void saveCooked(List<Meal> meals) {
        saveToFile(COOKED_FILE, meals);
    }

    public static List<Meal> loadFavorites() {
        return loadFromFile(FAVORITES_FILE);
    }

    public static List<Meal> loadCooked() {
        return loadFromFile(COOKED_FILE);
    }

    private static void saveToFile(String path, List<Meal> meals) {
        try (FileWriter writer = new FileWriter(path)) {
            gson.toJson(meals, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static List<Meal> loadFromFile(String path) {
        File file = new File(path);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileReader reader = new FileReader(file)) {
            Type type = new TypeToken<List<Meal>>() {}.getType();
            List<Meal> meals = gson.fromJson(reader, type);
            return meals != null ? meals : new ArrayList<>();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
