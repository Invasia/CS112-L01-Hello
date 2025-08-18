public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to CS 112!");
        
        System.out.println("Will we be learning about Object-Oriented Programming? " + Main.isAlike("OOP")); //By saying "OOP" it's looking if the word is in the module (refer to line 17)
        System.out.println("Will we be learning about overloading? " + Main.isAlike("overloading")); //As we can tell "overloading" cannot be found in our String message

        Main.printgreetingMessage();
    }

    //static method that is void
    public static void printgreetingMessage() {
        System.out.println("Let's learn about the four pillars of Object-Oriented Programming.");
    }

    //static method returning a value
    public static boolean isAlike(String module) {
        String topicIntro = "Let's learn about the four pillars of OOP.";

        return topicIntro.contains(module);
    }
}