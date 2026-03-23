/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenud4cd;

/**
 *
 * @author israelpl
 */
public class TestFactura {
    public static void main(String[] args) {
        Factura f1 = new Factura("F-2024-001", "15/03/2024", 1000.0);
        f1.mostrarFactura();
        
        System.out.println("IVA de la factura: " + f1.getIVA() + " €");
        
        f1.actualizarBase(1200.0, null);
        System.out.println("Después de actualizar:");
        f1.mostrarFactura();
        
        f1.marcarPagada();
    }
}