/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Compra {
 int NoCompra;
 int NoCliente;
 int idAsesorC;
 int CodigoProductoC;
 int Cantidad;
 double PrecioTotal;
 
 public Compra(int n, int nc, int i, int c, int ca, double p){
     NoCompra= n;
     NoCliente = nc;
     idAsesorC= i;
     CodigoProductoC = c;
     Cantidad = ca;
     PrecioTotal = p;
 }
 public String[] toRenglon(){
        String[] vector =new String[6];
        vector[0]=""+NoCompra;
        vector[1]=""+NoCliente;
        vector[2]=""+idAsesorC;
        vector[3]=""+CodigoProductoC;
        vector[4]=""+Cantidad;
        vector[5]=""+PrecioTotal;
        return vector;
    }
}