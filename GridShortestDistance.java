// import java.util.*;

// public class GridShortestDistance {
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     int m = sc.nextInt();

//     int[][] mat = new int[n][m];
//     int dist[][] = new int[n][m];

//     for(
//     int i = 0;i<n;i++)
//     {
//         Arrays.fill(dist[i], -1);
//     }queue<pair<int,int>>q;int dx[2]={0,1};int dy[2]={1,0};q.offer({0,0});dist[0][0]=1;

//     while(!q.isEmpty()){
//         auto[i,j]=q.poll;
//         for(k=0;k<2;k++){
//             int ni=1+dx[k];
//             int nj=1+dy[k];

//         if(ni<n && nj<m  && dist[ni][nj]== -1){
//             dist[ni][nj]=dist[i][j]+1;
//             q.offer({ni,nj})
//         }
//         }
//     }
// }

import java.util.*;

public class GridShortestDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] dist = new int[n][m];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], -1);
        }

        Queue<int[]> q = new LinkedList<>();

        int[] dx = { 0, 1 };
        int[] dy = { 1, 0 };

        q.offer(new int[] { 2, 2 });
        dist[2][2] = 0;

        while (!q.isEmpty()) {

            int[] curr = q.poll();
            int i = curr[0];
            int j = curr[1];

            for (int k = 0; k < 2; k++) {
                int ni = i + dx[k];
                int nj = j + dy[k];

                if (ni < n && nj < m && dist[ni][nj] == -1) {
                    dist[ni][nj] = dist[i][j] + 1;
                    q.offer(new int[] { ni, nj });
                }
            }
        }
        System.out.println("Shortest distance matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(dist[i][j] + " ");
            }
            System.out.println();
        }
    }
}
