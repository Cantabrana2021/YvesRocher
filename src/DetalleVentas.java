/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class DetalleVentas {
    int idDetalle;
    int idVenta;
    int CodigoProducto;
    double PrecioVenta;
    double descuento;

    public DetalleVentas(int idDetalle, int idVenta, int CodigoProducto, double PrecioVenta, double descuento) {
        this.idDetalle = idDetalle;
        this.idVenta = idVenta;
        this.CodigoProducto = CodigoProducto;
        this.PrecioVenta = PrecioVenta;
        this.descuento = descuento;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public int getCodigoProducto() {
        return CodigoProducto;
    }

    public double getPrecioVenta() {
        return PrecioVenta;
    }

    public double getDescuento() {
        return descuento;
    }
    
}
