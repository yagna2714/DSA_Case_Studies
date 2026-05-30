import java.util.*;

public class SmartCityPrims {

    static int V = 7;
    static String[] locations = {"City Hall", "Hospital", "School",
                    "Market", "Railway Stn", "Park", "Airport"};

    static int minKey(int[] key, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIdx = -1;
        for (int v = 0; v < V; v++)
            if (!visited[v] && key[v] < min) { min = key[v]; minIdx = v; }
        return minIdx;
    }

    static void primMST(int[][] graph) {
        int[] parent = new int[V];
        int[] key = new int[V];
        boolean[] visited = new boolean[V];
        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0; parent[0] = -1;

        System.out.println("Building Minimum Spanning Tree...\n");

        for (int i = 0; i < V; i++) {
            int u = minKey(key, visited);
            visited[u] = true;
            if (parent[u] != -1)
                System.out.println("Edge Added: " + locations[parent[u]]
                    + " --> " + locations[u] + "   Cost: " + graph[u][parent[u]] + " Crores");
            for (int v = 0; v < V; v++)
                if (graph[u][v] != 0 && !visited[v] && graph[u][v] < key[v]) {
                    key[v] = graph[u][v]; parent[v] = u;
                }
        }

        int total = 0;
        System.out.println("\nMST Edges in Smart City Road Network:");
        System.out.println("----------------------------------------------");
        for (int i = 1; i < V; i++) {
            System.out.printf("%-15s -- %-15s : %d Crores%n",
                locations[parent[i]], locations[i], graph[i][parent[i]]);
            total += graph[i][parent[i]];
        }
        System.out.println("----------------------------------------------");
        System.out.println("Total Minimum Road Construction Cost : " + total + " Crores");
    }

    public static void main(String[] args) {
        int[][] graph = {
            {0, 4, 0, 0, 0, 2, 0},
            {4, 0, 8, 0, 0, 0, 3},
            {0, 8, 0, 7, 0, 0, 0},
            {0, 0, 7, 0, 9, 0, 0},
            {0, 0, 0, 9, 0,10, 6},
            {2, 0, 0, 0,10, 0, 5},
            {0, 3, 0, 0, 6, 5, 0}
        };

        System.out.println("Smart City Road Network - Prim Algorithm MST");
        System.out.println("Locations: City Hall(0), Hospital(1), School(2), Market(3),");
        System.out.println("Railway Stn(4), Park(5), Airport(6)");
        primMST(graph);
    }
}
