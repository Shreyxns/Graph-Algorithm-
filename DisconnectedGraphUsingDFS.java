import java.util.*;

public class DisconnectedGraphUsingDFS {

    static void dfs(int source, ArrayList<ArrayList<Integer>> adj, boolean[] vis) {
        vis[source] = true;
        System.out.print(source);

        for (int v : adj.get(source)) {
            if (!vis[v]) {
                dfs(v, adj, vis);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int e = sc.nextInt();

        int[][] edges = new int[e][2];

        for (int i = 0; i < e; i++) {
            edges[i][0] = sc.nextInt();
            edges[i][1] = sc.nextInt();
        }

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < e; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (vis[i] == false) {
                dfs(i, adj, vis);
                System.out.println();
            }
        }

    }
}
