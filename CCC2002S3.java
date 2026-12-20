package CCCPractice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CCC2002S3 {
    static int R, C, M;
    static char[][] grid;
    static String instructions;

    static int[] dr = {-1, 0, 1, 0};
    static int[] dc = {0, 1, 0, -1};

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        R = Integer.parseInt(reader.readLine());
        C = Integer.parseInt(reader.readLine());

        grid = new char[R][C];

        for (int i = 0; i < R; i++) {
            grid[i] = reader.readLine().toCharArray();
        }

        M = Integer.parseInt(reader.readLine());
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < M; i++) {
            sb.append(reader.readLine());
        }

        instructions = sb.toString();

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (grid[i][j] == 'X') continue;

                for (int d = 0; d < 4; d++) {
                    check(i, j, d);
                }
            }
        }

        for (int i = 0; i < R; i++) {
            System.out.println(new String(grid[i]));
        }
    }
    public static void check(int r, int c, int dir) {
        for (int i = 0; i < M; i++) {
            char move = instructions.charAt(i);

            if (move == 'R') {
                dir = (dir + 1) % 4;
            } else if (move == 'L') {
                dir = (dir + 3) % 4;
            } else {
                r += dr[dir];
                c += dc[dir];

                if (r < 0 || r >= R || c < 0 || c >= C || grid[r][c] == 'X') {
                    return;
                }
            }
        }

        grid[r][c] = '*';
    }
}
