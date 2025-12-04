/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author johan
 */
public class TarjetaDebito extends Pago implements AplicarDescuento{
    private double tarifaFija;

    public TarjetaDebito(double montoBase, double tarifaFija) {
        super(montoBase);
        this.tarifaFija = tarifaFija;
    }

    public double getTarifaFija() {
        return tarifaFija;
    }

    public void setTarifaFija(double tarifaFija) {
        this.tarifaFija = tarifaFija;
    }
    
    @Override
    public double aplicarDescuento(double porcentaje) {
        double descuento = this.montoFinal * (porcentaje / 100.0);
        this.montoFinal -= descuento;
        return this.montoFinal;
    }
    
    @Override
    public void calcularMontoFinal() {
        this.montoFinal += this.tarifaFija;
    }

}
