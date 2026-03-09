
import java.sql.Timestamp;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Campanas {
 int idCampana;
 String FechaIncio;
 String FechaFin;
 
 //Constructor exacto para que funcione la consulta de campaña
 //por numero de campaña y año
 public Campanas(int nc,String fi,String ff){
     this.idCampana=nc;
     this.FechaIncio=fi;
     this.FechaFin=ff;
 }

 public String[] toRenglon(){
        String[] vector =new String[3];
        vector[0]=""+idCampana;
        vector[1]=""+FechaIncio;
        vector[2]=""+FechaFin;
        return vector;
    }

    public int getIdCampana() {
        return idCampana;
    }

    public void setIdCampana(int idCampana) {
        this.idCampana = idCampana;
    }

    public String getFechaIncio() {
        return FechaIncio;
    }

    public void setFechaIncio(String FechaIncio) {
        this.FechaIncio = FechaIncio;
    }

    public String getFechaFin() {
        return FechaFin;
    }

    public void setFechaFin(String FechaFin) {
        this.FechaFin = FechaFin;
    }

   
 
}