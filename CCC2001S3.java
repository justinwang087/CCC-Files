package CCCPractice;

import java.io.*;
import java.util.*;

public class CCC2001S3 {
    public static void main(String[] args)throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        boolean[][] adj = new boolean[26][26];
        ArrayList<String> roads = new ArrayList<>();

        String s;
        while (!(s = reader.readLine()).equals("**")) {
            roads.add(s);

            int a = s.charAt(0) - 'A';
            int b = s.charAt(1) - 'A';

            adj[a][b] = true;
            adj[b][a] = true;
        }

        int count = 0;
        StringBuilder out = new StringBuilder();

        for (String road : roads) {
            int a = road.charAt(0) - 'A';
            int b = road.charAt(1) - 'A';

            adj[a][b] = false;
            adj[b][a] = false;

            boolean[] visited = new boolean[26];
            Queue<Integer> q = new LinkedList<>();

            q.add(0);
            visited[0] = true;

            while (!q.isEmpty()) {
                int cur = q.poll();

                for (int i = 0; i < 26; i++) {
                    if (adj[cur][i] && !visited[i]) {
                        visited[i] = true;
                        q.add(i);
                    }
                }
            }

            if (!visited[1]) {
                out.append(road).append("\n");
                count++;
            }

            adj[a][b] = true;
            adj[b][a] = true;
        }

        out.append("There are ").append(count).append(" disconnecting roads.\n");

        System.out.print(out);
    }
}
