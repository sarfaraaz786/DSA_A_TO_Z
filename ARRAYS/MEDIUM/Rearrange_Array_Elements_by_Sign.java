
import java.util.ArrayList;

public class Rearrange_Array_Elements_by_Sign {
    static int[] rearrangeArray(int[] arr) {

        ArrayList<Integer> listPosi = new ArrayList<>();
        ArrayList<Integer> listNegi = new ArrayList<>();

        for(int i=0;i<arr.length;i++) {
            if(arr[i] > 0) {
                listPosi.add(arr[i]);
            } else {
                listNegi.add(arr[i]);
            }
        }

        int posiIdx = 0;
        int negiIdx = 0;
        for(int i=0;i<arr.length;i++) {
            if(i%2 == 0) {
                arr[i] = listPosi.get(posiIdx);
                posiIdx++;
            } else {
                arr[i] = listNegi.get(negiIdx);
                negiIdx++;
            }
        }
        
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {3,1,-2,-5,2,-4};

        arr = rearrangeArray(arr);

        for(int  i= 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");            
        }
    }
}
