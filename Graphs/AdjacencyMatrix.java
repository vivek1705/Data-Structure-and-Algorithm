public class AdjacencyMatrix {
    
    // print function
    public static void printGraph(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            System.out.print( i + ": ");
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int V = 4;  // number of vertices

        // create a 2D matrix of size V x V
        int[][] adjMat = new int[V][V];

        // add edges (Unweighted Graph)
        adjMat[0][1] = 1;
        adjMat[0][2] = 1;
        adjMat[1][2] = 1;
        adjMat[2][0] = 1;
        adjMat[1][3] = 1;
        adjMat[2][3] = 1;

        // print the graph
        System.out.println("Unweighted Adjacency Matrix:");
        printGraph(adjMat);

        // Weighted Graph - store weights instead of 1
        int[][] weightedMat = new int[V][V];
        weightedMat[0][1] = 4;
        weightedMat[0][2] = 3;
        weightedMat[1][2] = 2;
        weightedMat[2][3] = 6;

        System.out.println("\nWeighted Adjacency Matrix:");
        printGraph(weightedMat);
    }
}


/*
Graph Structure:
  0
 / \
1---2
 \ /
  3

 */
