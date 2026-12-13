import javax.swing.ImageIcon;

public class UdensP extends Pokemons {

    public UdensP(String vards, String treneris, int limenis, int maksDziviba) {
        super(vards, treneris, limenis, maksDziviba);
    }

    public ImageIcon getAttels() {
        return new ImageIcon(getClass().getResource("/images/squirtle.png"));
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