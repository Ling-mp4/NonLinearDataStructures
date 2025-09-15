package assignment;

import java.util.LinkedList;

public class GraphAdjMatrix extends AbstractGraph {
    private final double[][] adjMatrix;

    public GraphAdjMatrix(int noOfVertices, boolean directed) {
        super(noOfVertices, directed);
        // TODO: Task 1-A
        adjMatrix = new double[noOfVertices][noOfVertices];                                                             //Create the adjacency matrix with a 2D array

        for (int i = 0; i < noOfVertices; i++) {                                                                        //2 For loops to assign every combination to
            for (int j = 0; j < noOfVertices; j++) {                                                                    // double.NaN, meaning there is no edges between
                adjMatrix[i][j] = Double.NaN;                                                                           // any vertices.
            }
        }
    }

    public void addEdge(int source, int destination, double weight) {
        // TODO: Task 1-B
        if (source < 0 || source >= noOfVertices || destination < 0 || destination >= noOfVertices) {                   // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, error is thrown.
        }

        adjMatrix[source][destination] = weight;                                                                        //Take the int of 2 vertices and creates an edge with
                                                                                                                        //the weight, given from the parameter
        if (!directed){                                                                                                 //If the matrix is not a directed graph, add the weight
            adjMatrix[destination][source] = weight;                                                                    //to both directions indicating that the edges go both ways
        }                                                                                                               // (Undirected graph)
    }

    public void removeEdge(int source, int destination) {
        // TODO: Task 1-C
        if (source < 0 || source >= noOfVertices || destination < 0 || destination >= noOfVertices) {                   // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }

        adjMatrix[source][destination] = Double.NaN;                                                                    //Take the int of 2 vertices and remove the edge by
                                                                                                                        //assigning the weight to Double.NaN
        if(!directed) {                                                                                                 //If the graph is not a directed graph, remove the
            adjMatrix[destination][source] = Double.NaN;                                                                //weight of the opposite edge
        }
    }

    public double getWeight(int source, int destination) {
        // TODO: Task 1-D
        if (source < 0 || source >= noOfVertices || destination < 0 || destination >= noOfVertices) {                   // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }

        return adjMatrix[source][destination];                                                                          //Return the weight of the edge
    }

    public int[] getNeighbours(int vertex) {
        // TODO: Task 1-E
        if (vertex < 0 || vertex >= noOfVertices) {                                                                     // Validation, if the vertex is less than 0 or greater than the
            throw new IllegalArgumentException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }

        int neighbourCounter = 0;                                                                                       //Create int counter for amount of neighbours present
        for (int i = 0; i < noOfVertices; i++) {                                                                        //For loop which increases the counter for each
            if (!Double.isNaN(adjMatrix[vertex][i])) {                                                                  //neighbour present
                neighbourCounter++;
            }
        }

        int[] neighbour = new int[neighbourCounter];                                                                    //Creates an int array with the necessary amount of
        int index = 0;                                                                                                  //capacity. Create a new int index which points to the
        for (int i = 0; i < noOfVertices; i++) {                                                                        //Next position in the neighbour array. For loop which
            if (!Double.isNaN(adjMatrix[vertex][i])) {                                                                  //adds the neighbours to the array.
                neighbour[index++] = i;
            }
        }

        return neighbour;                                                                                               //Return the array of neighbours
    }

    public int getDegree(int vertex) {
        // TODO: Task 1-F
        if (vertex < 0 || vertex >= noOfVertices) {                                                                     // Validation, if the vertex is less than 0 or greater than the
            throw new IllegalArgumentException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }

        int counter = 0;

        for (int i = 0; i < noOfVertices; i++) {                                                                        // For loop which cycles through all vertices
            if (!Double.isNaN(adjMatrix[vertex][i])) {                                                                  // Counts the amount of edges that exist on that vertex
                counter++;
            }
        }
        if (!directed) {                                                                                                // Does the same but if the graph is undirected
            for (int i = 0; i < noOfVertices; i++) {
                if (!Double.isNaN(adjMatrix[i][vertex])) {
                    counter++;
                }
            }
        }
        return counter;
    }

    public boolean isPath(int[] nodes) {
        // TODO: Task 1-G
        if (nodes == null || nodes.length < 2) {                                                                        // Validation if there are no nodes passed through or
            throw new IllegalArgumentException("Path must contain at least two nodes.");                                // if there is less than 2 nodes.
        }

        for (int i = 0; i < nodes.length - 1; i++ ) {                                                                   // For loop which cycles through all the nodes in the array
            int source = nodes[i];                                                                                      // Variables to assign the 2 nodes we want to check if there is a path
            int destination = nodes[i+1];

            if (Double.isNaN((adjMatrix[source][destination]))) {                                                       // If there is no path, exit the function because
                return false;                                                                                           // there isn't a full path till the end
            }
        }
        return true;

    }

    public int getNoOfEdges() {
        // TODO: Task 1-H
        int counter = 0;                                                                                                // Counter for the number of edges found

        for (int i = 0; i < noOfVertices; i++) {                                                                        // 2 for loops which cycle through all the combinations
            for (int j = 0; j < noOfVertices; j++) {                                                                    // of the 2d matrix
                if (!Double.isNaN(adjMatrix[i][j])) {                                                                   // Count the amount of edges that exist
                    counter++;
                }
            }
        }
        if (!directed) {                                                                                                // If it's an undirected graph, all edges have been counted twice
            counter /= 2;                                                                                               // So divide by 2
        }
        return counter;                                                                                                 // Return the amount of edges counted
    }
}
