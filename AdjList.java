import java.util.*;

public class AdjList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<ArraysList<Integer>> lis = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for (int i = 0; i < v; i++) {
            System.out.println(i + " -> " + adj.get(i));
        }
        // degree
        for (int i = 0; i < v; i++) {
            int degree = adj.get(i).size();

            System.out.println("Degree of " + i + " = " + degree);
        }
    }
}
