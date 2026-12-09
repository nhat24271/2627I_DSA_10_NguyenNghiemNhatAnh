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

// file được viết để nộp lên hackerRank nên chưa viết lại phần nhập dữ liệu =>> không chạy được nếu nhập tay dữ liệu

class Result {

    /*
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */

    public static int connectedCell(List<List<Integer>> matrix) {
    // Write your code here
        int n = matrix.size();
        int m = matrix.get(0).size();
        boolean[][] visited = new boolean[n][m];
        int maxRegion=0;
        for(int r=0; r<n; ++r) {
            for(int c=0; c<m; ++c) {
                if(!visited[r][c]) {
                    int regionArea = dfs(matrix, visited, r, c);
                    maxRegion = Math.max(maxRegion, regionArea);
                }
            }
        }
        return maxRegion;
    }

    static int dfs(List<List<Integer>> matrix, boolean[][] visited,int r,int c) {
        int n = matrix.size();
        int m = matrix.get(0).size();
        if(r<0||r>=n||c<0||c>=m||visited[r][c]||matrix.get(r).get(c)==0) {return 0;}
        visited[r][c] = true;
        int size = 1;
        for(int dr=-1; dr<=1; ++dr) {
            for(int dc=-1; dc<=1; ++dc) {
                if(dr==0&&dc==0) {continue;}
                size+=dfs(matrix, visited, r+dr,c+dc);
            }
        }
        return size;
    }
}

public class ConnectedCellsInAGrid {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                    Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                        .map(Integer::parseInt)
                        .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
