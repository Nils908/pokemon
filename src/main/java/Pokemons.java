public abstract class Pokemons {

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

    public void uzbrukt(Pokemons pretinieks) {
        if (pretinieks == null || !irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        if (!pretinieks.izvairities()) {
            pretinieks.sanemtBojajumus(Math.max(1, limenis * 5));
        }
    }

    public void sanemtBojajumus(int bojajums) {
        if (bojajums > 0) {
            dziviba = Math.max(0, dziviba - bojajums);
        }
    }

    public void dziedet(int daudzums) {
        if (dziviba > 0 && daudzums > 0) {
            dziviba = Math.min(maksDziviba, dziviba + daudzums);
        }
    }

    public boolean izvairities() {
        return dziviba > 0 && Math.random() < 0.25;
    }

    public void attistit() {
        if (dziviba > 0) {
            limenis++;
            maksDziviba += 10;
            dziviba = maksDziviba;
        }
    }

    public boolean irDzivs() {
        return dziviba > 0;
    }

    public abstract void specialaisUzbrukums(Pokemons pretinieks);
}
