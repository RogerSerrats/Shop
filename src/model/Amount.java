/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author rugi2
 */
public class Amount {
    private double value;
    private String Currency= "euros";  

    public double getValue() {
        return value;
    }

    public String getCurrency() {
        return Currency;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public void setCurrency(String Currency) {
        this.Currency = Currency;
    }

public Amount(double value){
   this.value = value;
    
}
}
