package com.healthfitness.tracker.api.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ExerciseResponse {

    @SerializedName("exercises")
    private List<Exercise> exercises;

    public List<Exercise> getExercises() {
        return exercises;
    }

    public static class Exercise {
        @SerializedName("name")
        private String name;

        @SerializedName("type")
        private String type;

        @SerializedName("muscle")
        private String muscle;

        @SerializedName("difficulty")
        private String difficulty;

        @SerializedName("instructions")
        private String instructions;

        public String getName() {
            return name;
        }

        public String getType() {
            return type;
        }

        public String getMuscle() {
            return muscle;
        }

        public String getDifficulty() {
            return difficulty;
        }

        public String getInstructions() {
            return instructions;
        }
    }
}
