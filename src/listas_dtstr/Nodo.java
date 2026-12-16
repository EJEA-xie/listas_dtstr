/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listas_dtstr;

/**
 *
 * @author xie
 */
public class Nodo {
    private Object data;
    private Nodo next;
    
    public Nodo(Object data){
        this.data = data;
        this.next = null;
    }
    public void InsertData(Object data){
        this.data = data;
    }
    public Object getData(){
        return this.data;
    }
    public void Link(Nodo next){
        this.next = next;
    }
    public void Drop(){
        this.next = null;
    }
    
    public Nodo Next(){
        return this.next;
    }
}
