/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dijkstra;

import java.util.Scanner;

/**
 *
 * @author Beca98
 */
public class Dijkstra {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        Scanner s = new Scanner(System.in);

        System.out.println("inserte numero de vertices: \n");
        int v = s.nextInt(); //vertices
        System.out.println("inserte el numero de aristas o arcos: \n");
        int e = s.nextInt(); //aristas 

        int adjacencyMatrix[][] = new int[v][v];

        for (int i = 0; i < e; i++) {

            System.out.println("ingerse vertice inicial: \n");
            int v1 = s.nextInt();
            System.out.println("ingrese vertice final: \n");
            int v2 = s.nextInt();
            System.out.println("ingrese el coste o peso: \n");
            int weight = s.nextInt();

            adjacencyMatrix[v1][v2] = weight;
            adjacencyMatrix[v2][v1] = weight;

        }

        dijkstra( adjacencyMatrix);

    }

    public static void dijkstra(int[][] adjacencyMatrix) {

        int v = adjacencyMatrix.length;
        boolean visited[] = new boolean[v];
        int distance[] = new int[v];
        
        distance[0] = 0;
        
        for(int i=1; i<v; i++){
            distance[i] = Integer.MAX_VALUE;
        }
        
        for(int i=0; i<v-1; i++){
            //Find Vertex with min distance 
            int minVertex = findMinVertex(distance,visited);
            visited[minVertex] = true;
            //Explore neighbors 
            for(int j=0 ; j<v; j++){
                if(adjacencyMatrix[minVertex][j] != 0 && !visited[j] && distance[minVertex] != Integer.MAX_VALUE){
                    int newDist = distance[minVertex]+adjacencyMatrix[minVertex][j];
                    if(newDist<distance[j]){
                        distance[j] = newDist;
                    }
                }
            }
        }
        
        //Print
        
        for(int i=0 ; i<v; i++){
            System.out.println(i + " " + distance[i]);
        }
              
    }
    
    public static int findMinVertex(int[] distance, boolean visited[]){
        
        int minVertex = -1;
        
        for(int i=0; i<distance.length; i++){
            if(!visited[i] && (minVertex == -1 || distance[i]<distance[minVertex])){
                minVertex = i;
            }
        }
        return minVertex;
    }
    

}
