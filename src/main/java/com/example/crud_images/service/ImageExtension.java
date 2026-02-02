package com.example.crud_images.service;

public enum ImageExtension {
    JPG, JPEG, PNG;

    //check when user upload image and check extension
    public static boolean isValid(String extension) {
        for (ImageExtension e : values()) {
            if (e.name().equalsIgnoreCase(extension)) {
                return true;
            }
        }
        return false;
    }
}

