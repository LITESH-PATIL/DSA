package dsa_java.recursion_java.practiceproblem;

public class numberTostring {
    public static String numToString(int n, StringBuilder str) {

        if (n == 0) {
            return "";
        }
        int num = n % 10;
        StringBuilder temp = new StringBuilder();
        switch (num) {
            case 1:
                temp.append("ONE ");
                break;
            case 2:
                temp.append("TWO ");
                break;
            case 3:
                temp.append("THREE ");
                break;
            case 4:
                temp.append("FOUR ");
                break;
            case 5:
                temp.append("FIVE ");
                break;
            case 6:
                temp.append("SIX ");
                break;
            case 7:
                temp.append("SEVEN ");
                break;
            case 8:
                temp.append("EIGHT ");
                break;
            case 9:
                temp.append("NINE ");
                break;
            case 0:
                temp.append("ZERO ");
                break;
            default:
                throw new AssertionError();
        }
        return numToString(n / 10, str).concat(temp.toString());
    }

    public static void main(String args[]) {
        int n = 1947;
        System.out.println(numToString(n, new StringBuilder("")));

    }
}

