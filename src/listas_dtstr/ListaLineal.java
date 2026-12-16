/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listas_dtstr;

/**
 *
 * @author xie
 */
public class ListaLineal {
    private Nodo stpoint;
    
    public ListaLineal(){
        this.stpoint = null;
    }
    
    public ListaLineal(Nodo p){
        this.stpoint = p;
    }
    
    public ListaLineal(Object data){
        this(new Nodo(data));
    }
    
    public void addFirst(Object data){
        if ( this.stpoint == null ){
            this.stpoint = new Nodo(data);
        }else{
            Nodo newN = new Nodo(data);
            newN.Link(this.stpoint);
            this.stpoint = newN;
        }
    }
    
    public void addLast(Object data){
        if (this.stpoint == null){
            this.stpoint = new Nodo(data);
        }else{
            Nodo temp = this.stpoint;
            while ( temp.Next() != null ){
                temp = temp.Next();
            }
            temp.Link( new Nodo(data) );
        }
    }
    
    public int getAmount(){
        int amount = 1;
        Nodo temp = this.stpoint;
        if ( temp == null ) {
            return 0;
        }
        while ( temp.Next() != null ){
            amount += 1;
            temp = temp.Next();
        }
        return amount;
    }
    
    public Nodo delFirst(){
        if ( this.stpoint == null ){
            return null;
        }
        Nodo temp = this.stpoint;
        this.stpoint = this.stpoint.Next();
        return temp;
    }
    
    public void addNode(Object data){
        addNode( new Nodo(data) );
    }
    
    public void addNode(Nodo p, int pos){
        if ( this.stpoint == null ){
            this.stpoint = p;
            return;
        }
        Nodo temp = this.stpoint;
        
        if ( pos < 1 || pos > getAmount() ) {
            return;
        }
        for (int i = 1; i <= pos; i++) {
            
        }
        
    }
    
    public Nodo stpoint(){
        return this.stpoint;
    }
}
