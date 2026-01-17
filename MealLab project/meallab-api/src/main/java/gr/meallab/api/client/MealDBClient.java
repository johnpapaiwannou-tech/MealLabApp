package gr.meallab.api.client;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import gr.meallab.api.model.Meal;
import gr.meallab.api.model.MealSummary;
import gr.meallab.api.model.MealResponse;

public class MealDBClient {

	private static final String BASE_URL = "https://www.themealdb.com/api/json/v1/1/";
	private final HttpClient client = HttpClient.newHttpClient();
	private final Gson gson = new Gson();

	private <T> List<T> fetch(String url, Class<T> clazz) {
		try {
			HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();

			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

			MealResponse<T> result = gson.fromJson(response.body(),
					TypeToken.getParameterized(MealResponse.class, clazz).getType());

			return result.getMeals();

		} catch (Exception e) {
			throw new RuntimeException("API Error: " + e.getMessage(), e);
		}
	}

	public List<MealSummary> searchByIngredient(String ingredient) {
		return fetch(BASE_URL + "filter.php?i=" + ingredient, MealSummary.class);
	}

	public List<MealSummary> searchByName(String name) {
		return fetch(BASE_URL + "search.php?s=" + name, MealSummary.class);
	}

	public Meal getMealById(String id) {
		List<Meal> meals = fetch(BASE_URL + "lookup.php?i=" + id, Meal.class);
		return (meals != null && !meals.isEmpty()) ? meals.get(0) : null;
	}

	public Meal getRandomMeal() {
		List<Meal> meals = fetch(BASE_URL + "random.php", Meal.class);
		return (meals != null && !meals.isEmpty()) ? meals.get(0) : null;
	}
}
