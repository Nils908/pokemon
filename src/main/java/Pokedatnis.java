import javax.swing.JOptionPane;
import java.io.*;
import java.util.ArrayList;

public class Pokedatnis {
    private static final String POKEMONU_FAILS = "pokemoni.txt";

    public static void main(String[] args) {
        ArrayList<Pokemons> pokemoni = ieladetPokemonus();

        String[] izveles = {
                "Noķert Pokémon",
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
            } else if (izvele.equals("Noķert Pokémon")) {
                izveidotPokemonu(pokemoni);
            } else if (izvele.equals("Apskatīt Pokémon")) {
                apskatitPokemonus(pokemoni);
            } else if (izvele.equals("Sākt cīņu")) {
                saktCinu(pokemoni);
            } else if (izvele.equals("Sākt turnīru")) {
                saktTurniru(pokemoni);
            }
        }

        saglabatPokemonus(pokemoni);
        JOptionPane.showMessageDialog(null, "Programma tiek aizvērta.");
    }

    private static void izveidotPokemonu(ArrayList<Pokemons> pokemoni) {
        String vards = ievaditTekstu("Ievadi Pokémon vārdu:");
        if (vards == null) return;

        int limenis = ievaditSkaitli("Ievadi Pokémon līmeni", 1, 100);
        if (limenis == -1) return;

        String treneris = "Spēlētājs";
        String[] veidi = {"Elektriskais", "Ūdens", "Klinšu", "Metāla"};
        String veids = veidi[(int) (Math.random() * veidi.length)];
        int maksDziviba = limenis * ((int) (Math.random() * 2) + 5);
        double uzbrukumaKoeficients = Math.round((0.5 + Math.random() * 0.2) * 100) / 100.0;

        Pokemons pokemons;
        if (veids.equals("Elektriskais")) {
            pokemons = new ElektriskaisP(vards, treneris, limenis, maksDziviba);
        } else if (veids.equals("Ūdens")) {
            pokemons = new UdensP(vards, treneris, limenis, maksDziviba);
        } else if (veids.equals("Klinšu")) {
            pokemons = new KlinshuP(vards, treneris, limenis, maksDziviba);
        } else {
            pokemons = new MetalaP(vards, treneris, limenis, maksDziviba);
        }
        pokemons.setUzbrukumaKoeficients(uzbrukumaKoeficients);

        pokemoni.add(pokemons);
        saglabatPokemonus(pokemoni);
        JOptionPane.showMessageDialog(null,
                "Pokémon tika izveidots!\nTips: " + veids
                        + "\nLīmenis: " + limenis
                        + "\nTreneris: " + treneris
                        + "\nDzīvība: " + maksDziviba + " / " + maksDziviba
                        + "\nUzbrukums: " + pokemons.getUzbrukums()
                        + " (līmenis " + limenis + " × " + pokemons.getUzbrukumaKoeficients() + ")");
    }
