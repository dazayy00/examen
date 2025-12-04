/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author johan
 */
public class TarjetaCredito extends Pago implements AplicarDescuento{
    private double comisionBanco;

    public TarjetaCredito(double montoBase, double comisionBanco) {
        super(montoBase);
        this.comisionBanco = comisionBanco;
    }

    public double getComisionBanco() {
        return comisionBanco;
    }

    public void setComisionBanco(double comisionBanco) {
        this.comisionBanco = comisionBanco;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double descuento = this.montoFinal * (porcentaje / 100.0);
        this.montoFinal -= descuento;
        return this.montoFinal;
    }
    
    @Override
    public void calcularMontoFinal() {
        this.montoFinal += this.comisionBanco;
    }

}
