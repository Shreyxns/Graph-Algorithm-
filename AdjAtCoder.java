import java.util.*;

public class AdjAtCoder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        ArrayList<ArrayList<Integer>> lis = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            lis.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            lis.get(u).add(v);
            lis.get(v).add(u);
        }

        for (int i = 1; i <= n; i++) {
            Collections.sort(lis.get(i));
            System.out.print(lis.get(i).size());

            for (int j = 0; j < lis.get(i).size(); j++) {
                System.out.print(" " + lis.get(i).get(j));
            }
            System.out.println();
        }
    }
}