# Dynamic Programming 
The adjacent matrix showing direct distances (miles)  amongst A, B, C, D, E, F is given by:


    A     B     C     D     E      F
  A 0   NaN   NaN    19    23    19
  B 27     0    22    31   NaN   NaN
  C 49    22     0   NaN    21    46
  D 19   NaN   NaN     0    42    37
  E 23    21   NaN   NaN     0    60
  F 19   NaN    46    37   NaN     0



    '''
Task 3: Adjacency matrix of travel time (10%)
Draw the network graph expressed by the adjacency matrix of distances.
In rush hour, the travel time between two adjacent locations is calculated using the following
rule. The travel speed is: 5 miles per hour if the pairwise distance is less than 5 miles; 20 miles
per hour if the pairwise distance is between 5 and 10 miles; and 30 miles per hour when the
pairwise distance is higher than 10 miles.
Write code to convert the adjacency matrix of distances into an adjacency matrix of travel
times.


'''