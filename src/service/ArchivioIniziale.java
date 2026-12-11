package service;

import model.Veicolo;
import model.Furgone;
import model.Auto;

public class ArchivioIniziale {
    private Veicolo[] lottoIniziale = new Veicolo[4];

    public ArchivioIniziale() {
        lottoIniziale[0] = new Furgone(1800, "AB123CD", "Volvo", 2019, 80);
        lottoIniziale[1] = new Auto(5, "DH289NN", "Mercedes", 2017, 20);
    }

    public Veicolo[] getLottoIniziale() {
        return lottoIniziale;
    }

    public void stampaLotto() {
        for (Veicolo v : lottoIniziale) {
            if (v != null) {
                System.out.println(v);
            }
        }
    }
}
