import java.io.*;
import java.util.*;

public class QuicksortInPlace {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> arr = new ArrayList<>();
        for(int i = 0; i<n; ++i) {
            arr.add(sc.nextInt());
        }
        partition(0, n-1, arr);
    }
    
    static void partition(int low, int high, List<Integer> arr) {
        if(low>=high) {return;}
        int pivot = arr.get(high);
        int i = low;
        for(int j = low; j<high; ++j) {
            if(arr.get(j)<pivot) {
                swap(i, j, arr);
                ++i;
            }
        }
        swap(i, high, arr);
        printArray(arr);
        partition(low, i-1, arr);
        partition(i+1, high, arr);
    }
    
    static void swap(int i, int j, List<Integer> arr) {
        int temp = arr.get(i);
        arr.set(i, arr.get(j));
        arr.set(j, temp);
    }
    
    static void printArray(List<Integer> arr) {
        StringBuffer sb = new StringBuffer();
        for(int i: arr) {
            sb.append(i+" ");
        }
        System.out.println(sb.toString());
    }
}