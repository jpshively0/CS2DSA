public class Main{
  public static void main(String[] args){
   // initial 2D distance array given by matlab with my student number
   double[][] distance = {{0, Double.NaN, Double.NaN, 19, 23, 19},
                               {27, 0, 22, 31, Double.NaN, Double.NaN},
                               {49, 22, 0, 19, 21, 46},
                               {19, Double.NaN, Double.NaN, 0, 42, 37},
                               {23, 21, Double.NaN, Double.NaN, 0, 60},
                               {19, Double.NaN, 46, 37, Double.NaN, 0}};
        
//method call of task 3(convert to travel time 2d array)
double [][] timeMatrix = Task3.travelTime(distance);


Node.dijkstra(distance, 0);
Node.dijkstra(timeMatrix, 0);


  }
}
