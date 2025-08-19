public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to CS 112!");
        
        System.out.println("Will we be learning about computer science? " + Main.isAlike("computer science")); //By saying "computer science" it's looking if the word is in the module (refer to line 18)
        System.out.println("Will we be learning about graphic design? " + Main.isAlike("graphic design")); //As we can tell "graphic design" cannot be found in our String message

        Main.printIntroMessage();

        Course favorite = new Course();
        

        favorite.setCourseName("CS 111");
        favorite.setMainTopic("data types");

        System.out.println("I remember learning... " + favorite); //By saying "favorite" this calls both strings
    }

    //static method that is void
    public static void printIntroMessage() {
        System.out.println("Let's learn about the computer science!");
    }

    //static method returning a value
    public static boolean isAlike(String module) {
        String introMessage = "Let's learn about the computer science!";

        return introMessage.contains(module);
    }
}