package dsa_java._2__operator;

public class Operator {
    public static void main(String[] args) {
        
        // (i) Expression evaluation using arithmetic operators
        int x1 = 2, y1 = 5;
        int exp1_1 = (x1 * y1 / x1); // (2 * 5) / 2 = 10 / 2 = 5
        int exp1_2 = (x1 * (y1 / x1)); // 2 * (5 / 2) = 2 * 2 = 4 (integer division)
        System.out.println("Output (i): " + exp1_1 + " , " + exp1_2);

        // (ii) Logical AND (&&) with conditions
        int x2 = 200, y2 = 50, z2 = 100;
        System.out.print("Output (ii): ");
        if (x2 > y2 && y2 > z2) {
            System.out.print("Hello ");
        }
        if (z2 > y2 && z2 < x2) {
            System.out.print("Java ");
        }
        if ((y2 + 200) < x2 && (y2 + 150) < z2) {
            System.out.print("Hello Java");
        }
        System.out.println(); // Move to next line after (ii) output

        // (iii) Compound assignment and expression evaluation
        int x3, y3, z3;
        x3 = y3 = z3 = 2;
        x3 += y3; // x = 2 + 2 = 4
        y3 -= z3; // y = 2 - 2 = 0
        z3 /= (x3 + y3); // z = 2 / (4 + 0) = 2 / 4 = 0 (integer division)
        System.out.println("Output (iii): " + x3 + " " + y3 + " " + z3);

        // (iv) Complex expression with operator precedence
        int x4 = 9, y4 = 12;
        int a4 = 2, b4 = 4, c4 = 6;
        int exp4 = 4/3 * (x4 + 34) + 9 * (a4 + b4 * c4) + (3 + y4 * (2 + a4)) / (a4 + b4 * y4);
        // 4/3 = 1 (integer division), (x + 34) = 43
        // Part1 = 1 * 43 = 43
        // Part2 = 9 * (2 + 4*6) = 9 * (2 + 24) = 9 * 26 = 234
        // Part3 = (3 + 12*(2+2)) = (3 + 12*4) = 3 + 48 = 51 / (2 + 4*12 = 2 + 48 = 50) = 51 / 50 = 1
        // Final result = 43 + 234 + 1 = 278
        System.out.println("Output (iv): " + exp4);

        // (v) Expression with grouping
        int x5 = 10, y5 = 5;
        int exp5_1 = (y5 * (x5 / y5 + x5 / y5)); // 5 * (2 + 2) = 5 * 4 = 20
        int exp5_2 = (y5 * x5 / y5 + y5 * x5 / y5); // (50/5) + (50/5) = 10 + 10 = 20
        System.out.println("Output (v):");
        System.out.println(exp5_1); // 20
        System.out.println(exp5_2); // 20
    }
}