private static void saglabatPokemonus(ArrayList<Pokemons> pokemoni) {
        try (BufferedWriter fails = new BufferedWriter(new FileWriter(POKEMONU_FAILS))) {
            for (Pokemons pokemons : pokemoni) {
                String veids = getPokemonuVeidaKods(pokemons);
                fails.write(veids + ";" + pokemons.getVards() + ";" + pokemons.getTreneris() + ";"
                        + pokemons.getLimenis() + ";" + pokemons.getDziviba() + ";" + pokemons.getMaksDziviba() + ";" + pokemons.getUzbrukumaKoeficients());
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
                if (dati.length != 6 && dati.length != 7) {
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
                    } else if (dati[0].equals("R")) {
                        pokemons = new KlinshuP(dati[1], dati[2], limenis, maksDziviba);
                    } else if (dati[0].equals("M")) {
                        pokemons = new MetalaP(dati[1], dati[2], limenis, maksDziviba);
                    } else {
                        continue;
                    }

                    if (dati.length == 7) {
                        double uzbrukumaKoeficients = Double.parseDouble(dati[6]);
                        if (uzbrukumaKoeficients < 0.5 || uzbrukumaKoeficients > 0.7) {
                            continue;
                        }
                        pokemons.setUzbrukumaKoeficients(uzbrukumaKoeficients);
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
            izveles[i] = (i + 1) + ". " + pokemons.getVards() + " ("
                    + getPokemonuVeids(pokemons) + ", " + pokemons.getLimenis() + ". līmenis)";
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
        if (izvele == null) return;

        int indekss = -1;
        for (int i = 0; i < izveles.length; i++) {
            if (izveles[i].equals(izvele)) {
                indekss = i;
                break;
            }
        }
        if (indekss == -1) return;

        Pokemons pokemons = pokemoni.get(indekss);
        boolean apskatit = true;
        String[] darbibas = {"Dziedēt", "Aizvērt"};
        while (apskatit) {
            String informacija = "Vārds: " + pokemons.getVards()
                    + "\nTips: " + getPokemonuVeids(pokemons)
                    + "\nTreneris: " + pokemons.getTreneris()
                    + "\nLīmenis: " + pokemons.getLimenis()
                    + "\nDzīvība: " + pokemons.getDziviba() + " / " + pokemons.getMaksDziviba()
                    + "\nUzbrukums: " + pokemons.getUzbrukums()
                    + "\nStatuss: " + (pokemons.irDzivs() ? "Aktīvs" : "Noģībis");

            int darbiba = JOptionPane.showOptionDialog(
                    null,
                    informacija,
                    "Pokémon informācija",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    getPokemonuAttels(pokemons),
                    darbibas,
                    darbibas[0]
            );

            if (darbiba != 0) {
                apskatit = false;
            } else if (pokemons.getDziviba() == pokemons.getMaksDziviba()) {
                JOptionPane.showMessageDialog(null, pokemons.getVards() + " jau ir pilna dzīvība.");
            } else {
                int vecaDziviba = pokemons.getDziviba();
                pokemons.dziedet(pokemons.getMaksDziviba());
                saglabatPokemonus(pokemoni);
                JOptionPane.showMessageDialog(null, pokemons.getVards() + " atguva "
                        + (pokemons.getDziviba() - vecaDziviba) + " dzīvības.");
            }
        }
    }

    private static javax.swing.ImageIcon getPokemonuAttels(Pokemons pokemons) {
        if (pokemons instanceof ElektriskaisP) {
            return ((ElektriskaisP) pokemons).getAttels();
        } else if (pokemons instanceof UdensP) {
            return ((UdensP) pokemons).getAttels();
        } else if (pokemons instanceof KlinshuP) {
            return ((KlinshuP) pokemons).getAttels();
        }
        return ((MetalaP) pokemons).getAttels();
    }

    private static String getPokemonuVeids(Pokemons pokemons) {
        if (pokemons instanceof ElektriskaisP) return "Elektriskais";
        if (pokemons instanceof UdensP) return "Ūdens";
        if (pokemons instanceof KlinshuP) return "Klinšu";
        return "Metāla";
    }

    private static String getPokemonuVeidaKods(Pokemons pokemons) {
        if (pokemons instanceof ElektriskaisP) return "E";
        if (pokemons instanceof UdensP) return "U";
        if (pokemons instanceof KlinshuP) return "R";
        return "M";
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

    private static void saktCinu(ArrayList<Pokemons> pokemoni) {
        int dziviPokemoni = 0;
        for (Pokemons pokemons : pokemoni) {
            if (pokemons.irDzivs()) dziviPokemoni++;
        }
        if (dziviPokemoni < 2) {
            JOptionPane.showMessageDialog(null, "Cīņai nepieciešami vismaz divi dzīvi Pokémon.");
            return;
        }

        Pokemons pirmais = izveletiesPokemonu(pokemoni, null, "Izvēlies savu Pokémon:");
        if (pirmais == null) return;
        Pokemons otrais = izveletiesPokemonu(pokemoni, pirmais, "Izvēlies pretinieka Pokémon:");
        if (otrais == null) return;

        cinities(pokemoni, pirmais, otrais);
    }

    private static void saktTurniru(ArrayList<Pokemons> pokemoni) {
        ArrayList<Pokemons> dalibnieki = new ArrayList<>();
        for (Pokemons pokemons : pokemoni) {
            if (pokemons.irDzivs()) dalibnieki.add(pokemons);
        }
        if (dalibnieki.size() < 2) {
            JOptionPane.showMessageDialog(null, "Turnīram nepieciešami vismaz divi dzīvi Pokémon.");
            return;
        }

        int karta = 1;
        while (dalibnieki.size() > 1) {
            JOptionPane.showMessageDialog(null, "Sākas turnīra " + karta + ". kārta!");
            ArrayList<Pokemons> nakamasKartasDalibnieki = new ArrayList<>();

            while (!dalibnieki.isEmpty()) {
                int pirmaisIndekss = (int) (Math.random() * dalibnieki.size());
                Pokemons pirmais = dalibnieki.remove(pirmaisIndekss);
                if (dalibnieki.isEmpty()) {
                    nakamasKartasDalibnieki.add(pirmais);
                    JOptionPane.showMessageDialog(null, pirmais.getVards()
                            + " šajā kārtā tiek tālāk bez cīņas.");
                    break;
                }

                int otraisIndekss = (int) (Math.random() * dalibnieki.size());
                Pokemons otrais = dalibnieki.remove(otraisIndekss);
                Pokemons uzvaretajs = cinities(pokemoni, pirmais, otrais);
                if (uzvaretajs == null) return;
                nakamasKartasDalibnieki.add(uzvaretajs);
            }

            dalibnieki = nakamasKartasDalibnieki;
            karta++;
        }

        JOptionPane.showMessageDialog(null, dalibnieki.get(0).getVards()
                + " uzvarēja Pokémon turnīrā!");
        saglabatPokemonus(pokemoni);
    }

    private static Pokemons cinities(ArrayList<Pokemons> pokemoni, Pokemons pirmais, Pokemons otrais) {
        int[] dziedinasanas = {3, 3};
        int[] vairogi = {3, 3};
        boolean[] vairogsAktivs = {false, false};
        boolean pirmaisGajiens = true;
        String[] darbibas = {"Uzbrukt", "Izmantot vairogu", "Dziedēt", "Padoties"};

        while (pirmais.irDzivs() && otrais.irDzivs()) {
            if (!pirmaisGajiens) {
                if (dziedinasanas[1] > 0
                        && otrais.getDziviba() <= otrais.getMaksDziviba() / 2) {
                    int vecaDziviba = otrais.getDziviba();
                    otrais.dziedet(Math.max(1, otrais.getMaksDziviba() / 4));
                    dziedinasanas[1]--;
                    JOptionPane.showMessageDialog(null, otrais.getVards() + " atguva "
                            + (otrais.getDziviba() - vecaDziviba) + " dzīvības.");
                    continue;
                }
                if (vairogi[1] > 0 && !vairogsAktivs[1] && Math.random() < 0.4) {
                    vairogi[1]--;
                    vairogsAktivs[1] = true;
                    JOptionPane.showMessageDialog(null, otrais.getVards()
                            + " sagatavoja vairogu nākamajam uzbrukumam.");
                    continue;
                }

                String ipasaisIenaidniekaUzbrukums = "Metāla trieciens";
                if (otrais instanceof ElektriskaisP) ipasaisIenaidniekaUzbrukums = "Elektriskais uzbrukums";
                else if (otrais instanceof UdensP) ipasaisIenaidniekaUzbrukums = "Ūdens uzbrukums";
                else if (otrais instanceof KlinshuP) ipasaisIenaidniekaUzbrukums = "Klinšu uzbrukums";
                String ienaidniekaUzbrukums = Math.random() < 0.5
                        ? "Parasts uzbrukums" : ipasaisIenaidniekaUzbrukums;
                int vecaDziviba = pirmais.getDziviba();
                if (vairogsAktivs[0]) {
                    vairogsAktivs[0] = false;
                    JOptionPane.showMessageDialog(null, pirmais.getVards()
                            + " vairogs nobloķēja " + otrais.getVards() + " uzbrukumu!");
                } else if (ienaidniekaUzbrukums.equals("Parasts uzbrukums")) {
                    otrais.uzbrukt(pirmais);
                } else if (otrais instanceof ElektriskaisP) {
                    ((ElektriskaisP) otrais).elektriskaisUzbrukums(pirmais);
                } else if (otrais instanceof UdensP) {
                    ((UdensP) otrais).udensUzbrukums(pirmais);
                } else if (otrais instanceof KlinshuP) {
                    ((KlinshuP) otrais).klinsuUzbrukums(pirmais);
                } else {
                    ((MetalaP) otrais).metalaTrieciens(pirmais);
                }

                int zaudejums = vecaDziviba - pirmais.getDziviba();
                String pazinojums = otrais.getVards() + " izmantoja " + ienaidniekaUzbrukums + ".\n";
                if (zaudejums == 0 && pirmais.irDzivs()) {
                    pazinojums += pirmais.getVards() + " izvairījās no uzbrukuma!";
                } else {
                    pazinojums += pirmais.getVards() + " zaudēja " + zaudejums
                            + " dzīvības.\nAtlikušās dzīvības: " + pirmais.getDziviba();
                }
                JOptionPane.showMessageDialog(null, pazinojums);
                pirmaisGajiens = true;
                continue;
            }

            int speletajaIndekss = pirmaisGajiens ? 0 : 1;
            int aizsargaIndekss = pirmaisGajiens ? 1 : 0;
            Pokemons uzbrucejs = pirmaisGajiens ? pirmais : otrais;
            Pokemons aizsargs = pirmaisGajiens ? otrais : pirmais;

            javax.swing.JPanel saturs = new javax.swing.JPanel(new java.awt.GridLayout(3, 1, 5, 5));
            saturs.add(new javax.swing.JLabel("Gājiens: " + uzbrucejs.getVards()));
            saturs.add(new javax.swing.JLabel(
                    "Tavs Pokémon — " + pirmais.getVards() + " | Dzīvība: "
                            + pirmais.getDziviba() + "/" + pirmais.getMaksDziviba()
                            + " | Dziedināšanas: " + dziedinasanas[0] + " | Vairogi: " + vairogi[0],
                    getPokemonuAttels(pirmais), javax.swing.JLabel.LEFT));
            saturs.add(new javax.swing.JLabel(
                    "Pretinieks — " + otrais.getVards() + " | Dzīvība: "
                            + otrais.getDziviba() + "/" + otrais.getMaksDziviba()
                            + " | Dziedināšanas: " + dziedinasanas[1] + " | Vairogi: " + vairogi[1],
                    getPokemonuAttels(otrais), javax.swing.JLabel.LEFT));

            int darbiba = JOptionPane.showOptionDialog(null, saturs, "Pokémon cīņa",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null, darbibas, darbibas[0]);
            if (darbiba < 0) return null;
            if (darbiba == 3) {
                uzbrucejs.sanemtBojajumus(uzbrucejs.getDziviba());
                break;
            }
            if (darbiba == 1) {
                if (vairogi[speletajaIndekss] == 0) {
                    JOptionPane.showMessageDialog(null, "Vairogi ir beigušies.");
                    continue;
                }
                if (vairogsAktivs[speletajaIndekss]) {
                    JOptionPane.showMessageDialog(null, "Vairogs jau ir sagatavots.");
                    continue;
                }
                vairogi[speletajaIndekss]--;
                vairogsAktivs[speletajaIndekss] = true;
                JOptionPane.showMessageDialog(null, uzbrucejs.getVards()
                        + " sagatavoja vairogu nākamajam uzbrukumam.");
                continue;
            }
            if (darbiba == 2) {
                if (dziedinasanas[speletajaIndekss] == 0) {
                    JOptionPane.showMessageDialog(null, "Dziedināšanas ir beigušās.");
                    continue;
                }
                if (uzbrucejs.getDziviba() == uzbrucejs.getMaksDziviba()) {
                    JOptionPane.showMessageDialog(null, "Pokémon jau ir pilna dzīvība.");
                    continue;
                }
                int vecaDziviba = uzbrucejs.getDziviba();
                uzbrucejs.dziedet(Math.max(1, uzbrucejs.getMaksDziviba() / 4));
                dziedinasanas[speletajaIndekss]--;
                JOptionPane.showMessageDialog(null, uzbrucejs.getVards() + " atguva "
                        + (uzbrucejs.getDziviba() - vecaDziviba) + " dzīvības.");
                continue;
            }

            String ipasaisUzbrukums = "Metāla trieciens";
            if (uzbrucejs instanceof ElektriskaisP) ipasaisUzbrukums = "Elektriskais uzbrukums";
            else if (uzbrucejs instanceof UdensP) ipasaisUzbrukums = "Ūdens uzbrukums";
            else if (uzbrucejs instanceof KlinshuP) ipasaisUzbrukums = "Klinšu uzbrukums";
            String[] uzbrukumi = {"Parasts uzbrukums", ipasaisUzbrukums};
            String uzbrukums = (String) JOptionPane.showInputDialog(null, "Izvēlies uzbrukumu:",
                    "Uzbrukums", JOptionPane.QUESTION_MESSAGE, null, uzbrukumi, uzbrukumi[0]);
            if (uzbrukums == null) continue;

            int vecaDziviba = aizsargs.getDziviba();
            if (vairogsAktivs[aizsargaIndekss]) {
                vairogsAktivs[aizsargaIndekss] = false;
                JOptionPane.showMessageDialog(null, aizsargs.getVards()
                        + " vairogs nobloķēja uzbrukumu!");
            } else if (uzbrukums.equals("Parasts uzbrukums")) {
                uzbrucejs.uzbrukt(aizsargs);
            } else if (uzbrucejs instanceof ElektriskaisP) {
                ((ElektriskaisP) uzbrucejs).elektriskaisUzbrukums(aizsargs);
            } else if (uzbrucejs instanceof UdensP) {
                ((UdensP) uzbrucejs).udensUzbrukums(aizsargs);
            } else if (uzbrucejs instanceof KlinshuP) {
                ((KlinshuP) uzbrucejs).klinsuUzbrukums(aizsargs);
            } else {
                ((MetalaP) uzbrucejs).metalaTrieciens(aizsargs);
            }

            int zaudejums = vecaDziviba - aizsargs.getDziviba();
            String pazinojums = uzbrucejs.getVards() + " izmantoja " + uzbrukums + ".\n";
            if (zaudejums == 0 && aizsargs.irDzivs()) {
                pazinojums += aizsargs.getVards() + " izvairījās no uzbrukuma!";
            } else {
                pazinojums += aizsargs.getVards() + " zaudēja " + zaudejums
                        + " dzīvības.\nAtlikušās dzīvības: " + aizsargs.getDziviba();
            }
            JOptionPane.showMessageDialog(null, pazinojums);
            pirmaisGajiens = !pirmaisGajiens;
        }

        Pokemons uzvaretajs = pirmais.irDzivs() ? pirmais : otrais;
        Pokemons zaudetajs = pirmais.irDzivs() ? otrais : pirmais;
        if (uzvaretajs.irDzivs()) {
            int limeni = (int) (Math.random() * 3) + 1;
            uzvaretajs.attistit(limeni);
            JOptionPane.showMessageDialog(null, uzvaretajs.getVards() + " uzvarēja cīņā un ieguva "
                    + limeni + " līmeni!\nJaunais līmenis: " + uzvaretajs.getLimenis()
                    + "\nDzīvība: " + uzvaretajs.getDziviba() + "/" + uzvaretajs.getMaksDziviba()
                    + "\n" + zaudetajs.getVards() + " noģība.");
        }
        saglabatPokemonus(pokemoni);
        return uzvaretajs.irDzivs() ? uzvaretajs : null;
    }
    private static Pokemons izveletiesPokemonu(ArrayList<Pokemons> pokemoni, Pokemons iznemot, String jautajums) {
        ArrayList<Pokemons> pieejamie = new ArrayList<>();
        for (Pokemons pokemons : pokemoni) {
            if (pokemons != iznemot && pokemons.irDzivs()) pieejamie.add(pokemons);
        }
        String[] izveles = new String[pieejamie.size()];
        for (int i = 0; i < pieejamie.size(); i++) {
            Pokemons pokemons = pieejamie.get(i);
            String veids = getPokemonuVeids(pokemons);
            izveles[i] = (i + 1) + ". " + pokemons.getVards() + " (" + veids + ")";
        }
        String izvele = (String) JOptionPane.showInputDialog(null, jautajums, "Pokémon cīņa",
                JOptionPane.QUESTION_MESSAGE, null, izveles, izveles[0]);
        if (izvele == null) return null;
        for (int i = 0; i < izveles.length; i++) {
            if (izveles[i].equals(izvele)) return pieejamie.get(i);
        }
        return null;
    }
}