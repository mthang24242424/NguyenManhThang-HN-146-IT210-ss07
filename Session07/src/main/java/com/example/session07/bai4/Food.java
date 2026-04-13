package com.example.session07.bai4;

public class Food {
    private String name;
    private String imagePath;

    public Food() {}

    public Food(String name, String imagePath) {
        this.name = name;
        this.imagePath = imagePath;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
}