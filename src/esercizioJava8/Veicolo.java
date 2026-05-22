package esercizioJava8;

public abstract class Veicolo {
	
	// attributi
    private String marca;
    private String modello;
    private int anno;

    // costruttore
    public Veicolo(String marca, String modello, int anno) {
        this.marca = marca;
        this.modello = modello;
        this.anno = anno;
    }
    public Veicolo() {}

    // getter
    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public int getAnno() {
        return anno;
    }

    // setter
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public void setAnno(int anno) {
        this.anno = anno;
    }

    // metodo astratto
    public abstract void avvia();

    // toString
    @Override
    public String toString() {
        return "Marca: " + marca + ", Modello: " + modello + ", Anno: " + anno;
    }

}
