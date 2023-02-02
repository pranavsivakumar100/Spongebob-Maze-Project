import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.awt.image.*;
import javax.imageio.ImageIO; 

public class Explorer extends MazeElement {
    private int direction, steps, lives, pattyCount;   
    public static final String[] imageNames = {"assets/characterUp.png", "assets/characterRight.png", "assets/characterDown.png", "assets/characterLeft.png"};
    private BufferedImage[] images; 

    public Explorer(Location location, int size) {
        super(location, size); 
        direction = 1; 
        steps = 0; 
        lives = 3; 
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
        if (key == 39 || key == 68) { // right arrow/d key, so rotate 90 degrees right
            if (direction < 3) {
                direction++; 
            } else {
                direction = 0; 
            }
        }
        if (key == 37 || key == 65) { // left arrow or a key
            if (direction < 1) {
                direction = 3;  
            } else {
                direction--; 
            }
        }
        //w = 87 d = 68 s = 83 a = 65
        if (key == 38 || key == 87) { //up arrow move 
            int row = getLoc().getRow(), col = getLoc().getCol(); 
            if (direction == 1) {
                if (col + 1 < maze[row].length && maze[row][col+1] == ' ') { // col exists and open
                    steps++; 
                    getLoc().increaseCol(1);
                }
            } else if (direction == 2) {
                if (row + 1 < maze.length && maze[row+1][col] == ' ') {
                    steps++; 
                    getLoc().increaseRow(1); 
                }
            } else if (direction == 3) {
                if (col - 1 < maze[row].length && maze[row][col-1] == ' ') {
                    steps++; 
                    getLoc().increaseCol(-1); 
                }
            } else if (direction == 0) {
                if (row - 1 < maze.length && maze[row-1][col] == ' ') {
                    steps++; 
                    getLoc().increaseRow(-1); 
                }
            }
        }
    }

    public int getSteps() {
        return steps; 
    }

    public int getLives() {
        return lives; 
    }

    public void decreaseLife() {
        lives--; 
    }

    public int getPattyCount() {
        return pattyCount; 
    }

    public void increasePattyCount() {
        pattyCount++; 
    }
    
    public BufferedImage getImg() {
        return images[direction]; 
    }
}
