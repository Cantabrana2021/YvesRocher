/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Asesor {
 int idAsesor;
 String Nombre;

 
 public Asesor(int a,String n){
     idAsesor= a;
     Nombre=n;

 }
 public Asesor(int a){
     idAsesor=a;
 }
 public String[] toRenglon(){
        String[] vector =new String[2];
        vector[0]=""+idAsesor;
        vector[1]=""+Nombre;
        return vector;
    }

    public int getIdAsesor() {
        return idAsesor;
    }

    public String getNombreAsesor() {
        return Nombre;
    }
 
}