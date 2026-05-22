package esercizioJava8;

/*
 *                  Veicolo (Superclasse)
                    ▲
        ┌───────────┼───────────┐
       Auto        Moto       Camion
                                 │
   ParcoAuto                     └── Carico
   │
   └── contiene array di Veicolo
 */
public class Main {
	
	  public static void main(String[] args) {

	        // polimorfismo per dati
	        Veicolo auto = new Auto("Fiat", "500s", 2020, 5);
	        Veicolo moto = new Moto("Yamaha", "R1", 2020, true);
	        Veicolo camion = new Camion("Iveco", "FH19", 2019, 19500);

	        // creo parco auto
	        ParcoAuto parco = new ParcoAuto(10);

	        // aggiunta veicoli
	        parco.aggiungiVeicolo(auto);
	        parco.aggiungiVeicolo(moto);
	        parco.aggiungiVeicolo(camion);

	        // stampa veicoli
	        System.out.println("----- VEICOLI -----");
	        parco.stampaVeicoli();

	        // manutenzione
	        System.out.println("----- MANUTENZIONE -----");
	        parco.eseguiManutenzione((Manutenzione) auto);
	        parco.eseguiManutenzione((Manutenzione) moto);
	        parco.eseguiManutenzione((Manutenzione) camion);

	        // carico massimo camion
	        System.out.println("----- CARICO -----");
	        parco.mostraCarico((Carico) camion);
	    
	        System.out.println("----- AVVIA -----");
	        moto.avvia();
	        auto.avvia();
	        camion.avvia();
	        
	  }
	  		
	}
