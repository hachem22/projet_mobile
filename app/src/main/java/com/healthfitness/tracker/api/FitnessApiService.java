package com.healthfitness.tracker.api;

import com.healthfitness.tracker.api.model.ExerciseResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface FitnessApiService {

    // Get exercise suggestions
    @GET("exercises")
    Call<ExerciseResponse> getExerciseSuggestions(
            @Query("muscle") String muscle,
            @Query("type") String type,
            @Query("difficulty") String difficulty);
}
