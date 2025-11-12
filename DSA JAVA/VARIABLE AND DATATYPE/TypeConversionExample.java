package dsa_java.variable_and_datatype;

// import java.util.*;
public class TypeConversionExample {
    public static void main(String[] args) {
        byte b = 10;
        short s = b;              // byte → short (✅ OK)
        int i = s;                // short → int (✅ OK)
        long l = i;               // int → long (✅ OK)
        float f = l;              // long → float (✅ OK)
        double d = f;             // float → double (✅ OK)
        // Scanner sc = new Scanner(System.in);

        // int ii = sc.nextInt();


        System.out.println("byte value: " + b);
        System.out.println("short value: " + s);
        System.out.println("int value: " + i);
        // System.out.println("int value: " + ii);
        System.out.println("long value: " + l);
        System.out.println("float value: " + f);
        System.out.println("double value: " + d);

        // ❌ Error examples (if done without explicit casting):

        // byte b2 = s;   // ❌ Error: possible lossy conversion from short to byte
        // short s2 = i;  // ❌ Error: possible lossy conversion from int to short
        // int i2 = l;    // ❌ Error: possible lossy conversion from long to int
        // long l2 = f;   // ❌ Error: possible lossy conversion from float to long
        // float f2 = d;  // ❌ Error: possible lossy conversion from double to float


        /*
         * int num = sc.nextFloat() // ❌ Error:
         * int num = sc.nextInt() // (✅ OK)
         * 
         * 
         */
    }
}

