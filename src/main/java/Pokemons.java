public abstract class Pokemons {

    private String vards;
    private String treneris;
    private int limenis;
    private int dziviba;
    private int maksDziviba;
    private double uzbrukumaKoeficients;

    public Pokemons(String vards, String treneris, int limenis, int maksDziviba) {
        this.vards = vards;
        this.treneris = treneris;
        this.limenis = limenis;
        this.maksDziviba = maksDziviba;
        this.dziviba = maksDziviba;
        this.uzbrukumaKoeficients = Math.round((0.5 + Math.random() * 0.2) * 100) / 100.0;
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
    public double getUzbrukums() {
        return Math.round(limenis * uzbrukumaKoeficients * 10) / 10.0;
    }

    public double getUzbrukumaKoeficients() {
        return uzbrukumaKoeficients;
    }

    public void setUzbrukumaKoeficients(double uzbrukumaKoeficients) {
        if (uzbrukumaKoeficients >= 0.5 && uzbrukumaKoeficients <= 0.7) {
            this.uzbrukumaKoeficients = uzbrukumaKoeficients;
        }
    }

    public void uzbrukt(Pokemons pretinieks) {
        if (pretinieks == null || !irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        if (!pretinieks.izvairities()) {
            pretinieks.sanemtBojajumus(Math.max(1, (int) Math.round(getUzbrukums())));
        }
    }

    public void sanemtBojajumus(int bojajums) {
        if (bojajums > 0) {
            dziviba = Math.max(0, dziviba - bojajums);
        }
    }

    public void dziedet(int daudzums) {
        if (daudzums > 0) {
            dziviba = Math.min(maksDziviba, dziviba + daudzums);
        }
    }

    public boolean izvairities() {
        return dziviba > 0 && Math.random() < 0.25;
    }

    public void attistit(int limenuSkaits) {
        if (dziviba > 0) {
            for (int i = 0; i < limenuSkaits; i++) {
                limenis++;
                maksDziviba = (int) Math.ceil(maksDziviba * 1.01);
            }
        }
    }

    public boolean irDzivs() {
        return dziviba > 0;
    }
}