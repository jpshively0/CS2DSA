import java.util.Arrays;

public class Task3{
    public static double[][] travelTime(double[][] distance){
     double[][] time = new double[distance.length][distance[0].length];

    double speed;
    double timeTravel;

    int len = distance.length;

//convert to another adjacency matrix of travel times using the given table and rules

    for(int i = 0; i<len; i++){
        for(int j = 0; j<len; j++){
            double distances = distance[i][j];

            if(Double.isNaN(distances)){
                time[i][j] = Double.NaN;
                continue;
            }



            if(distances < 5){
                speed = 5;
            }
            else if(distances < 10 && distances > 5){
                speed = 20;
            }   
            else{
                speed= 30;
            }


            timeTravel = distances / speed;
            time[i][j] = timeTravel;
            }


        }
    return time;
/*
  // Print the time matrix
        for (int i = 0; i < time.length; i++) {
            System.out.println(Arrays.toString(time[i]));
        }
      
*/
    }


      /*  double[][] distance = {{0, Double.NaN, Double.NaN, 19, 23, 19},
                               {27, 0, 22, 31, Double.NaN, Double.NaN}, 
}                               {49, 22, 0, 19, 21, 46},
                               {19, Double.NaN, Double.NaN, 0, 42, 37},
                               {23, 21, Double.NaN, Double.NaN, 0, 60},
                               {19, Double.NaN, 46, 37, Double.NaN, 0}};
*/
   

}
