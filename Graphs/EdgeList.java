import java.util.*;

public class EdgeList {
    // class which creates an edge of the graph
    static class Edge {
        int src;
        int dest;
        int wt; // for weighted graph

        // constructor for unweighted
        public Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }

        // constructor for weighted
        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void main(String[] args) {
        // Unweighted Edge List
        List<Edge> unweightedEdges = new ArrayList<>();

        unweightedEdges.add(new Edge(0, 1));
        unweightedEdges.add(new Edge(1, 2));
        unweightedEdges.add(new Edge(2, 3));

        System.out.println("Unweighted Edge List:");
        for (Edge e : unweightedEdges) {
            System.out.println(e.src + " -> " + e.dest);
        }

        // Weighted Edge List
        List<Edge> weightedEdges = new ArrayList<>();

        weightedEdges.add(new Edge(0, 1, 4));
        weightedEdges.add(new Edge(1, 2, 7));
        weightedEdges.add(new Edge(2, 3, 5));

        System.out.println("\nWeighted Edge List:");
        for (Edge e : weightedEdges) {
            System.out.println(e.src + " -> " + e.dest + " (weight = " + e.wt + ")");
        }
    }
}


/*
Graph Structure:
     0
    / \
   1   2
  / \   \
 3   4 - 5

 */
