package com.yurii.pavlenko.app;

import com.yurii.pavlenko.bio.models.Person;

/**
 * Main application for the character biography simulation.
 */
public class BioLauncherApp {

    public static void main(String[] args) {
        // Create a character named "Greg" and 25 years old
        Person greg = new Person("Greg", 25);

        // Call the greeting method and print the result
        // The record's components and the static constant are combined here.
        System.out.println(greg.greeting());
    }
}