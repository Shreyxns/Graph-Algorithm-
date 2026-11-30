import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class MessageRoute {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        ArrayList<Integer>[] adj = new ArrayList[n + 1];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            adj[a].add(b);
            adj[b].add(a);
        }
        int[] parent = new int[n + 1];
        Arrays.fill(parent, -1);

        q.add(1);
        parent[1] = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            for (int neighbor : adj[node]) {
                if (parent[neighbor] == -1) {
                    parent[neighbor] = node;
                    q.add(neighbor);
                }
            }
        }
        if (parent[n] == -1) {
            System.out.println("IMPOSSIBLE");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();
        int curr = n;
        while (curr != 0) {
            path.add(curr);
            curr = parent[curr];
        }
        Collections.reverse(path);

        System.out.println(path.size());

        for (int city : path) {
            System.out.print(city + " ");
        }

    }
}
