package dsa_java.loops;

public class PrintReverseOfNumber {
    public static void main(String[] args) {
        int OriginalNumber = 1234;
        int rev = 0;

        while(OriginalNumber > 0){
            int lastdigit = OriginalNumber % 10;
            rev = (rev*10) + lastdigit;
            OriginalNumber = OriginalNumber/10;
            
        }
        System.out.print(rev);
    }
}

