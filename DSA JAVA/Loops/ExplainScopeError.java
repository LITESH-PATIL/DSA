package dsa_java.loops;

public class ExplainScopeError {
    public static void main(String[] args) {
        System.out.println("The error is that variable 'i' is declared inside the for loop, so it's not accessible outside the loop.");
        System.out.println("To fix it, declare 'i' before the loop:");
        System.out.println("int i;");
        System.out.println("for(i=0; i<=5; i++) { ... }");
        System.out.println("System.out.println(\"i after the loop = \" + i); // Now this works.");
    }
}
