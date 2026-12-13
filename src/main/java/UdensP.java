public class UdensP extends Pokemons {

    public UdensP(String vards, String treneris, int limenis, int maksDziviba) {
        super(vards, treneris, limenis, maksDziviba);
    }

    public void udensUzbrukums(Pokemons pretinieks) {
        if (pretinieks == null || !irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        if (!pretinieks.izvairities()) {
            pretinieks.sanemtBojajumus(Math.max(1, getLimenis() * 8));
        }
    }
}