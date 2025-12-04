/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import Model.TarjetaCredito;

/**
 *
 * @author johan
 */
public class TarjetaCreditoService {
    public TarjetaCredito crearPagoTC(double montoBase, double comisionBanco) {
        return new TarjetaCredito(montoBase, comisionBanco);
    }
}
