import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

// Đây là code em viết trong hackerRank để chạy.
// Cần sửa tên class thành Solution
class Result {

    /*
     * Complete the 'shortestReach' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY edges
     *  3. INTEGER s
     */
    
    static class Node {
        int vertex;
        int distance;
        Node() {}
        Node(int vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
    // Write your code here
        int[][] adj = new int[n+1][n+1];
        for(int i = 0; i<=n; ++i) {
            Arrays.fill(adj[i], -1);
        }
        for(List<Integer> edge: edges) {
            int u = edge.get(0);
            int v = edge.get(1);
            int w = edge.get(2);
            if(adj[u][v]==-1||adj[u][v]>w) {
                adj[u][v]=w;
                adj[v][u]=w;
            }
        }
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[s] = 0;
        PriorityQueue<Node> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.distance, b.distance)
        );
        boolean[] visited = new boolean[n+1];
        dist[s] = 0;
        pq.offer(new Node(s, 0));
        
        while(!pq.isEmpty()) {
            Node current = pq.poll();
            int u = current.vertex;
            if(visited[u]) {continue;}
            visited[u] = true;
            int[] row = adj[u];
            for(int v = 1; v<=n; ++v) {
                int w = row[v];
                if (w==-1||visited[v]) {continue;}
                int newDict = dist[u] + w;
                if(newDict<dist[v]) {
                    dist[v] = newDict;
                    pq.offer(new Node(v, newDict));
                }
            }
        }
        
        List<Integer> result = new ArrayList<>();
        for(int i = 1; i<=n; ++i) {
            if(i==s) {continue;}
            if(dist[i]==Integer.MAX_VALUE) {
                result.add(-1);
            } else {
                result.add(dist[i]);
            }
        }
        return result;
    }

}

public class ShortestReach2 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                int n = Integer.parseInt(firstMultipleInput[0]);

                int m = Integer.parseInt(firstMultipleInput[1]);

                List<List<Integer>> edges = new ArrayList<>();

                IntStream.range(0, m).forEach(i -> {
                    try {
                        edges.add(
                            Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                        );
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                });

                int s = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> result = Result.shortestReach(n, edges, s);

                bufferedWriter.write(
                    result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                    + "\n"
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
