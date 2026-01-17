package org.meallab.app;

import gr.meallab.api.model.Meal;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class CookedView extends VBox {

    private ListView<Meal> listView = new ListView<>();

    public CookedView() {
        getChildren().add(listView);
    }

    public void refresh() {
        listView.getItems().setAll(UserLists.getCooked());
    }
}
