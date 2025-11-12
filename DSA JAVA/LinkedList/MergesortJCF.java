package dsa_java.linkedlist;

import java.util.*;

public class MergesortJCF {

    // Merge two sorted sublists
    private static LinkedList<Integer> merge(LinkedList<Integer> left, LinkedList<Integer> right) {
        LinkedList<Integer> result = new LinkedList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i) <= right.get(j)) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        // Add remaining elements
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }

        return result;
    }

    // Merge sort using LinkedList
    public static LinkedList<Integer> mergeSort(LinkedList<Integer> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;

        LinkedList<Integer> left = new LinkedList<>(list.subList(0, mid));
        LinkedList<Integer> right = new LinkedList<>(list.subList(mid, list.size()));

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        // Add elements
        list.addFirst(2);
        list.addFirst(1);
        list.addFirst(3);
        list.addFirst(5);
        list.addFirst(4);

        System.out.println("Original List: " + list);

        // Apply merge sort
        list = mergeSort(list);
        System.out.println("Sorted List: " + list);
    }
}

