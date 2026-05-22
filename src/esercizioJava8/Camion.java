package esercizioJava8;

public class Camion extends Veicolo implements Manutenzione, Carico {

	private double capacitaCarico;

    public Camion(String marca, String modello, int anno, double capacitaCarico) {
        super(marca, modello, anno);
        this.capacitaCarico = capacitaCarico;
    }
    public Camion() {}

    public double getCapacitaCarico() {
        return capacitaCarico;
    }

    public void setCapacitaCarico(double capacitaCarico) {
        this.capacitaCarico = capacitaCarico;
    }

    @Override
    public void avvia() {
        System.out.println("Il camion è stato avviato");
    }

    @Override
    public void manutenzioneOrdinaria() {
        System.out.println("Controllo motore camion");
    }

    @Override
    public void caricoMassimo() {
        System.out.println("Carico massimo Camion: " + capacitaCarico + " kg");
    }

    @Override
    public String toString() {
        return super.toString() + ", Capacità carico: " + capacitaCarico;
    }
}
