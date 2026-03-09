/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Kevin Alberto Perez
 */
public class VentasPorCampaña {
    int NoCampaña;
    double  TotalVentas;

    public VentasPorCampaña(int NoCampaña, double TotalVentas) {
        this.NoCampaña = NoCampaña;
        this.TotalVentas = TotalVentas;
    }
     public String[] toRenglon(){
        String[] vector =new String[2];
        vector[0]=""+NoCampaña;
        vector[1]=""+TotalVentas;
        return vector;
    }
}
