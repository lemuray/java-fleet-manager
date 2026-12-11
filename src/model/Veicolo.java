package model;

public class Veicolo {
    private String targa;
    private String marca;
    private int annoImmatricolazione;
    private double costoGiornaliero;

    Veicolo(String targa, String marca, int annoImmatricolazione, double costoGiornaliero){
        this.targa = targa;
        this.marca = marca;
        this.annoImmatricolazione = annoImmatricolazione;
        this.costoGiornaliero = costoGiornaliero;
    }

    public int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }
    public double getCostoGiornaliero() {
        return costoGiornaliero;
    }
    public String getMarca() {
        return marca;
    }
    public String getTarga() {
        return targa;
    }
    public void setAnnoImmatricolazione(int annoImmatricolazione) {
        this.annoImmatricolazione = annoImmatricolazione;
    }
    public void setCostoGiornaliero(double costoGiornaliero) {
        this.costoGiornaliero = costoGiornaliero;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public void setTarga(String targa) {
        this.targa = targa;
    }

    @Override
    public String toString(){
        return "Targa: " + targa + "\nMarca: " + marca + "\nAnno immatricolazione: " + annoImmatricolazione + "\nCosto giornaliero: " + costoGiornaliero;
    }

    public double calcolaCostoNoleggio(int giorni){
        return this.costoGiornaliero * giorni;
    }
}
