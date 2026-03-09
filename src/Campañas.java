/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Campañas {
 int NoCampañaC;
 String productosC;
 double descuentosC;
 int codigoProducto;
 
 public Campañas(int n, String p, double d, int c){
     NoCampañaC = n;
     productosC = p;
     descuentosC= d;
     codigoProducto = c;
 }
 public String[] toRenglon(){
        String[] vector =new String[4];
        vector[0]=""+NoCampañaC;
        vector[1]=""+productosC;
        vector[2]=""+descuentosC;
        vector[3]=""+codigoProducto;
        return vector;
    }
}