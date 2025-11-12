package dsa_java.backtracking;

public class findsubset {
    
    public static void findSubset(String str,int i,String ans){
        if(i == str.length()){
            if(ans.length() == 0){
                System.out.println("null");
            }
            else{
                System.out.println(ans);
            }
            return;
        }

        findSubset(str, i+1, ans+str.charAt(i));
        findSubset(str, i+1, ans);
    }
    public static void main(String args[]){
        String a = "abc";
        findSubset(a, 0, "");
    }
}

