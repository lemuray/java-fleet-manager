package model;

public class Auto extends Veicolo {
    private int numeroPosti;

    public Auto(int numeroPosti, String targa, String marca, int annoImmatricolazione, double costoGiornaliero){
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.numeroPosti = numeroPosti;
    }

    @Override
    public double calcolaCostoNoleggio(int giorni) {
        double ret =  super.calcolaCostoNoleggio(giorni);
        if(this.numeroPosti > 5){
            ret += 10.0;
        }
        return ret;
    }
}
