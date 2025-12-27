package com.healthfitness.tracker.api;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.concurrent.TimeUnit;

public class ApiClient {

    private static final String SPOONACULAR_BASE_URL = "https://api.spoonacular.com/";
    private static final String FITNESS_BASE_URL = "https://api.api-ninjas.com/v1/";

    private static Retrofit nutritionRetrofit;
    private static Retrofit fitnessRetrofit;

    public static NutritionApiService getNutritionApiService() {
        if (nutritionRetrofit == null) {
            nutritionRetrofit = createRetrofit(SPOONACULAR_BASE_URL);
        }
        return nutritionRetrofit.create(NutritionApiService.class);
    }

    public static FitnessApiService getFitnessApiService() {
        if (fitnessRetrofit == null) {
            fitnessRetrofit = createRetrofit(FITNESS_BASE_URL);
        }
        return fitnessRetrofit.create(FitnessApiService.class);
    }

    private static Retrofit createRetrofit(String baseUrl) {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .build();

        return new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
}
