public class ProdottoAbbigliamento extends Prodotto {
    private String Taglia;

    public ProdottoAbbigliamento(String nome, double prezzo, int quantita, String Taglia) {
        super(nome, prezzo, quantita);
        this.Taglia = Taglia;
    }

    public String getTaglia() {
        return Taglia;
    }

    @Override
    public String descrivi() {
        return "[Abbigliamento] " + super.descrivi() + " | Taglia: " + getTaglia();
    }
}
