package dsa_java.recursion_java.practiceproblem;

public class towerofhanoi {
    
    public static void towerOfHanoi(int n, String src, String helper, String dest) {
        if (n == 1) {
            System.out.println("transfer disk " + n + " from " + src + " to " + dest);
            return;
        }
        // Transfer top n-1 disks from src to helper using dest as 'helper'
        towerOfHanoi(n - 1, src, dest, helper);
        // Transfer nth disk from src to dest
        System.out.println("transfer disk " + n + " from " + src + " to " + helper);
        // Transfer n-1 disks from helper to dest using src as 'helper'
        towerOfHanoi(n - 1, helper, src, dest);
    }

    public static void main(String args[]) {
        int n = 4;
        towerOfHanoi(n, "A", "B", "C");
    }
}

