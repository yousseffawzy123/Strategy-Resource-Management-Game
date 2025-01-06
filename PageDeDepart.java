import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;

public class PageDeDepart extends JFrame {
    private JLabel backgroundLabel;
    private ImageIcon backgroundIcon;

    public PageDeDepart() {

        setTitle("Page de Départ - Jeu Ressources");
        setSize(700, 700); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        
        backgroundIcon = new ImageIcon("Images/background.jpeg");
        backgroundLabel = new JLabel(backgroundIcon);
        backgroundLabel.setLayout(new BorderLayout()); 
        add(backgroundLabel);

        
        JLabel titleLabel = new JLabel("JEU POO");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36)); 
        titleLabel.setForeground(Color.BLACK); 
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setVerticalAlignment(SwingConstants.TOP);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 0, 20, 0)); 
        backgroundLabel.add(titleLabel, BorderLayout.NORTH);
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 20, 20)); 
        buttonPanel.setOpaque(false); 

        JButton nouvellePartieButton = new JButton("Nouvelle Partie");
        nouvellePartieButton.setFont(new Font("Arial",Font.BOLD,20));
        nouvellePartieButton.setForeground(Color.WHITE);
        nouvellePartieButton.setFocusPainted(false);
        nouvellePartieButton.setBackground(new Color(34,139,34));
        nouvellePartieButton.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));
        nouvellePartieButton.addActionListener((ActionEvent e) -> {
            dispose(); 
            SwingUtilities.invokeLater(() -> {
                JFrame jeuFrame = new JFrame("Jeu Ressources");
                jeuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                jeuFrame.setSize(700, 700);
                Jeu jeu = new Jeu(); 
                jeuFrame.add(jeu);
                jeuFrame.setVisible(true);
            });
        });


        JButton sauvegardes = new JButton("Parties sauvegarder");
        sauvegardes.setFont(new Font("Arial",Font.BOLD,20));
        sauvegardes.setForeground(Color.WHITE);
        sauvegardes.setFocusPainted(false);
        sauvegardes.setBackground(new Color(34,139,34));
        sauvegardes.setBorder(BorderFactory.createEmptyBorder(10,30,10,30));
        sauvegardes.addActionListener((ActionEvent e) -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Sélectionner une sauvegarde");
            fileChooser.setCurrentDirectory(new File("."));
            int result = fileChooser.showOpenDialog(this);
        
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                if (selectedFile.exists() && selectedFile.getName().endsWith(".txt")) {
                    Carte loadedCarte = new Carte(20, 20);
                    Joueur loadedJoueur = new Joueur(20, 20);
                    Sauvegarde sauvegarde = new Sauvegarde(loadedCarte, loadedJoueur);
                    sauvegarde.loadGame(selectedFile.getAbsolutePath());
                    Jeu jeu = new Jeu();
                    jeu.setCarte(loadedCarte);
                    jeu.setJoueur(loadedJoueur);
        
                    JFrame jeuFrame = new JFrame("Jeu Ressources");
                    jeuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                    jeuFrame.add(jeu);
                    jeuFrame.setSize(800, 800);
                    jeuFrame.setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Fichier invalide ou introuvable.", "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        JButton quitterButton = new JButton("Quitter");
        quitterButton.setFont(new Font("Arial",Font.BOLD,20));
        quitterButton.setForeground(Color.WHITE);
        quitterButton.setFocusPainted(false);
        quitterButton.setBackground(new Color(178, 34, 34)); 
        quitterButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        quitterButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(nouvellePartieButton);
        buttonPanel.add(quitterButton);
        buttonPanel.add(sauvegardes);
        JPanel centeredPanel = new JPanel(new GridBagLayout()); 
        centeredPanel.setOpaque(false); 
        centeredPanel.add(buttonPanel);
        backgroundLabel.add(centeredPanel, BorderLayout.CENTER);


    }
   
}
