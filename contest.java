import java.util.*;
import java.io.*;

public class contest {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        long MOD = 676767677L;
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            int[] b = new int[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                b[i] = Integer.parseInt(st.nextToken());
            }

            // c[k] = number of people with b[i] = k
            int[] c = new int[m];
            for (int i = 0; i < n; i++) {
                c[b[i]]++;
            }

          
            long[] S = new long[m + 1];
            for (int k = 0; k < m; k++) {
                S[k + 1] = S[k] + c[k];
            }

            long ans = 1;
            boolean possible = true;

            for (int i = 0; i < n && possible; i++) {
                if (b[i] == 0) continue;

                int ti = b[i];

     
                int minNeighbor = Integer.MAX_VALUE;
                if (i > 0) minNeighbor = Math.min(minNeighbor, b[i - 1]);
                if (i < n - 1) minNeighbor = Math.min(minNeighbor, b[i + 1]);

                if (minNeighbor == Integer.MAX_VALUE) {
                  
                    possible = false;
                    break;
                }

                int ei = minNeighbor + 1;

                if (ei > ti) {
                    possible = false;
                } else if (ei == ti) {
                    ans = ans * S[ti] % MOD;
                } else {
                  
                    ans = ans * c[ti - 1] % MOD;
                }
            }

            sb.append(possible ? ans : 0).append('\n');
        }

        System.out.print(sb);
    }
}
