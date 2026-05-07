package com.yurii.pavlenko.bio.models;

/**
 * A record representing a person with a name and age.
 * Includes a static constant for species and a custom greeting method.
 */
public record Person(String name, int age) {

    // Static constant shared by all instances of the record
    public static final String SPECIES = "Homo sapiens";

    /**
     * Generates a personalized greeting including name, age, and species.
     * @return A formatted greeting string.
     */
    public String greeting() {
        return String.format("Hello, my name is %s, I'm %d years old. I'm %s.",
                name, age, SPECIES);
    }
}