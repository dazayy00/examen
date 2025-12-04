/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GUI;

import Logic.PagosManager;

/**
 *
 * @author johan
 */

public class TechMarket {

    public static void main(String[] args) {
        
        PagosManager manager = new PagosManager();
        
        String reporteFinal = manager.ejecutarDemoPagos();
        
        System.out.println(reporteFinal);
    }
}
