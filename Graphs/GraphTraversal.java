import java.util.*;

public class GraphTraversal {
    // Edge class to represent a connection from src to dest with weight
    static class Edge {
        int src;
        int dest;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // Function to create the graph
    static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // Add undirected edges
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 1));
    }

    // BFS Traversal (Level-order traversal using Queue)
    public static void bfs(ArrayList<Edge>[] graph, int V) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        System.out.print("BFS Traversal: ");
        q.add(0); // start from vertex 0

        while (!q.isEmpty()) {
            int curr = q.remove();

            if (!visited[curr]) {
                System.out.print(curr + " ");
                visited[curr] = true;

                // visit all unvisited neighbors
                for (Edge e : graph[curr]) {
                    q.add(e.dest);
                }
            }
        }
        System.out.println();
    }

    // DFS Traversal (Recursive)
    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] visited) {
        System.out.print(curr + " ");
        visited[curr] = true;

        // recursively visit unvisited neighbors
        for (Edge e : graph[curr]) {
            if (!visited[e.dest]) {
                dfs(graph, e.dest, visited);
            }
        }
    }

    public static void main(String[] args) {

        int V = 7; // number of vertices
        ArrayList<Edge>[] graph = new ArrayList[V];
        createGraph(graph);

        // call BFS function
        bfs(graph, V); 

        // Prepare visited array for DFS
        boolean[] visited = new boolean[V];
        System.out.print("DFS Traversal: ");
        dfs(graph, 0, visited); // Call DFS from vertex 0
        System.out.println();
    }
}


/*
     Graph Structure:
             1 --- 3
            / |    |\
           0  |    | 5 -- 6
            \ |    | /
             2 ---- 4
*/