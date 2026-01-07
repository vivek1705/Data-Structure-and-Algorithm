public class IncidenceMatrix {

    // print function
    public static void printMatrix(int[][] mat) {
        for (int i = 0; i < mat.length; i++) {
            System.out.print( i + ": ");
            for (int j = 0; j < mat[i].length; j++) {
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    

    public static void main(String[] args) {
        int V = 4; // number of vertices
        int E = 3; // number of edges

        // create incidence matrix of size V x E
        int[][] incMatrix = new int[V][E];

        // edge 0: 0 -- 1 (undirected)
        incMatrix[0][0] = 1;
        incMatrix[1][0] = 1;

        // edge 1: 1 -- 2
        incMatrix[1][1] = 1;
        incMatrix[2][1] = 1;

        // edge 2: 2 -- 3
        incMatrix[2][2] = 1;
        incMatrix[3][2] = 1;

        System.out.println("Undirected Incidence Matrix:");
        printMatrix(incMatrix);

        // Directed Graph Example
        int[][] dirIncMatrix = new int[V][E];

        // edge 0: 0 -> 1
        dirIncMatrix[0][0] = 1;
        dirIncMatrix[1][0] = -1;

        // edge 1: 1 -> 2
        dirIncMatrix[1][1] = 1;
        dirIncMatrix[2][1] = -1;

        // edge 2: 2 -> 3
        dirIncMatrix[2][2] = 1;
        dirIncMatrix[3][2] = -1;

        System.out.println("\nDirected Incidence Matrix:");
        printMatrix(dirIncMatrix);
    }
}


/*
 Graph Structure (Directed):
     0 → 1
     ↓    ↓
     2 → 3 → 4

 */
