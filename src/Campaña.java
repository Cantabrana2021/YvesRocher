
import java.sql.Timestamp;
import java.util.Date;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class Campaña {
 int numCampaña;
 Date FechaInicial;
 Date FechaFinal;
 
 //Constructor exacto para que funcione la consulta de campaña
 //por numero de campaña y año
 public Campaña(int nc,Date fi,Date ff){
     this.numCampaña=nc;
     this.FechaInicial=fi;
     this.FechaFinal=ff;
 }

 public String[] toRenglon(){
        String[] vector =new String[3];
        vector[0]=""+numCampaña;
        vector[1]=""+FechaInicial;
        vector[2]=""+FechaFinal;
        return vector;
    }

    public int getNumCampaña() {
        return numCampaña;
    }

    public Date getFechaInicial() {
        return FechaInicial;
    }

    public Date getFechaFinal() {
        return FechaFinal;
    }


   
 
}