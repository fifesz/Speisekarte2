import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Speisekarte2 extends JFrame {

    private JComboBox<String> cbHauptgericht;
    private JList<String> listBeilagen;
    private JButton btnBestellen;

    public Speisekarte2() {
        setTitle("Elektronische Speisekarte");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 250);
        setLayout(new BorderLayout(10, 10));

        // ======= Hauptgericht (Kombinationsfeld) =======
        JPanel panelHauptgericht = new JPanel(new FlowLayout());
        panelHauptgericht.setBorder(BorderFactory.createTitledBorder("Hauptgericht"));

        String[] hauptgerichte = {"Pizza Margherita", "Spaghetti Bolognese", "Lasagne"};
        cbHauptgericht = new JComboBox<>(hauptgerichte);
        panelHauptgericht.add(cbHauptgericht);

        // ======= Beilagen (Listenfeld) =======
        JPanel panelBeilagen = new JPanel(new BorderLayout());
        panelBeilagen.setBorder(BorderFactory.createTitledBorder("Beilage"));

        String[] beilagen = {"Gemischter Salat", "Pommes Frites", "Knoblauchbrot"};
        listBeilagen = new JList<>(beilagen);
        listBeilagen.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Nur eine Beilage möglich
        panelBeilagen.add(new JScrollPane(listBeilagen), BorderLayout.CENTER);

        // ======= Button =======
        btnBestellen = new JButton("Bestellung anzeigen");
        btnBestellen.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                zeigeBestellung();
            }
        });

        // ======= Layout zusammensetzen =======
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(panelHauptgericht);
        centerPanel.add(panelBeilagen);

        add(centerPanel, BorderLayout.CENTER);
        add(btnBestellen, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void zeigeBestellung() {
        // Hauptgericht
        String hauptgericht = (String) cbHauptgericht.getSelectedItem();

        // Beilage (kann null sein)
        String beilage = listBeilagen.getSelectedValue();
        if (beilage == null) {
            beilage = "Keine Beilage";
        }

        // Dialogausgabe
        String nachricht = String.format(
                "Ihre Bestellung:\n\nHauptgericht: %s\nBeilage: %s",
                hauptgericht, beilage);

        JOptionPane.showMessageDialog(this, nachricht,
                "Bestellung", JOptionPane.INFORMATION_MESSAGE);
    }
}