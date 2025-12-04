/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import Model.TarjetaDebito;

/**
 *
 * @author johan
 */
public class TarjetaDebitoService {
    public TarjetaDebito crearPagoTD(double montoBase, double tarifaFija) {
        return new TarjetaDebito(montoBase, tarifaFija);
    }
}
