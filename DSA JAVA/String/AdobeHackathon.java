package dsa_java.string;

public class AdobeHackathon {
    public static String removeSpecialcharAndNeighbour(String str){
        String newstr = "";
        for (int i = 0; i < str.length();i++ ) {
            if (
                ((str.charAt(i) == '$' && str.charAt(i + 1) == '$') ||
                 (str.charAt(i) == '#' && str.charAt(i + 1) == '#') ||
                 (str.charAt(i) == '*' && str.charAt(i + 1) == '*'))) {
                i += 4; 

                    newstr += str.charAt(i);
                
                
            }
            
            else if (str.charAt(i) == '$' || str.charAt(i) == '#' || str.charAt(i) == '*') {
                i+=2;
                
                    newstr += str.charAt(i);
                    
            
            }
            else {
                newstr += str.charAt(i);

            }
        }
        return newstr;
    }

    public static void main(String[] args) {
        String str = "thw$ g##bjhdwdvdg*gs$vvdd#bdudhc";
        String str1 = "$$gsbd**hggsbd";
        System.out.println(removeSpecialcharAndNeighbour(str));
        System.out.println(removeSpecialcharAndNeighbour(str1));
    }
}

