import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Okno extends JFrame {
    private ZarzadcaGry zarzadca;
    private JLabel tasmociag;
    private JLabel status;
    private JProgressBar[] paskiZapelnienia;

    public Okno() {
        zarzadca = new ZarzadcaGry();
        setTitle("Gra - sortuj smieci");
        setSize(900, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelGorny = new JPanel();
        tasmociag = new JLabel("", SwingConstants.CENTER);
        tasmociag.setFont(new Font("JetBrainsMono", Font.BOLD, 18));
        panelGorny.add(tasmociag);

        JButton przyciskRozdziel = new JButton("Rozłóż na części");
        przyciskRozdziel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                zarzadca.rozdzielAktualnySmiec();
                odswiezWidok();
            }
        });
        panelGorny.add(przyciskRozdziel);
        add(panelGorny, BorderLayout.NORTH);

        JPanel panelKoszy = new JPanel(new GridLayout(1, 5, 10, 10));
        String[] sciezkiObrazkow = {
                "obrazy/plastik.png",
                "obrazy/papier.png",
                "obrazy/szklo.png",
                "obrazy/bio.png",
                "obrazy/zmieszane.png"
        };
        paskiZapelnienia = new JProgressBar[5];

        for (int i = 0; i < 5; i++) {
            final int numerKosza = i;
            JPanel kolumnaKosza = new JPanel(new BorderLayout(5, 5)); // przeniesione do środka pętli

            JButton przycisk = new JButton(new ImageIcon(sciezkiObrazkow[i]));
            przycisk.setContentAreaFilled(false);
            przycisk.setBorderPainted(false);
            przycisk.setFocusPainted(false);
            przycisk.setCursor(new Cursor(Cursor.HAND_CURSOR));
            przycisk.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    zarzadca.sortowanieSmieci(numerKosza);
                    odswiezWidok();

                    if (zarzadca.kosze[numerKosza].poziomZapelnienia >= 100) {
                        JOptionPane.showMessageDialog(
                                Okno.this,
                                "Kosz na " + zarzadca.kosze[numerKosza].rodzaj + " jest pełny (100%)",
                                "Uwaga",
                                JOptionPane.WARNING_MESSAGE
                        );
                    }
                }
            });

            JProgressBar pasek = new JProgressBar(0, 100);
            pasek.setValue(0);
            pasek.setStringPainted(true);
            paskiZapelnienia[i] = pasek;

            kolumnaKosza.add(przycisk, BorderLayout.CENTER);
            kolumnaKosza.add(pasek, BorderLayout.SOUTH);
            panelKoszy.add(kolumnaKosza);
        }
        add(panelKoszy, BorderLayout.CENTER);

        JPanel panelDolny = new JPanel();
        status = new JLabel("Stan gry: Rozpoczęto rozgrywkę");
        panelDolny.add(status);
        add(panelDolny, BorderLayout.SOUTH);

        odswiezWidok();
        setVisible(true);
    }

    private void odswiezWidok() {

        if (!zarzadca.tasmociag.isEmpty()) {
            Smiec aktualny = zarzadca.tasmociag.get(0);
            tasmociag.setText("Aktualny odpad: " + aktualny.nazwa +
                    " | Czy brudny: " + (aktualny.czyBrudny ? "TAK" : "NIE") +
                    " | Czy złożony: " + (aktualny.czyZlozony ? "TAK" : "NIE"));
        } else {
            tasmociag.setText("Wszystkie śmieci zostały posortowane.");
        }

        String tesktStatusu = "Czystość:";
        for(int i =0; i< zarzadca.kosze.length;i++){
            Kosz k = zarzadca.kosze[i];
            tesktStatusu += k.rodzaj+": " + k.poziomCzystosci + "% | ";
            paskiZapelnienia[i].setValue((int) k.poziomZapelnienia);
        }
        status.setText(tesktStatusu);
    }

    public static void main(String[] args) {
        new Okno();
    }
}