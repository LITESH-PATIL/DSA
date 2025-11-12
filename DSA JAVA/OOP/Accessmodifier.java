package dsa_java.oop;

class Example {
    private int privateVar = 1;         // Only accessible in this class
    int defaultVar = 2;                 // Accessible in same package (default)
    protected int protectedVar = 3;     // Accessible in same package & subclasses
    public int publicVar = 4;           // Accessible everywhere

    void show() {
        // All variables accessible here
        System.out.println("privateVar: " + privateVar);
        System.out.println("defaultVar: " + defaultVar);
        System.out.println("protectedVar: " + protectedVar);
        System.out.println("publicVar: " + publicVar);
    }
}

public class Accessmodifier {
    public static void main(String[] args) {
        Example obj = new Example();
        // System.out.println(obj.privateVar); // Error: private
        System.out.println(obj.defaultVar);    // OK: default
        System.out.println(obj.protectedVar);  // OK: protected (same package)
        System.out.println(obj.publicVar);     // OK: public
        obj.show();                            // All accessible inside class
    }
}

