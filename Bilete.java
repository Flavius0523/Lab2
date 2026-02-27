package Bilete;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Bilete extends JFrame {
    private JPanel contentPane;
    private JTextArea textArea;
    private JLabel lblCounter;
    private JLabel lblProfit;

    public static void main(String[] args) {
        // Incercam sa punem aspectul de Windows ca sa nu arate interfata "old school"
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e) {}
        
        EventQueue.invokeLater(() -> {
            try {
                Bilete frame = new Bilete();
                frame.setVisible(true);
            } catch (Exception e) { e.printStackTrace(); }
        });
    }

    public Bilete() {
        // Setari de baza pentru fereastra
        setTitle("Proiect Design Patterns - Prototype");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 580, 520);
        
        // Am ales BorderLayout pentru ca e mai flexibil decat Absolute Layout
        contentPane = new JPanel(new BorderLayout(15, 15));
        contentPane.setBackground(new Color(240, 242, 245));
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        // Header cu titlu (Background inchis pentru contrast)
        JPanel pnlHeader = new JPanel();
        pnlHeader.setBackground(new Color(33, 37, 41));
        JLabel title = new JLabel("GENERATOR BILETE CONCERT");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        pnlHeader.add(title);
        contentPane.add(pnlHeader, BorderLayout.NORTH);

        // Zona centrala unde se afiseaza log-ul de bilete
        textArea = new JTextArea();
        textArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        textArea.setEditable(false); // Utilizatorul nu poate scrie aici
        contentPane.add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Partea de jos - butoane si statistici
        JPanel pnlFooter = new JPanel(new GridLayout(3, 1, 10, 10));
        pnlFooter.setOpaque(false);

        // Panel pentru butoane (le punem pe un rand)
        JPanel pnlButtons = new JPanel(new GridLayout(1, 2, 20, 0));
        pnlButtons.setOpaque(false);

        JButton btnS = new JButton("Vinde Standard (150 Lei)");
        btnS.setBackground(new Color(225, 245, 254)); // Un albastru deschis
        btnS.addActionListener(e -> updateUI("Standard"));

        JButton btnV = new JButton("Vinde VIP (500 Lei)");
        btnV.setBackground(new Color(255, 249, 196)); // Un galben deschis
        btnV.addActionListener(e -> updateUI("VIP"));

        pnlButtons.add(btnS); pnlButtons.add(btnV);

        // Label-uri pentru numarul de bilete si profit
        lblCounter = new JLabel("Bilete vandute: 0", SwingConstants.CENTER);
        lblProfit = new JLabel("Profit: 0.00 Lei", SwingConstants.CENTER);
        lblProfit.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblProfit.setForeground(new Color(46, 125, 50)); // Culoare verde pentru bani

        pnlFooter.add(pnlButtons);
        pnlFooter.add(lblCounter);
        pnlFooter.add(lblProfit);
        contentPane.add(pnlFooter, BorderLayout.SOUTH);
    }

    // Metoda care face legatura dintre Buton si Logica de Prototype
    private void updateUI(String tip) {
        // Aici apelam clonarea
        Bilet b = BiletRegistry.genereazaBilet(tip);
        
        // Adaugam textul in consola din interfata
        textArea.append("LOG: Bilet generat prin .clone() -> " + b.toString() + "\n");
        
        // Updatam profitul si contorul de jos
        lblCounter.setText("Bilete vandute: " + BiletRegistry.getNumarBilete());
        lblProfit.setText(String.format("Profit: %.2f Lei", BiletRegistry.getProfitTotal()));
    }
}