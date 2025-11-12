package dsa_java.string;

public class StringCmaparison {
    
    public static void main(String[] args) {
        String str1 = "Tony";
        String str2 = "Tony";
        String str3 = new String("Tony");

        if(str1 == str2) System.out.println("Equal");
        // if(str2 == str3) System.out.println("Equal");

        if (str1.equals(str3)) {
            System.out.println("Equal");
        }
    }
}

