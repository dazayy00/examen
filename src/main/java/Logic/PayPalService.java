/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import Model.Paypal;

/**
 *
 * @author johan
 */
public class PayPalService {
    public Paypal crearPagoPaypal(double montoBase, double tarifaFija) {
        return new Paypal(montoBase, tarifaFija);
    }
}
