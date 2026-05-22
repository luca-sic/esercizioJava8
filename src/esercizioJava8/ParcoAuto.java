package esercizioJava8;

public class ParcoAuto {

	//L’array è eterogeneo perché contiene oggetti di sottoclassi diverse. 
	
    private Veicolo[] veicoli;

    // contatore
    private int contatore;

    public ParcoAuto(int dimensione) {
        veicoli = new Veicolo[dimensione];
        contatore = 0;
    }
    public ParcoAuto() {}

    // aggiunta veicolo
    public void aggiungiVeicolo(Veicolo v) {

        if (contatore < veicoli.length) { 
        	veicoli[contatore] = v; contatore++;
        } else {
            System.out.println("Parco auto pieno");
        }
    }

    // metodo polimorfo Carico
    public void mostraCarico(Carico c) {
        c.caricoMassimo();
    }

    // metodo polimorfo Manutenzione
    public void eseguiManutenzione(Manutenzione m) {
        m.manutenzioneOrdinaria();
    }

    // stampa veicoli
    public void stampaVeicoli() {

        for (Veicolo v : veicoli) {

            if (v != null) {
                System.out.println(v);
            }
        }
    }
	
}	
	

