import java.io.*;
import java.util.*;

public class QueueUsingTwoStacks {

    public static void main(String[] args) throws IOException{
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Stack<Integer> stackIn = new Stack<>();
        Stack<Integer> stackOut = new Stack<>();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int q = Integer.parseInt(br.readLine().trim());
        
        for(int i = 0; i<q; ++i) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            int type = Integer.parseInt(st.nextToken());
            switch(type) {
                case 1:
                    enQueue(stackIn, Integer.parseInt(st.nextToken()));
                    break;
                case 2:
                    deQueue(stackIn, stackOut);
                    break;
                case 3:
                    print(stackIn, stackOut);
                    break;
            }
        }
        br.close();
    }
    
    static void enQueue(Stack<Integer> stackIn, int n) {
        stackIn.push(n);
    }
    
    static void deQueue(Stack<Integer> stackIn, Stack<Integer> stackOut) {
        if(stackOut.isEmpty()) {
            while(!stackIn.isEmpty()) {
                stackOut.push(stackIn.pop());
            }
        }
        stackOut.pop();
    }
    
    static void print(Stack<Integer> stackIn, Stack<Integer> stackOut) {
        if(stackOut.isEmpty()) {
            while(!stackIn.isEmpty()) {
                stackOut.push(stackIn.pop());
            }
        }
        System.out.println(stackOut.peek());
    }
}