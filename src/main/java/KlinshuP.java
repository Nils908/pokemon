import javax.swing.ImageIcon;

public class KlinshuP extends Pokemons {

    public KlinshuP(String vards, String treneris, int limenis, int maksDziviba) {
        super(vards, treneris, limenis, maksDziviba);
    }

    public ImageIcon getAttels() {
        return new ImageIcon(getClass().getResource("/images/rock.png"));
    }

    public void klinsuUzbrukums(Pokemons pretinieks) {
        if (pretinieks == null || !irDzivs() || !pretinieks.irDzivs()) return;
        if (!pretinieks.izvairities()) {
            int bojajums = Math.max(1, (int) Math.round(getUzbrukums()));
            if (pretinieks instanceof ElektriskaisP) bojajums *= 2;
            pretinieks.sanemtBojajumus(bojajums);
        }
    }
}