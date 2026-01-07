import java.util.ArrayList;

public class WeightedGraph {

    // class which creates edge of graph
    static class Edge {
        int src;
        int dest;
        int wt;

        // constructor
        public Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    // createGraph function to create graph with edges
    public static void createGraph(ArrayList<Edge> graph[]) {
       
        // initialize the graph with empty lists for each vertex
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<Edge>();
        }

        // add edges to the graph
        graph[0].add(new Edge(0, 2, 2));

        graph[1].add(new Edge(1, 2, 10));
        graph[1].add(new Edge(1, 3, 0));

        graph[2].add(new Edge(2, 0, 2));
        graph[2].add(new Edge(2, 1, 10));
        graph[2].add(new Edge(2, 3, -1));

        graph[3].add(new Edge(3, 1, 0));
        graph[3].add(new Edge(3, 2, -1));
    }

    // printGraph function
    public static void printGraph(ArrayList<Edge> graph[]){
        // iterate over each vertex in the graph
        for (int i = 0; i < graph.length; i++) {
            System.out.println("Vertex " + i + ": ");
            
            // print the neighbors of each vertex
            for (Edge e : graph[i])
                System.out.println(e.dest + " " + e.wt);
        }
    }

     // to print specific vertex neighbours
    // public static void printGraph(ArrayList<Edge> graph[], int vertex){
    //         System.out.println("Vertex " + vertex + ": ");
    //         for (Edge e : graph[vertex])
    //         System.out.println(e.dest + " ");
    // }
    

    public static void main(String[] args) {
        
        // create graph with 4 vertices
        int v = 4;

        // arraylist of Edge which name as Graph
        ArrayList<Edge> graph[] = new ArrayList[v];

        // call the functions 
        createGraph(graph);
        printGraph(graph);

    }    
}
