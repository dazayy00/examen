/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author johan
 */
public abstract class Pago {
    protected double montoBase;
    protected double montoFinal;
    
    public Pago(double montoBase) {
        this.montoBase = montoBase;
        this.montoFinal = montoBase;
    }

    public double getMontoBase() {
        return montoBase;
    }

    public void setMontoBase(double montoBase) {
        this.montoBase = montoBase;
    }
    
    public double getMontoFinal(){
        return montoFinal;
    }
    
    public abstract void calcularMontoFinal();
}
