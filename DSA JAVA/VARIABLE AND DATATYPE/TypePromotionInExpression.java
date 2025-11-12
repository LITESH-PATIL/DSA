package dsa_java.variable_and_datatype;

public class TypePromotionInExpression {
    public static void main(String[] args) {
        byte a = 5;
        short b = 20;
        char c = 'a';

        System.err.println(a + b * c);

        int s = a + b * c; 

        System.out.println(s);

        byte b1 = 5;
        // b1 = b1 * 2; Error : Java automatically promotes expression variable into int or largest datatype in the expression 
        
        b1 = (byte) (b1*2);

        int b11 = b1 * 2;
        System.out.println(b11); 
    }
}

