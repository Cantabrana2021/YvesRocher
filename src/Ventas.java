
import java.util.Date;

public class Ventas {

    int IdVenta;
    int idAsesor;
    int numCampaña;
    Date FechaVenta;
    double Descuento;
    double Total;

    public Ventas(int IdVenta, int idAsesor, int numCampaña, Date FechaVenta, double Descuento, double Total) {
        this.IdVenta = IdVenta;
        this.idAsesor = idAsesor;
        this.numCampaña = numCampaña;
        this.FechaVenta = FechaVenta;
        this.Descuento = Descuento;
        this.Total = Total;
    }

    public int getIdVenta() {
        return IdVenta;
    }

    public int getIdAsesor() {
        return idAsesor;
    }

    public int getNumCampaña() {
        return numCampaña;
    }

    public Date getFechaVenta() {
        return FechaVenta;
    }

    public double getDescuento() {
        return Descuento;
    }

    public double getTotal() {
        return Total;
    }
    

}
