### You're writing a program to create short character biographies or record information about people. You need to store basic information for each character and automatically generate a greeting.

#### - Create a record class that will contain the character's name and age. Add a static constant to this class that will store the generic value "Homo sapiens" (species) for all humans.

#### - Then implement a custom method that will generate a greeting like "Hello, my name is [Name], I'm [Age] years old. I'm [Species]."

#### - In the main program, create a character object named "Greg" and 25 years old. Call the greeting method for this character and display the result.

```java
public class BioLauncherApp {
    public static void main(String[] args) {
        // Create a character named "Greg" and 25 years old
        Person greg = new Person("Greg", 25);
        
        // Call the greeting method and print the result
        System.out.println(greg.greeting());
    }
}
```
