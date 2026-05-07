# Character Biography: Records with Behavior (JavaBasics_Task_399_V0.1)

## 📖 Description
In application design, data carriers often need to provide derived information or standardized interactions. This project explores the **Extended Capabilities of Java Records**. While records are primarily for data storage, they can include static constants and instance methods. In this character biography simulation, we define a `Person` record that shares a common `SPECIES` constant among all instances while providing a personalized `greeting()` method. This demonstrates how to encapsulate both state and relevant behavior in a concise, modern Java structure.

## 📋 Requirements Compliance
- **Static Shared State**: Implemented a `static final` constant to store universal species information.
- **Dynamic Behavior**: Added a custom instance method to generate personalized greetings.
- **Component Access**: Leveraged built-in accessors (`name()` and `age()`) within the custom logic.

## 🚀 Architectural Stack
- Java 16+ (Records, Static Constants, Instance Methods)

## 🏗️ Implementation Details
- **Person**: A record representing an individual with a name, age, and a shared species type.
- **BioLauncherApp**: The entry point for creating a character and displaying their greeting.

## 📋 Expected result
```text
Hello, my name is Greg, I'm 25 years old. I'm Homo sapiens.
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_399/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── BioLauncherApp.java
    │                 └── bio/
    │                     └── models/
    │                         └── Person.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.bio.models.Person;

public class BioLauncherApp {

    public static void main(String[] args) {
        Person greg = new Person("Greg", 25);
        System.out.println(greg.greeting());
    }
}
```
```java
package com.yurii.pavlenko.bio.models;

public record Person(String name, int age) {

    public static final String SPECIES = "Homo sapiens";

    public String greeting() {
        return String.format("Hello, my name is %s, I'm %d years old. I'm %s.",
                name, age, SPECIES);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
