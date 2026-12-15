import javax.swing.ImageIcon;

public class MetalaP extends Pokemons {

    public MetalaP(String vards, String treneris, int limenis, int maksDziviba) {
        super(vards, treneris, limenis, maksDziviba);
    }

    public ImageIcon getAttels() {
        return new ImageIcon(getClass().getResource("/images/metal.png"));
    }

    public void metalaTrieciens(Pokemons pretinieks) {
        if (pretinieks == null || !irDzivs() || !pretinieks.irDzivs()) return;
        if (!pretinieks.izvairities()) {
            pretinieks.sanemtBojajumus(Math.max(1, (int) Math.round(getUzbrukums())));
        }
    }
}