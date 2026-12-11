package model;

public class Furgone extends Veicolo{
    private double capacitaCaricoKg;

    public Furgone(double capacitaCaricoKg, String targa, String marca, int annoImmatricolazione, double costoGiornaliero){
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.capacitaCaricoKg = capacitaCaricoKg;
    }

    @Override
    public double calcolaCostoNoleggio(int giorni) {
        double ret = super.calcolaCostoNoleggio(giorni);
        ret += this.capacitaCaricoKg * 0.05;
        return ret;
    }
}
