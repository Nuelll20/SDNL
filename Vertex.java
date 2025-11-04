/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nuel
 */
public class Vertex {
    char label;
    boolean flagVisited;
    
    public Vertex(char label){
        this.label = label;
    }
    
    public void setLabel(char label){
        this.label = label;
    }
    public char getLabel(){
        return label;
    }
}
