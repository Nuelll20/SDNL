/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nuel
 */
public class Graph {
    public final int MAX_VERTEX = 10;
    private int [] [] adjacencyMatrix;
    private Vertex []vertexList;
    private int countVertex;
    
    public Graph(){
        adjacencyMatrix = new int [MAX_VERTEX] [MAX_VERTEX];
        vertexList = new Vertex[MAX_VERTEX];
        countVertex = 0;
        
        //inisialisasi matrix 0 tanpa edge
        for(int i = 0; i < MAX_VERTEX; i++){
            for(int j = 0; j < MAX_VERTEX; j++){
                if(i == j){
                    adjacencyMatrix [i][j]= 0;
                }else{
                    adjacencyMatrix [i][j]= -1; 
                }
            }
        }
    }
    public void addVertex(char node){
        if(countVertex < MAX_VERTEX){
            vertexList [countVertex++] = new Vertex(node);
        }
    }
    
    public int indexVertex(char label){
        for (int i = 0; i < vertexList.length; i++) {
            if(vertexList[i] != null){
                if(vertexList[i].getLabel() == label){
                 return i;   
                }
            }
        }return -1;
    }
    

    
    public void addEdge(int mulai, int tujuan, int bobot){
        adjacencyMatrix [mulai][tujuan] = bobot;
        adjacencyMatrix [tujuan][mulai] = bobot;
    }
    
    public void addEdge(char mulai, char tujuan, int bobot){
        addEdge(indexVertex(mulai), indexVertex(tujuan), bobot);
    }
    
    public void printAdjacencyMatrix(){
        System.out.print("    ");
        for (int i = 0; i < countVertex; i++) {
            System.out.printf("%4s", vertexList[i].label);
        }
        System.out.println();

        for (int i = 0; i < countVertex; i++) {
            System.out.printf("%3s ", vertexList[i].label);
            for (int j = 0; j < countVertex; j++) {
                System.out.printf("%4d", adjacencyMatrix[i][j]);
            }
            System.out.println();
        }
    }
}
