/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Logic;

import Model.AplicarDescuento;
import Model.Pago;
import Model.Paypal;
import Model.TarjetaCredito;
import Model.TarjetaDebito;
import java.util.ArrayList;
import java.util.List;

public class PagosManager {
    
    private final List<Pago> listaPagos;
    private final TarjetaCreditoService tcService;
    private final TarjetaDebitoService tdService;
    private final PayPalService ppService;

    public PagosManager() {
        this.listaPagos = new ArrayList<>();
        this.tcService = new TarjetaCreditoService();
        this.tdService = new TarjetaDebitoService();
        this.ppService = new PayPalService();
    }

    public void agregarPago(Pago pago) {
        this.listaPagos.add(pago);
    }
    
    public String ejecutarDemoPagos() {
        TarjetaCredito cred = tcService.crearPagoTC(1000.0, 2.0); 
        agregarPago(cred);
        
        Paypal pay = ppService.crearPagoPaypal(1000.0, 8.0);
        agregarPago(pay);
        
        TarjetaDebito deb = tdService.crearPagoTD(1000.0, 4.0);
        agregarPago(deb);

        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("  DEMOSTRACIÓN DE PAGOS (USANDO SERVICES)  \n");
        sb.append("=========================================\n");

        sb.append(procesarYReportarPago(cred, "Tarjeta de Crédito", 10.0));
        
        sb.append(procesarYReportarPago(pay, "PayPal", 10.0)); 
        
        sb.append(procesarYReportarPago(deb, "Tarjeta de Débito", 15.0)); 

        return sb.toString();
    }
    
    private String procesarYReportarPago(Pago pago, String tipo, double descuento) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("\n💳 [").append(tipo).append("] (Monto Base: ").append(String.format("%.2f €", pago.getMontoBase())).append(")\n");
        
        if (pago instanceof AplicarDescuento) {
            ((AplicarDescuento) pago).aplicarDescuento(descuento);
            sb.append(String.format("   1. aplicarDescuento(%.1f%%): Monto -> %.2f €%n", descuento, pago.getMontoFinal()));
        }

        pago.calcularMontoFinal();
        sb.append(String.format("   2. calcularMontoFinal(): Monto Final -> %.2f €%n", pago.getMontoFinal()));
        
        return sb.toString();
    }
}