public class Student {

    // Fields (state), private = encapsulation
    private String name;
    private int studentId;
    private String email;
    private String course;

    // Constructor
    public Student(String name, int studentId, String email, String course) {
        this.name = name;
        this.studentId = studentId;
        this.email = email;
        this.course = course;
    }

    // Getters
    public String getName() { return name; }
    public int getStudentId() { return studentId; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }

    // Behavior
    public void displayDetails() {
        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
    }
}
