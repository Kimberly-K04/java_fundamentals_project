public class Main {

    // Fields (state)
    private String name;

    // Constructor
    public Main(String name) {
        this.name = name;
    }

    // Method (behavior)
    public void greet() {
        System.out.println("Hello, " + name + "!");
    }

    // Main method: where the JVM starts
    public static void main(String[] args) {
        Main m = new Main("Kim");
        m.greet();
    }
}
