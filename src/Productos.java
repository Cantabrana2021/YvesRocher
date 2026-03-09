/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Productos{
 int Codigo;
 String Descripcion;
 double PrecioBase;

 
 public Productos(int c, String n, double d){
     Codigo= c;
     Descripcion = n;
     PrecioBase=d;
 }
 public Productos(int c){
     Codigo =c;
 }
 public String[] toRenglon(){
        String[] vector =new String[5];
        vector[0]=""+Codigo;
        vector[1]=""+Descripcion;
        vector[2]=""+PrecioBase;
        return vector;
    }

    public int getIdProducto() {
        return Codigo;
    }

    public void setIdProducto(int idProducto) {
        this.Codigo = idProducto;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String Descripcion) {
        this.Descripcion = Descripcion;
    }

    public double getPrecio() {
        return PrecioBase;
    }

    public void setPrecio(double Precio) {
        this.PrecioBase = Precio;
    }
 
}