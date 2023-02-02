import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.awt.image.*;
import javax.imageio.ImageIO; 

public class FlyingDutchman extends MazeElement {
    private int direction, steps, pattyCount; 
    public static final String[] imageNames = {"assets/dutchmanUp.png", "assets/dutchmanRight.png", "assets/dutchmanDown.png", "assets/dutchmanLeft.png"};
    private BufferedImage[] images; 

    public FlyingDutchman(Location location, int size) {
        super(location, size); 
        direction = 1; 
        steps = 0; 
        pattyCount = 0; 
        images = new BufferedImage[imageNames.length]; 

        for (int i = 0; i < images.length; i++) {
            try {
                images[i] = (ImageIO.read(new File(imageNames[i]))); 
            } catch (Exception e) {
                e.printStackTrace(); 
            }
        }
    }

    @Override
    public void move(int key, char[][] maze) {
        int row = getLoc().getRow(), col = getLoc().getCol(); 
        boolean ifMoved = false; 
        while (!ifMoved) {
            direction = (int)(Math.random()*4); 
            switch (direction) {
                case 0:
                if (row > 0 && maze[row-1][col] == ' ') {
                    getLoc().increaseRow(-1);
                    ifMoved = true; 
                }
                break; 

                case 1:
                if (col < maze[0].length - 1 && maze[row][col + 1] == ' ') {
                    getLoc().increaseCol(1);
                    ifMoved = true; 
                }  
                break; 

                case 2:
                if (row < maze.length - 1 && maze[row+1][col] == ' ') {
                    getLoc().increaseRow(1); 
                    ifMoved = true; 
                }
                break; 

                case 3:
                if (col > 0 && maze[row][col-1] == ' ') {
                    getLoc().increaseCol(-1);
                    ifMoved = true; 
                }
                break; 
            }
        }
    }

    public int getSteps() {
        return steps; 
    }

    public BufferedImage getImg() {
        return images[direction]; 
    }

    public int getPattyCount() {
        return pattyCount; 
    }

    public void increasePattyCount() {
        pattyCount++; 
    }
}
