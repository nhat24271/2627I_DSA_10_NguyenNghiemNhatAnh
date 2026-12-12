import java.io.*;
import java.util.*;

public class CorrectnessInvariant {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> arr = new ArrayList<>();
        for(int i = 0; i<n; ++i) {
            arr.add(sc.nextInt());
        }
        
        for(int i = 1; i<n; ++i) {
            int key = arr.get(i);
            int j = i - 1;
            while(j>=0 && arr.get(j)>key) {
                arr.set(j + 1, arr.get(j));
                --j;
            }
            arr.set(j + 1, key);
        }
        printArrays(arr);
    }
    static void printArrays(List<Integer> arr) {
        StringBuffer sb = new StringBuffer();
        for(int num: arr) {
            sb.append(num+" ");
        }
        System.out.println(sb.toString());
    }
}