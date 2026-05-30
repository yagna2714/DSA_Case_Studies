
import java.util.*;

public class SmartCityDijkstra {

    static int V = 7;

    static String[] locations = {"City Hall", "Hospital", "School",
                    "Market", "Railway Stn", "Park", "Airport"};

    static int minDist(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIdx = -1;
        for (int v = 0; v < V; v++)
            if (!visited[v] && dist[v] < min) { min = dist[v]; minIdx = v; }
        return minIdx;
    }

    static void dijkstra(int[][] graph, int src) {
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        System.out.println("Finding Shortest Paths from " + locations[src] + "...\n");

        for (int i = 0; i < V - 1; i++) {
            int u = minDist(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++)
                if (!visited[v] && graph[u][v] != 0 &&
                    dist[u] != Integer.MAX_VALUE &&
                    dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
        }

        System.out.println("Shortest Travel Times from " + locations[src] + ":");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < V; i++)
            System.out.printf("%-15s : %d mins%n", locations[i], dist[i]);
      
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

        System.out.println("Smart City Traffic Navigation - Dijkstra's Algorithm");
        System.out.println("Locations: City Hall(0), Hospital(1), School(2), Market(3),");
        System.out.println("Railway Stn(4), Park(5), Airport(6)");
        System.out.println();
        dijkstra(graph, 0);
    }
}
