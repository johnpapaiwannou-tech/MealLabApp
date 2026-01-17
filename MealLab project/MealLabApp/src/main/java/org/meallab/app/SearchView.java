package org.meallab.app;

import java.util.List;

import gr.meallab.api.client.MealDBClient;
import gr.meallab.api.model.MealSummary;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class SearchView extends VBox {

    private TextField searchField;
    private Button searchButton;
    private ListView<MealSummary> resultsList;

    private MealDBClient api = new MealDBClient();

    public SearchView() {

        setPadding(new Insets(10));
        setSpacing(10);

        searchField = new TextField();
        searchField.setPromptText("Enter ingredient");

        searchButton = new Button("Search");

        HBox searchBar = new HBox(10, searchField, searchButton);

        resultsList = new ListView<>();
        
        resultsList.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                MealSummary selected = resultsList.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    new RecipeDetailsView(selected);
                }
            }
        });


        getChildren().addAll(searchBar, resultsList);

        searchButton.setOnAction(e -> {
            resultsList.getItems().clear();
            String query = searchField.getText();

            if (query == null || query.isBlank()) {
                return;
            }

            try {
                List<MealSummary> meals = api.searchByIngredient(query);

                if (meals != null) {
                    resultsList.getItems().addAll(meals);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }
}

