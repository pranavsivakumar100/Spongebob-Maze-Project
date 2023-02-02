import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.awt.image.*;
import javax.imageio.ImageIO;

public class KrabbyPatty extends MazeElement{
    private Location loc; 
    private int size; 
    private BufferedImage image; 

    public KrabbyPatty(Location loc, int size) {
		super(loc, size); 
        this.loc = loc; 
        this.size = size; 
        try {  // Loads a placeholder image
			image = ImageIO.read(new File("assets/blank.png"));
		} catch (IOException e) {
			System.out.println("Placeholder krabby not loaded");
		}
    }

    public KrabbyPatty(Location loc, int size, String imgString) {
		super(loc, size, imgString); 
		this.loc = loc; 
		this.size = size;
		try {
			image = ImageIO.read(new File(imgString));
		} catch (IOException e) {
            e.printStackTrace();
			System.out.println("Krabby Patty not loaded");
		}
	}

    public BufferedImage getImg() {
		return image;
	}

	public Location getLoc() {
		return loc;
	}

	public int getSize() {
		return size;
	}

	public boolean intersects(KrabbyPatty other) {

		return this.loc.equals(other.loc);
	}

	public void move(int key, char[][] maze) {} // DOES NOTHING BY DEFAULT COMPLETE FOR MOVING ELEMENTS
}
