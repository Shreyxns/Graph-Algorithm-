// import java.util.*;

// public class BFS {

//     static void SimpleBFS(int n, int source, ArrayList<ArrayList<Integer>> adj) {
//         boolean[] vis = new boolean[n + 1];
//         ArrayList<Integer> ans = new ArrayList<>();
//         Queue<Integer> q = new LinkedList<>();

//         q.offer(source);
//         vis[source] = true;
//         while (!q.isEmpty()) {
//             int u = q.poll();
//             ans.add(u);

//             for (int it : adj.get(u)) {
//                 if (vis[it] == false) {
//                     vis[it] = true;
//                     q.offer(it);
//                 }
//             }
//         }
//         System.out.println(ans);
//     }

//     static void LevelOrder(int n, int source, ArrayList<ArrayList<Integer>> adj) {
//         boolean[] vis = new boolean[n + 1];
//         Queue<Integer> q = new LinkedList<>();

//         q.offer(source);
//         vis[source] = true;
//         while (!q.isEmpty()) {
//             int size = q.size();
//             for (int i = 0; i < size; i++) {
//                 int u = q.poll();
//                 System.out.print(u);
//             }
//             for (int it : adj.get(u)) {
//                 if (vis[it] == false) {
//                     vis[it] = true;
//                     q.offer(it);
//                 }
//             }
//         }
//         System.out.println();
//     }

//     static void shortestdist(int n, int source, ArrayList<ArrayList<Integer>> adj) {
//         int[] dist = new int[n + 1];
//         Arrays.fill(dist, -1);

//         Queue<Integer> q = new LinkedList<>();
//         q.offer(source);
//         dist[source] = 0;
//         while (!q.isEmpty()) {
//             int u = q.poll;
//             for (int it : adj.get(u)) {
//                 if (dist[it] == -1) {
//                     dist[it] = dist[u] + 1;
//                     q.push(it);
//                 }
//             }
//         }
//         for (int i = 0; i < n; i++) {
//             System.out.println(source + "-->" + i + ":" + dist[i]);
//         }
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int e = sc.nextInt();

//         ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
//         for (int i = 0; i <= n; i++) {
//             adj.add(new ArrayList<>());
//         }

//         for (int i = 0; i < e; i++) {
//             int u = sc.nextInt();
//             int w = sc.nextInt();
//             adj.get(u).add(v);
//             adj.get(v).add(u);
//         }
//         for (int i = 1; i <= n; i++) {
//             System.out.println(i + "->" + adj.get(i));
//         }
//         int source = sc.nextInt();

//         System.out.println("Simple BFS");
//         SimpleBFS(n,source,adj);

//         System.out.println("Level Order BFS");
//         LevelOrder(n,start,adj);

//         System.out.println("Shortest Distance BFS");
//         shortestDist(n,start,adj);
//     }

import java.util.*;

public class BFS {
    static void SimpleBFS(int n, int source, ArrayList<ArrayList<Integer>> adj) {

        boolean[] vis = new boolean[n + 1];
        ArrayList<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();

        q.offer(source);
        vis[source] = true;

        while (!q.isEmpty()) {
            int u = q.poll();
            ans.add(u);

            for (int it : adj.get(u)) {
                if (!vis[it]) {
                    vis[it] = true;
                    q.offer(it);
                }
            }
        }

        System.out.println(ans);
    }

    // 2. Level Order BFS
    static void LevelOrder(int n, int source, ArrayList<ArrayList<Integer>> adj) {

        boolean[] vis = new boolean[n + 1];
        Queue<Integer> q = new LinkedList<>();

        q.offer(source);
        vis[source] = true;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int u = q.poll();
                System.out.print(u + " ");

                for (int it : adj.get(u)) {
                    if (!vis[it]) {
                        vis[it] = true;
                        q.offer(it);
                    }
                }
            }

            System.out.println();
        }
    }

    // 3. Shortest Distance BFS
    static void shortestdist(int n, int source, ArrayList<ArrayList<Integer>> adj) {

        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();

        q.offer(source);
        dist[source] = 0;

        while (!q.isEmpty()) {

            int u = q.poll();

            for (int it : adj.get(u)) {
                if (dist[it] == -1) {
                    dist[it] = dist[u] + 1;
                    q.offer(it);
                }
            }
        }

        for (int i = 1; i <= n; i++) {
            System.out.println(source + " --> " + i + " : " + dist[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        // Edge input
        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Print adjacency list
        for (int i = 1; i <= n; i++) {
            System.out.println(i + " -> " + adj.get(i));
        }

        int source = sc.nextInt();

        System.out.println("Simple BFS:");
        SimpleBFS(n, source, adj);

        System.out.println("Level Order BFS:");
        LevelOrder(n, source, adj);

        System.out.println("Shortest Distance BFS:");
        shortestdist(n, source, adj);
    }
}
