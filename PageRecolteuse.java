import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class PageRecolteuse extends JFrame {
    public PageRecolteuse(Recolteuse recolteuse) {
        setTitle("Inventaire de la Recolteuse");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JTextArea inventoryArea = new JTextArea();
        inventoryArea.setEditable(false);

        StringBuilder inventoryText = new StringBuilder("Contenu de la Recolteuse :\n");
        for (Map.Entry<Object, Integer> entry : recolteuse.getInventaire().entrySet()) {
            inventoryText.append(entry.getKey().toString())
                         .append(" : ")
                         .append(entry.getValue())
                         .append("\n");
        }
        inventoryArea.setText(inventoryText.toString());
        add(new JScrollPane(inventoryArea), BorderLayout.CENTER);

        setVisible(true);
    }
}

