/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenud4cd;

/**
 *
 * @author israelpl
 */
public class Factura {

    /**
     * @return the numeroFactura
     */
    public String getNumeroFactura() {
        return numeroFactura;
    }

    /**
     * @param numeroFactura the numeroFactura to set
     */
    public void setNumeroFactura(String numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    /**
     * @return the fecha
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the baseImponible
     */
    public double getBaseImponible() {
        return baseImponible;
    }

    /**
     * @param baseImponible the baseImponible to set
     */
    public void setBaseImponible(double baseImponible) {
        this.baseImponible = baseImponible;
    }

    /**
     * @return the totalConIVA
     */
    public double getTotalConIVA() {
        return totalConIVA;
    }

    /**
     * @param totalConIVA the totalConIVA to set
     */
    public void setTotalConIVA(double totalConIVA) {
        this.totalConIVA = totalConIVA;
    }
    private String numeroFactura;
    private String fecha;
    private double baseImponible;
    private double totalConIVA;
    
    public Factura(String numero, String fecha, double importe) {
        numeroFactura = numero;
        this.fecha = fecha;
        baseImponible = importe;
        totalConIVA = baseImponible * IVA; // IVA del 21%
    }
    private static final double IVA = 1.21;
    
    public void mostrarFactura() {
        System.out.println("Factura Nº: " + getNumeroFactura());
        System.out.println("Fecha: " + getFecha());
        System.out.println("Base Imponible: " + getBaseImponible() + " €");
        System.out.println("Total con IVA: " + getTotalConIVA() + " €");
    }
    
    public void actualizarBase(double nuevoImporte, String nuevafecha) {
        setBaseImponible(nuevoImporte);
        setTotalConIVA(getBaseImponible() * IVA);
        setFecha(fecha);
    }
    
    public double getIVA() {
        return getTotalConIVA() - getBaseImponible();
    }
    
    public void marcarPagada() {
        System.out.println("Factura " + getNumeroFactura() + " marcada como PAGADA");
        // Este método podría hacer más cosas en el futuro
    }
}
