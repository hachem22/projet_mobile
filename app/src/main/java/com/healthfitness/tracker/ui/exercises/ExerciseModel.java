package com.healthfitness.tracker.ui.exercises;

public class ExerciseModel {
    private String name;
    private String instructions;
    private String videoUrl;
    private int iconResId;

    public ExerciseModel(String name, String instructions, String videoUrl, int iconResId) {
        this.name = name;
        this.instructions = instructions;
        this.videoUrl = videoUrl;
        this.iconResId = iconResId;
    }

    public String getName() { return name; }
    public String getInstructions() { return instructions; }
    public String getVideoUrl() { return videoUrl; }
    public int getIconResId() { return iconResId; }
}
