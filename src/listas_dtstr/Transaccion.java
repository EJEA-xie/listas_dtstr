/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package listas_dtstr;


/**
 *
 * @author xie
 */
public class Transaccion {
    private String account;
    private String date;
    private char transType;
    private double amount;
    
    public Transaccion (String acc, String date, char type, double amount){
        this.account = acc;
        this.date = date;
        this.transType = type;
        this.amount = amount;
    }
    
    public String Print(){
        return "[Acc: " + this.account +", Date: " + this.date + " Type: " +
                this.transType + " Amount: " + this.amount + "]";
    }
    
    public String getAcc(){
        return this.account;
    }
    
    public String getDate(){
        return this.date;
    }
    
    public char getType(){
        return this.transType;
    }
    
    public double getAmount(){
        return this.amount;
    }
}
