import javax.swing.JOptionPane;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class Pokedatnis {

    private static final String POKEMONU_FAILS = "pokemoni.txt";

    public static void main(String[] args) {
        ArrayList<Pokemons> pokemoni = ieladetPokemonus();

        String[] izveles = {
                "Izveidot Pokémon",
                "Apskatīt Pokémon",
                "Sākt cīņu",
                "Sākt turnīru",
                "Iziet"
        };

        boolean darbojas = true;

        while (darbojas) {
            String izvele = (String) JOptionPane.showInputDialog(
                    null,
                    "Izvēlies darbību:",
                    "Pokémon spēle",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    izveles,
                    izveles[0]
            );

            if (izvele == null || izvele.equals("Iziet")) {
                saglabatPokemonus(pokemoni);
                darbojas = false;
            } else if (izvele.equals("Izveidot Pokémon")) {
                izveidotPokemonu(pokemoni);
            } else if (izvele.equals("Apskatīt Pokémon")) {
                JOptionPane.showMessageDialog(null, "Pokémon saraksts tiks pievienots nākamajā solī.");
            } else if (izvele.equals("Sākt cīņu")) {
                JOptionPane.showMessageDialog(null, "Pokémon cīņas tiks pievienotas nākamajā solī.");
            } else if (izvele.equals("Sākt turnīru")) {
                JOptionPane.showMessageDialog(null, "Pokémon turnīrs tiks pievienots nākamajā solī.");
            }
        }

        JOptionPane.showMessageDialog(null, "Programma tiek aizvērta.");
    }

    public static void izveidotPokemonu(ArrayList<Pokemons> pokemoni) {
        String[] veidi = {"Elektriskais", "Ūdens"};
        String veids = (String) JOptionPane.showInputDialog(
                null,
                "Izvēlies Pokémon veidu:",
                "Pokémon izveide",
                JOptionPane.QUESTION_MESSAGE,
                null,
                veidi,
                veidi[0]
        );

        if (veids == null) {
            return;
        }

        String vards = ievaditTekstu("Ievadi Pokémon vārdu:");
        if (vards == null) {
            return;
        }

        String treneris = ievaditTekstu("Ievadi trenera vārdu:");
        if (treneris == null) {
            return;
        }

        int limenis = ievaditSkaitli("Ievadi Pokémon līmeni", 1, 100);
        if (limenis == -1) {
            return;
        }

        int maksDziviba = ievaditSkaitli("Ievadi Pokémon maksimālo dzīvību", 1, 1000);
        if (maksDziviba == -1) {
            return;
        }

        Pokemons pokemons;
        if (veids.equals("Elektriskais")) {
            pokemons = new ElektriskaisP(vards, treneris, limenis, maksDziviba);
        } else {
            pokemons = new UdensP(vards, treneris, limenis, maksDziviba);
        }

        pokemoni.add(pokemons);
        saglabatPokemonus(pokemoni);
        JOptionPane.showMessageDialog(null, vards + " tika pievienots Pokémon sarakstam!");
    }

    private static void saglabatPokemonus(ArrayList<Pokemons> pokemoni) {
        ArrayList<String> rindas = new ArrayList<>();

        for (Pokemons pokemons : pokemoni) {
            String veids = pokemons instanceof ElektriskaisP ? "E" : "U";
            rindas.add(
                    veids + ";" + pokemons.getVards() + ";" + pokemons.getTreneris() + ";"
                            + pokemons.getLimenis() + ";" + pokemons.getDziviba() + ";"
                            + pokemons.getMaksDziviba()
            );
        }

        try {
            Files.write(Paths.get(POKEMONU_FAILS), rindas, StandardCharsets.UTF_8);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Pokémon neizdevās saglabāt failā " + POKEMONU_FAILS,
                    "Saglabāšanas kļūda",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static ArrayList<Pokemons> ieladetPokemonus() {
        ArrayList<Pokemons> pokemoni = new ArrayList<>();

        if (!Files.exists(Paths.get(POKEMONU_FAILS))) {
            return pokemoni;
        }

        try {
            for (String rinda : Files.readAllLines(Paths.get(POKEMONU_FAILS), StandardCharsets.UTF_8)) {
                String[] dati = rinda.split(";", -1);
                if (dati.length != 6) {
                    continue;
                }

                try {
                    int limenis = Integer.parseInt(dati[3]);
                    int dziviba = Integer.parseInt(dati[4]);
                    int maksDziviba = Integer.parseInt(dati[5]);

                    if (limenis < 1 || dziviba < 0 || maksDziviba < 1 || dziviba > maksDziviba) {
                        continue;
                    }

                    Pokemons pokemons;
                    if (dati[0].equals("E")) {
                        pokemons = new ElektriskaisP(dati[1], dati[2], limenis, maksDziviba);
                    } else if (dati[0].equals("U")) {
                        pokemons = new UdensP(dati[1], dati[2], limenis, maksDziviba);
                    } else {
                        continue;
                    }

                    pokemons.sanemtBojajumus(maksDziviba - dziviba);
                    pokemoni.add(pokemons);
                } catch (NumberFormatException e) {
                    // Izlaiž bojātu ierakstu un turpina lasīt failu.
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Pokémon neizdevās ielādēt no faila " + POKEMONU_FAILS,
                    "Ielādes kļūda",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        return pokemoni;
    }

    public static String ievaditTekstu(String jautajums) {
        while (true) {
            String ievade = JOptionPane.showInputDialog(jautajums);

            if (ievade == null) {
                return null;
            }

            if (!ievade.trim().isEmpty() && !ievade.contains(";")) {
                return ievade.trim();
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Teksts nedrīkst būt tukšs vai saturēt semikolu!",
                    "Nepareiza ievade",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    public static int ievaditSkaitli(String jautajums, int min, int max) {
        while (true) {
            String ievade = JOptionPane.showInputDialog(
                    jautajums + "\nIevadi veselu skaitli no " + min + " līdz " + max + ":"
            );

            if (ievade == null) {
                return -1;
            }

            try {
                int skaitlis = Integer.parseInt(ievade.trim());
                if (skaitlis >= min && skaitlis <= max) {
                    return skaitlis;
                }
            } catch (NumberFormatException e) {
                // Lietotājs ievadīja tekstu, nevis skaitli.
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Ievadi veselu skaitli no " + min + " līdz " + max + "!",
                    "Nepareiza ievade",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
}