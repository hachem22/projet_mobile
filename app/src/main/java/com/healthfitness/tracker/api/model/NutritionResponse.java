package com.healthfitness.tracker.api.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class NutritionResponse {

    @SerializedName("results")
    private List<FoodItem> results;

    @SerializedName("totalResults")
    private int totalResults;

    public List<FoodItem> getResults() {
        return results;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public static class FoodItem {
        @SerializedName("id")
        private int id;

        @SerializedName("name")
        private String name;

        @SerializedName("nutrition")
        private Nutrition nutrition;

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public Nutrition getNutrition() {
            return nutrition;
        }
    }

    public static class Nutrition {
        @SerializedName("calories")
        private double calories;

        @SerializedName("protein")
        private double protein;

        @SerializedName("carbs")
        private double carbs;

        @SerializedName("fat")
        private double fat;

        public double getCalories() {
            return calories;
        }

        public double getProtein() {
            return protein;
        }

        public double getCarbs() {
            return carbs;
        }

        public double getFat() {
            return fat;
        }
    }
}
