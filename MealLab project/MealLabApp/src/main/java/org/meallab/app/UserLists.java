package org.meallab.app;

import java.util.ArrayList;
import java.util.List;
import gr.meallab.api.model.Meal;

public class UserLists {

    private static final List<Meal> favorites = new ArrayList<>();
    private static final List<Meal> cooked = new ArrayList<>();
    
    static {
        favorites.addAll(StorageService.loadFavorites());
        cooked.addAll(StorageService.loadCooked());
    }


    public static List<Meal> getFavorites() {
        return favorites;
    }

    public static List<Meal> getCooked() {
        return cooked;
    }

    public static void addToFavorites(Meal meal) {
        if (!favorites.contains(meal)) {
            favorites.add(meal);
        }
    }

    public static void addToCooked(Meal meal) {
        if (!cooked.contains(meal)) {
            cooked.add(meal);
            favorites.remove(meal);
        }
    }
}

