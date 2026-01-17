package org.meallab.app;

import gr.meallab.api.model.Meal;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class FavoritesView extends VBox {

    private ListView<Meal> listView = new ListView<>();

    public FavoritesView() {
        getChildren().add(listView);
    }

    public void refresh() {
        listView.getItems().setAll(UserLists.getFavorites());
    }
}
