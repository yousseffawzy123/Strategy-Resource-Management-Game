import javax.swing.*;
import java.awt.*;

public class ResourceTypes{

  public enum CorResource{
    Minerai_de_fer("Minerai de fer", "Images/Ironeore.png"),
    Charbon("charbon","Images/Coal.png"),
    Or("or","Images/Gold.png"),
    Bois("bois","Images/wood.png"),
    Minerai_de_Cuivre("minerai de cuivre","Images/Copper.png"),
    Pierre("pierre","Images/Stone.png");

    private final String name;
    private final String imagePath;

    CorResource(String name, String imagePath){
      this.name=name;
      this.imagePath=imagePath;
    }
    public String getName(){
    return name;
    }
    public String getImagePath(){
      return imagePath;
    }
    public ImageIcon getImageIcon() {
      ImageIcon icon = new ImageIcon(imagePath);
      Image scaledImage = icon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH); // Resize to 50x50
      return new ImageIcon(scaledImage);
    }
  }
}