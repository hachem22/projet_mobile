package com.healthfitness.tracker.api;

import com.healthfitness.tracker.api.model.NutritionResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface NutritionApiService {

    // Spoonacular API endpoint for food search
    @GET("food/ingredients/search")
    Call<NutritionResponse> searchFood(
            @Query("query") String query,
            @Query("number") int number,
            @Query("apiKey") String apiKey);

    // Get nutrition information for a specific food
    @GET("food/ingredients/{id}/information")
    Call<NutritionResponse> getFoodNutrition(
            @Query("id") int foodId,
            @Query("amount") double amount,
            @Query("apiKey") String apiKey);
}
