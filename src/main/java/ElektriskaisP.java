import javax.swing.ImageIcon;

public class ElektriskaisP extends Pokemons {

    public ElektriskaisP(String vards, String treneris, int limenis, int maksDziviba) {
        super(vards, treneris, limenis, maksDziviba);
    }

    public ImageIcon getAttels() {
        return new ImageIcon(getClass().getResource("/images/pikachu.png"));
    }

    public void elektriskaisUzbrukums(Pokemons pretinieks) {
        if (pretinieks == null || !irDzivs() || !pretinieks.irDzivs()) {
            return;
        }

        if (!pretinieks.izvairities()) {
            int bojajums = getLimenis() * 8;
            if (pretinieks instanceof UdensP) {
                bojajums *= 2;
            }
            pretinieks.sanemtBojajumus(bojajums);
        }
    }
}