package esercizioJava8;

public class Auto extends Veicolo implements Manutenzione {
	

	private int numeroPorte;

    public Auto(String marca, String modello, int anno, int numeroPorte) {
        super(marca, modello, anno);
        this.numeroPorte = numeroPorte;
    }
    public Auto() {}
    
    public int getNumeroPorte() {
        return numeroPorte;
    }

    public void setNumeroPorte(int numeroPorte) {
        this.numeroPorte = numeroPorte;
    }

    @Override
    public void avvia() {
        System.out.println("L'auto è stata avviata");
    }

    @Override
    public void manutenzioneOrdinaria() {
        System.out.println("Cambio olio auto");
    }

    @Override
    public String toString() {
        return super.toString() + ", Numero porte: " + numeroPorte;
    }
}
