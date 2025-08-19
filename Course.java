public class Course {
    //INSTANCE VARIABLES
    //I followed along the demo video but I wanted to experiment a little with a different class name and instance variables with the help of ChatGPT - Janelle
    private String courseName; //example: "CS 112"
    private String mainTopic; //example: "OOP"
    private int moduleCount; //example 8

    //CONSTRUCTORS
    public Course(String courseName, String mainTopic, int moduleCount) {
        this.setCourseName(courseName);
        this.setMainTopic(mainTopic);
        this.setModuleCount(moduleCount);
    }

    //DEFAULT CONSTRUCTOR
    public Course() {
        this("CS 112", "inheritance", 2);
    }

    //COPY CONSTRUCTOR (Hacket Challenge)
    public Course(Course original) {
        // we could potentially do it like this ```this.setCourseName(original.courseName);``` ...
        // we could also do it like this ```this(original.courseName, original.mainTopic, original.moduleCount);```
        if (original == null) {
            System.out.println("ERROR: trying to copy null object!");
            System.exit(0);
        } else {
            this.setCourseName(original.courseName);
            this.setMainTopic(original.mainTopic);
            this.setModuleCount(original.moduleCount);
        }
    }

    //MUTATORS (setters)
    public void setCourseName(String courseName) {
        this.courseName = courseName; //recall `this` is used to differentiate if two variables have the same name as parameter (local variable) or instance variable (class-level variable)
    }

    public void setMainTopic(String mainTopic) {
        this.mainTopic = mainTopic; //recall `this` is used to differentiate if two variables have the same name as parameter (local variable) or instance variable (class-level variable)
    }

    public void setModuleCount(int moduleCount) {
        this.moduleCount = moduleCount; //recall `this` is used to differentiate if two variables have the same name as parameter (local variable) or instance variable (class-level variable)
    }

    //ACCESSORS (getters)
    public String getCourseName() {
        return courseName;
    }

    public String getMainTopic() {
        return mainTopic;
    }

    public int getModuleCount() {
        return moduleCount;
    }

    
    /****OTHER REQUIRED METHODS****/
    //Referred to my labs 18 & 17 back in CS 111
    @Override
    public String toString() {
        return "Course: " + this.courseName + ", Main Topic: " + this.mainTopic + ", Module Count: " + this.moduleCount;
    }
    
    public boolean equals(Course other) {
        if (other == null) {
            return false;
        }
        return this.courseName.equals(other.courseName) &&
               this.mainTopic.equals(other.mainTopic) &&
               this.moduleCount == other.moduleCount; //recall that for int we use `==` instead of `&&`
    }
}
    


