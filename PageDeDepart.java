import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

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

        
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                redimensionnerImage();
            }
        });

        
        JLabel titleLabel = new JLabel("JEU POO");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36)); 
        titleLabel.setForeground(Color.BLACK); 
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setVerticalAlignment(SwingConstants.TOP);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(50, 0, 20, 0)); 
        backgroundLabel.add(titleLabel, BorderLayout.NORTH); 

        // Panneau transparent pour contenir les boutons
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


        JButton quitterButton = new JButton("Quitter");
        quitterButton.setFont(new Font("Arial",Font.BOLD,20));
        quitterButton.setForeground(Color.WHITE);
        quitterButton.setFocusPainted(false);
        quitterButton.setBackground(new Color(178, 34, 34)); 
        quitterButton.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        quitterButton.addActionListener(e -> System.exit(0));

        
        buttonPanel.add(nouvellePartieButton);
        buttonPanel.add(quitterButton);

        
        JPanel centeredPanel = new JPanel(new GridBagLayout()); 
        centeredPanel.setOpaque(false); 
        centeredPanel.add(buttonPanel);
        backgroundLabel.add(centeredPanel, BorderLayout.CENTER);

    
        redimensionnerImage();
    }

    private void redimensionnerImage() {
        int width = getWidth();
        int height = getHeight();
        Image scaledImage = backgroundIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        backgroundLabel.setIcon(new ImageIcon(scaledImage));
    }

    
}
