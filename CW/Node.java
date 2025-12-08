public class Node{
  
public static void dijkstra(double[][] distance, int source) {
    int count = distance.length;
    boolean[] visitedVertex = new boolean[count];
    double[] dist = new double[count];
    for (int i = 0; i < count; i++) {
      visitedVertex[i] = false;
      dist[i] = Integer.MAX_VALUE;
    }

    // Distance of self loop is zero
    dist[source] = 0;
    for (int i = 0; i < count; i++) {

      // Update the distance between neighbouring vertex and source vertex
      int u = findMinDistance(dist, visitedVertex);
      visitedVertex[u] = true;

      // Update all the neighbouring vertex distances
      for (int v = 0; v < count; v++) {
if (!visitedVertex[v] && !Double.isNaN(distance[u][v]) && dist[u] + distance[u][v] < dist[v]){

          dist[v] = dist[u] + distance[u][v];
        }
      }
    }
    for (int i = 0; i < dist.length; i++) {
System.out.println("Distance from " + (char)('A' + source) +  " to " + (char)('A' + i) + " is " + dist[i]);
    }

  }

  // Finding the minimum distance
  private static int findMinDistance(double[] dist, boolean[] visitedVertex) {
    double minDistance = Double.MAX_VALUE;
    int minDistanceVertex = -1;
    for (int i = 0; i < dist.length; i++) {
      if (!visitedVertex[i] && dist[i] < minDistance) {
        minDistance = dist[i];
        minDistanceVertex = i;
      }
    }
    return minDistanceVertex;
  }







}
