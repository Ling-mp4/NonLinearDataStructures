package assignment;

import java.util.LinkedList;

public class GraphAdjList extends AbstractGraph {
    private record Edge(int destination, double weight) {}
    private final LinkedList<Edge>[] neighbours;

    public GraphAdjList(int noOfVertices, boolean directed) {
        super(noOfVertices, directed);
        // TODO: Task 2-A
        neighbours = new LinkedList[noOfVertices];                                                                      // Create a new Linked list to store all the vertices in

        for (int i = 0; i < noOfVertices; i++) {
            neighbours[i] = new LinkedList<>();                                                                         // Assign new linked lists to neighbours
        }                                                                                                               // To store the path they have
    }

    public void addEdge(int source, int destination, double weight) {
        // TODO: Task 2-B
        if (source < 0 || source >= noOfVertices || destination < 0 || destination >= noOfVertices) {                   // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, error is thrown.
        }

        neighbours[source].add(new Edge (destination, weight));                                                         // Find the given source and add a new edge with the
                                                                                                                        // destination and weight given
        if (!directed) {                                                                                                // If undirected, add the edge both ways
            neighbours[destination].add(new Edge (source, weight));
        }
    }

    public void removeEdge(int source, int destination) {
        // TODO: Task 2-C
        if (source < 0 || source >= noOfVertices || destination < 0 || destination >= noOfVertices) {                   // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, error is thrown.
        }
        neighbours[source].removeIf(edge -> edge.destination == destination);                                           // Find the given source and if the destination of that edge
                                                                                                                        // Match the destination we are trying to remove, it gets removed
        if (!directed) {                                                                                                // If undirected, remove from both ways
            neighbours[destination].removeIf(edge -> edge.destination == source);
        }
    }

    public double getWeight(int source, int destination) {
        // TODO: Task 2-D
        if (source < 0 || source >= noOfVertices || destination < 0 || destination >= noOfVertices) {                   // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }
        for (Edge edge : neighbours[source]) {                                                                          // Cycle through all sources
            if (edge.destination == destination) {                                                                      // and once the destination matches the one given
                return edge.weight;                                                                                     // return the weight of the edge
            }
        }
        return Double.NaN;                                                                                              // If not found, return Double.NaN
    }

    public int[] getNeighbours(int vertex) {
        // TODO: Task 2-E
        if (vertex < 0 || vertex >= noOfVertices) {                                                                                     // Validation, if the vertex is less than 0 or greater than the
            throw new IndexOutOfBoundsException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }

        int[] arr =  new int[neighbours[vertex].size()];                                                                // Create array to return once we find the neighbours
        int counter = 0;                                                                                                // Index to know where in the array to store the neighbours

        for (Edge edge : neighbours[vertex]) {                                                                          // Cycle through all the vertices
            arr[counter++] = edge.destination;                                                                          // Add the destinations into the array

        }
        return arr;                                                                                                     // Return the array
    }

    public int getDegree(int vertex) {
        // TODO: Task 2-F
        if (vertex < 0 || vertex >= noOfVertices) {                                                                     // Validation, if the vertex is less than 0 or greater than the
            throw new IllegalArgumentException("Invalid vertex index");                                                // amount of vertices, Error is displayed
        }

        return neighbours[vertex].size();
    }

    public boolean isPath(int[] nodes)
    {
        // TODO: Task 2-G
        if (nodes == null || nodes.length < 2) {                                                                        // Validation if there are no nodes passed through or
            throw new IllegalArgumentException("Path must contain at least two nodes.");                                // if there is less than 2 nodes.
        }
        for (int i = 0; i < nodes.length - 1; i++) {                                                                    // For loop which cycles through all the nodes in the array
            int source = nodes[i];                                                                                      // Variables to assign the 2 nodes we want to check if there is a path
            int destination = nodes[i+1];

            boolean bool = false;                                                                                       // Variable to check if the path exists
            for (Edge edge : neighbours[source]) {                                                                      // Cycles through the sources
                if (edge.destination == destination) {                                                                  // to find if any edge matches the destination
                    bool = true;                                                                                        // the path exists so break out of the loop
                    break;
                }
            }
            if (!bool) {                                                                                                // If the path doesn't exist, return false
                return false;
            }
        }
        return true;                                                                                                    // Else, return true
    }

    public int getNoOfEdges() {
        // TODO: Task 2-H
        int counter = 0;                                                                                                // Counts total edges

        for (int i = 0; i < noOfVertices; i++) {                                                                        // For loop which cycles through the number of vertices
            counter += neighbours[i].size();                                                                            // Counting the total edges of all the vertices together
        }

        if (!directed) {                                                                                                // If undirected, edges have been counted twice
            counter /= 2;                                                                                               // divide by 2 to get the correct number of edges for
        }                                                                                                               // and undirected graph

        return counter;                                                                                                 // return the total number of edges.
    }
}
