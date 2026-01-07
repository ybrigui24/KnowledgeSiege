package shotbox;

import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import characters.Keeper;

/**
 * a child class of ShotBox representing a piece of information.
 */
public class InfoBox extends ShotBox {
	
	private Image image ;

	public InfoBox(Keeper keeper, String text) {
        super(keeper, text);
        try {
			image = ImageIO.read(new File("data/images/InfoBox.png")).getScaledInstance(WIDTH, HEIGHT, Image.SCALE_SMOOTH);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
	
	public void draw(Graphics g) {
    	g.drawImage(image, x, y, null);
    	}
	
	
	
	
	
	

}
