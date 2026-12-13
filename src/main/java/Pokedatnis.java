import javax.swing.JOptionPane;

public class Pokedatnis {

    public static void main(String[] args) {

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
                JOptionPane.showMessageDialog(null, "Pokémon izveide tiks pievienota nākamajā solī.");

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
