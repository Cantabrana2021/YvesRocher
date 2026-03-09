/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Cliente {
 int idCliente;
 String Nombre;

 public Cliente(int c,String n){
     idCliente= c;
     this.Nombre=n;

 }
 public String[] toRenglon(){
        String[] vector =new String[2];
         vector[0] = "" + idCliente;
        vector[1] = "" + Nombre;
        return vector;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return Nombre;
    }
 
}
