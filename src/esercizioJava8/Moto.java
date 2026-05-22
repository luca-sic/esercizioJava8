package esercizioJava8;

public class Moto extends Veicolo implements Manutenzione {
	
	private boolean sportiva;

    public Moto(String marca, String modello, int anno, boolean sportiva) {
        super(marca, modello, anno);
        this.sportiva = sportiva;
    }
    public Moto() {}

    public boolean isSportiva() {
        return sportiva;
    }

    public void setSportiva(boolean sportiva) {
        this.sportiva = sportiva;
    }

    @Override
    public void avvia() {
        System.out.println("La moto è stata avviata");
    }

    @Override
    public void manutenzioneOrdinaria() {
        System.out.println("Controllo gomme moto");
    }

    @Override
    public String toString() {
        return super.toString() + ", Sportiva: " + sportiva;
    }

}
