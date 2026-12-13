public class Pokemons {

    private String vards;
    private String treneris;
    private int limenis;
    private int dziviba;
    private int maksDziviba;

    public Pokemons(String vards, String treneris, int limenis, int maksDziviba) {
        this.vards = vards;
        this.treneris = treneris;
        this.limenis = limenis;
        this.maksDziviba = maksDziviba;
        this.dziviba = maksDziviba;
    }

    public String getVards() {
        return vards;
    }

    public String getTreneris() {
        return treneris;
    }

    public int getLimenis() {
        return limenis;
    }

    public int getDziviba() {
        return dziviba;
    }

    public int getMaksDziviba() {
        return maksDziviba;
    }
}
