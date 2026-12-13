import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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
                darbojas = false;
            } else if (izvele.equals("Izveidot Pokémon")) {
                izveidotPokemonu(pokemoni);
            } else if (izvele.equals("Apskatīt Pokémon")) {
                apskatitPokemonus(pokemoni);
            } else if (izvele.equals("Sākt cīņu")) {
                JOptionPane.showMessageDialog(null, "Pokémon cīņas tiks pievienotas nākamajā solī.");
            } else if (izvele.equals("Sākt turnīru")) {
                JOptionPane.showMessageDialog(null, "Pokémon turnīrs tiks pievienots nākamajā solī.");
            }
        }

        saglabatPokemonus(pokemoni);
        JOptionPane.showMessageDialog(null, "Programma tiek aizvērta.");
    }

    private static void izveidotPokemonu(ArrayList<Pokemons> pokemoni) {
        String vards = ievaditTekstu("Ievadi Pokémon vārdu:");
        if (vards == null) {
            return;
        }

        String treneris = ievaditTekstu("Ievadi trenera vārdu:");
        if (treneris == null) {
            return;
        }

        String[] veidi = {"Elektriskais", "Ūdens"};
        String veids = (String) JOptionPane.showInputDialog(
                null,
                "Izvēlies Pokémon tipu:",
                "Pokémon tips",
                JOptionPane.QUESTION_MESSAGE,
                null,
                veidi,
                veidi[0]
        );
        if (veids == null) {
            return;
        }

        int limenis = ievaditSkaitli("Ievadi Pokémon līmeni", 1, 100);
        if (limenis == -1) {
            return;
        }

        int maksDziviba = ievaditSkaitli("Ievadi Pokémon maksimālo dzīvību", 1, 500);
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
        try (BufferedWriter fails = new BufferedWriter(new FileWriter(POKEMONU_FAILS))) {
            for (Pokemons pokemons : pokemoni) {
                String veids = pokemons instanceof ElektriskaisP ? "E" : "U";
                fails.write(veids + ";" + pokemons.getVards() + ";" + pokemons.getTreneris() + ";"
                        + pokemons.getLimenis() + ";" + pokemons.getDziviba() + ";" + pokemons.getMaksDziviba());
                fails.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Pokémon neizdevās saglabāt failā " + POKEMONU_FAILS);
        }
    }

    private static ArrayList<Pokemons> ieladetPokemonus() {
        ArrayList<Pokemons> pokemoni = new ArrayList<>();
        if (!new File(POKEMONU_FAILS).exists()) {
            return pokemoni;
        }

        try (BufferedReader fails = new BufferedReader(new FileReader(POKEMONU_FAILS))) {
            String rinda;
            while ((rinda = fails.readLine()) != null) {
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
            JOptionPane.showMessageDialog(null, "Pokémon neizdevās ielādēt no faila " + POKEMONU_FAILS);
        }
        return pokemoni;
    }

    private static void apskatitPokemonus(ArrayList<Pokemons> pokemoni) {
        if (pokemoni.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Pokémon saraksts ir tukšs.");
            return;
        }

        String[] izveles = new String[pokemoni.size()];
        for (int i = 0; i < pokemoni.size(); i++) {
            Pokemons pokemons = pokemoni.get(i);
            String veids = pokemons instanceof ElektriskaisP ? "Elektriskais" : "Ūdens";
            izveles[i] = (i + 1) + ". " + pokemons.getVards() + " (" + veids + ", "
                    + pokemons.getLimenis() + ". līmenis)";
        }

        String izvele = (String) JOptionPane.showInputDialog(
                null,
                "Izvēlies Pokémon, kuru apskatīt:",
                "Pokémon saraksts",
                JOptionPane.QUESTION_MESSAGE,
                null,
                izveles,
                izveles[0]
        );
        if (izvele == null) {
            return;
        }

        int indekss = -1;
        for (int i = 0; i < izveles.length; i++) {
            if (izveles[i].equals(izvele)) {
                indekss = i;
                break;
            }
        }
        if (indekss == -1) {
            return;
        }

        Pokemons pokemons = pokemoni.get(indekss);
        String veids = pokemons instanceof ElektriskaisP ? "Elektriskais" : "Ūdens";
        String informacija = "Vārds: " + pokemons.getVards()
                + "\nTips: " + veids
                + "\nTreneris: " + pokemons.getTreneris()
                + "\nLīmenis: " + pokemons.getLimenis()
                + "\nDzīvība: " + pokemons.getDziviba() + " / " + pokemons.getMaksDziviba();

        JOptionPane.showMessageDialog(
                null,
                informacija,
                "Pokémon informācija",
                JOptionPane.INFORMATION_MESSAGE,
                getPokemonuAttels(pokemons)
        );
    }

    private static javax.swing.ImageIcon getPokemonuAttels(Pokemons pokemons) {
        if (pokemons instanceof ElektriskaisP) {
            return ((ElektriskaisP) pokemons).getAttels();
        }
        return ((UdensP) pokemons).getAttels();
    }

    private static String ievaditTekstu(String jautajums) {
        while (true) {
            String ievade = JOptionPane.showInputDialog(jautajums);
            if (ievade == null) {
                return null;
            }
            if (!ievade.trim().isEmpty() && !ievade.contains(";")) {
                return ievade.trim();
            }
            JOptionPane.showMessageDialog(null, "Ievadi derīgu tekstu bez semikola.");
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

            JOptionPane.showMessageDialog(null, "Ievadi veselu skaitli no " + min + " līdz " + max + "!");
        }
    }
}