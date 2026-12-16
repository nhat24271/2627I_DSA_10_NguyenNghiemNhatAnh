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


class Result {
    static int[] parent;
    static int[] size;

    public static int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public static boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA == rootB) {
            return false;
        }

        if (size[rootA] < size[rootB]) {
            parent[rootA] = rootB;
            size[rootB] += size[rootA];
        } else {
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
        }

        return true;
    }

    public static int kruskals(
            int gNodes,
            List<Integer> gFrom,
            List<Integer> gTo,
            List<Integer> gWeight) {

        int m = gFrom.size();
        int[][] edges = new int[m][3];

        for (int i = 0; i < m; i++) {
            edges[i][0] = gFrom.get(i);
            edges[i][1] = gTo.get(i);
            edges[i][2] = gWeight.get(i);
        }

        Arrays.sort(edges, (a, b) -> {
            if (a[2] != b[2]) {
                return Integer.compare(a[2], b[2]);
            }

            return Long.compare(
                (long) a[0] + a[1] + a[2],
                (long) b[0] + b[1] + b[2]
            );
        });

        parent = new int[gNodes + 1];
        size = new int[gNodes + 1];

        for (int i = 1; i <= gNodes; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int totalWeight = 0;
        int count = 0;

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            if (union(u, v)) {
                totalWeight += w;
                count++;

                if (count == gNodes - 1) {
                    break;
                }
            }
        }

        return totalWeight;
    }
}

public class ReallySpecialSubtree {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] gNodesEdges = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int gNodes = Integer.parseInt(gNodesEdges[0]);
        int gEdges = Integer.parseInt(gNodesEdges[1]);

        List<Integer> gFrom = new ArrayList<>();
        List<Integer> gTo = new ArrayList<>();
        List<Integer> gWeight = new ArrayList<>();

        IntStream.range(0, gEdges).forEach(i -> {
            try {
                String[] gFromToWeight = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                gFrom.add(Integer.parseInt(gFromToWeight[0]));
                gTo.add(Integer.parseInt(gFromToWeight[1]));
                gWeight.add(Integer.parseInt(gFromToWeight[2]));
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int res = Result.kruskals(gNodes, gFrom, gTo, gWeight);

        // Write your code here.
        bufferedWriter.write(String.valueOf(res));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
