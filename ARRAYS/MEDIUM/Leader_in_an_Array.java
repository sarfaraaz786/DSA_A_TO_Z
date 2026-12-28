// GFG
// PREMIUM QUESTION OF LEETCODE

import java.util.ArrayList;
import java.util.Collections;


public class Leader_in_an_Array {
    static ArrayList<Integer> leaders(int[] arr) {
        // BRUTE FORCE O(n2)
        // ArrayList<Integer> list = new ArrayList<>();

        // for(int i=0;i<arr.length-1;i++) {
        //     int currEle = arr[i];
        //     boolean flag = false;
        //     for(int j=i+1;j<arr.length;j++) {
        //         if(currEle >= arr[j]) {
        //             flag = true;
        //         } else {
        //             flag = false;
        //             break;
        //         }
        //     }

        //     if(flag) {
        //         list.add(currEle);
        //     }
        // }

        // list.add(arr[arr.length - 1]);
        // return list;

        // OPTIMAL O(n)
        ArrayList<Integer> list = new ArrayList<>();
        int maxEle = arr[arr.length - 1];
        list.add(maxEle);

        for(int i=arr.length - 2;i>=0;i--) {
            if(arr[i] >= maxEle) {
                maxEle = arr[i];
                list.add(arr[i]);
            }
        }

        Collections.reverse(list);
        return list;

    }
    public static void main(String[] args) {
        int arr[] = {16, 17, 4, 3, 5, 2};

        ArrayList<Integer> ans = leaders(arr);
        System.out.println("hii");
        System.out.print(ans.toString());
    }    
}
