# Week 7


## Linked Lists

- Linked lists are used in many ways e.g dynmaic memory
- Main usage is to implement queues and stacks
- Example:
    - [3,5,6,7] 
- Non empty linked lists are represented by two cells.
- The first cell contains a pointer to a list element and the second cell 
contains a pointer to either the empty list or another two cell. 

![alt text](./images/image.png)

## Queue and stack
- In computer science, data structure is needed to organize data efficently
- A priority queue is an abstract data type
- Each element has a priority associated with it.
    - e.g in software systems, e.g requests at a web server 
- This is important to obtain an ==efficent algorithim design==,
especially for solving complex problems over graph.

- Queue and stack are used for implementing priority queue
-==The queue in CS is a lot like real life queues like at the bank==

## Queue
- A linear data structure that stores items in a First In First Out (FIFO)
- Add and remove operations
    - Add is called enqueue, at the tail
    - Remove is called dequeue, at the head
- Applications
    - serving incoming requests in stores
    - reservation services
    - operating systems for scheduling processes and disks
    - search algorithim
![alt text](./images/image2.png)

### Example
![alt text](./images/example12.png)
- Showcases the FIFO, 1 is first to be removed
    - left of the q is removal, right is where adding happens
    - **dequeue()** removes the frontal element
    - **enqueue()** adds a new element to the back
        - enqueue(8) adds a new element to the back of the queue 


## Stack
- A stack is a linear DS that stores in a Last In First Out (LIFO)
- Add and remove operations
    - Add is called push, at the top
    - Remove is called pop, at the top
![alt text](./images/image3.png)
- Has applications                    
    - Evaluation of expression
    - Backtracking
    - Memory management

### Example
![alt text](./images/example2.png)
- **pop()** Removes first element (2)
- **push()** adds to front of list

## Traversal Techniques for Tree and Graphs
- Trees and graphs are models on which algorithmic solutions for many problems are constructed
- Traversal: All nodes of a tree/graph are examined or evaluated
    - e.g. Locate all the neighbours of a vertex V in a graph
- Binary Tree Traversal
    - Inorder,
    - Postorder, 
    - Preorder
- Trees are a special case of a graph
- General Tree has many children at each node

- Graph traversal is a generalizaiton of tree traversal except we have to keep track of the visited vertices
    - Different from search: only a subset of nodes are examined
- Graph traversal techniques
    - Depth-first search (DFS)
    - Breadth-first search (BFS)
- Applications: Strongly connected components, topoligcal, sorting, critical path analysis
- They prove the basis of most simple, efficent graph, algorithims

## Depth first search (DFS)
- An algorithim for traversing or searching tree or graph data structures
- Starts at the root node
- Can select some abritary node as the root node in the case of a graph
    - Explores as far as possible on each branch before backtracking, after branch is explored
- Expressed as recursion
- Can be implemented using a stack

### Example
Algorithm DFS(v: vertex; G:Graph)​

   Visited[v] = 1;​

   for all vertices w adjacent to v { ​

        if(Visited[w] = 0)​

       DFS(w; G); ​

}​

- Algorithim conducts a depth first search of G;
- Starting with vertex V
- a vertex *i* if visisted is marked by setting visited[i] = 1;
- initally all visited[i] = 0;

![alt text](./images/example3.png)

### Breadth first search (BFS)
- Start at vertx *v* - mark as reached
- vertex *v* as yet is unexplored
- When all the verticies adjacent to it (connected by an edge) have been visited,
v has been explored
- Collect all the unvisited nodes next to to *v* and add them to a list
- Take a node from list and repeat 
- When there is none left in the list all have been explored
- This yeilds the set of nodes reachable from the start with vertex *v*

Algorithm BFS(v: vertex; G:Graph) {​

visited[v] = 1;​

u=v;​

MakeEmpty(Q);​

Insert(Q; v);​

while(Not IsEmpty(Q)) {​

    for all vertices w adjacent to u{​

    if(Visited[w] == 0){​

     Insert(Q; w);visited[w] = 1;}​

      }​

    if(Not IsEmpty(Q)) u=Delete(Q);​

    }​

 } ​

 - Algorithim conducts a breadth first search of G
    - Starting with vertex *v*
- initially all visited [i] = 0;
- A vertex if visited is marked by setting visited[i] = 1
- Create a queue Q from current vertex u
- Insert all unvisisted adjacent verticies into Q
- Delete u from Q, which becomes current vertice
- Repeat above until q is empty



## Difference between DFS and BFS
- Breadth first vs. Depth first
    - BFS: A node is fully explored before the next can begin
    - DFS: Exploration is suspended as soon as a new node is reached
- Both are of O(*n*) complexity 
    - So when to use?
        - BFS is better at finding the shortest path to a node
        - DFS is better at answering connectivity queries 


## Applications
- Web spiders
    - Use a web graph
        - a web page is a node
        - A edge between two nodes if a link points to another web page
    - Either DFS or BFS can be used to crawl the web