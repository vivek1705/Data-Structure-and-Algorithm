
import java.util.ArrayList;

public class Graph {

    // class which creates edge of graph
    static class Edge {
        int src;
        int dest;

        // constructor
        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // createGraph function to create graph with edges
    public static void createGraph(ArrayList<Edge> graph[]) {

        // initialize the graph with empty lists for each vertex
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        // add edges to the graph
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(0, 1));
        graph[1].add(new Edge(1, 4));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));
        graph[2].add(new Edge(2, 5));

        graph[3].add(new Edge(3, 1));

        graph[4].add(new Edge(4, 1));
        graph[4].add(new Edge(4, 2));
        graph[4].add(new Edge(4, 6));

        graph[5].add(new Edge(5, 2));
        graph[5].add(new Edge(5, 6));

        graph[6].add(new Edge(6, 4));
        graph[6].add(new Edge(6, 5));

    }

    // printGraph function
    public static void printGraph(ArrayList<Edge> graph[]) {
        // iterate over each vertex in the graph
        for (int i = 0; i < graph.length; i++) {
            System.out.print("Vertex " + i + ": ");

            // print the neighbors of each vertex
            for (Edge e : graph[i])
                System.out.print(e.dest + " ");
            System.out.println(" ");

        }
    }

    // to print specific vertex neighbours
    // public static void printGraph(ArrayList<Edge> graph[], int vertex){
    // System.out.println("Neighbours of Vertex " + vertex + ": ");
    // for (Edge e : graph[vertex])
    // System.out.println(e.dest + " ");
    // }

    public static void main(String[] args) {

        // create graph with 4 vertices
        int v = 7;

        // arraylist of Edge which name as Graph
        ArrayList<Edge> graph[] = new ArrayList[v];

        // call the functions
        createGraph(graph);
        printGraph(graph);
    }
}

/*
 * Graph Structure:
      0
     / \
    1   2
    / \ / \
    3  4   5
        \ /
         6
  
 */