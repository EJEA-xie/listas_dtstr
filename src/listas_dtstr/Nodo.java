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
    
    public Nodo(){
        this.next = null;
    }
    public void Add(Nodo q){
       this.next = q;
    }
    public void Insert(Object data){
        this.data = data;
    }
    public Object getData(){
        return this.data;
    }
}
