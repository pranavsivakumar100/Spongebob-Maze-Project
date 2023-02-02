import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class MazeProject extends JPanel implements KeyListener, ActionListener
{
	private JFrame frame;
	private int size = 30, width = 1500, height = 1000, level = 1; 
	private char[][] maze;
	private Timer t;
	private MazeElement finish; 
	private Explorer explorer; 
	private Portal portal; 
	private Plankton plankton; 
	private FlyingDutchman flyingDutchman; 
	private KrabbyPatty patty1, patty2, patty3; 
	ArrayList<KrabbyPatty> patties = new ArrayList<KrabbyPatty>(); 
	ArrayList<Integer> blankXCoords = new ArrayList<Integer>();  
	ArrayList<Integer> blankYCoords = new ArrayList<Integer>();  ; 
	boolean gameComplete = false; 
	int nonLevelAbuser = 0; 
	
	public MazeProject(){
		//Maze variables
		setBoard("mazes/maze1.txt");
		frame=new JFrame("Spongebob Maze Game");
		frame.setSize(width,height);
		frame.add(this);
		frame.addKeyListener(this);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		t = new Timer(500, this);  // will trigger actionPerformed every 500 ms
		t.start();
	}

	// All Graphics handled in this method.  Don't do calculations here
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D)g;
		g2.setColor(Color.BLACK);
		g2.fillRect(0,0,frame.getWidth(),frame.getHeight());

		for(int r = 0; r < maze.length; r++) {
			for(int c = 0; c <maze[0].length; c++) {

				g2.setColor(Color.GRAY);
				if (maze[r][c]=='#') {
					g2.fillRect(c*size+size, r*size+size, size, size); //Wall
				} else {
					g2.drawRect(c*size+size, r*size+size, size, size);  //Open
				}
				Location here = new Location(r, c);
				try {
					if (here.equals(finish.getLoc())) {
						g2.drawImage(finish.getImg(), c*size+size, r*size+size, size, size,null, this);
					}
					if (here.equals(explorer.getLoc())) {
						g2.drawImage(explorer.getImg(), c*size+size, r*size+size, size, size,null, this);
					}
					if (here.equals(portal.getLoc())) {
						g2.drawImage(portal.getImg(), c*size+size, r*size+size, size, size,null, this);
					}
					if (here.equals(plankton.getLoc())) {
						g2.drawImage(plankton.getImg(), c*size+size, r*size+size, size, size,null, this);
					}
					if (here.equals(flyingDutchman.getLoc())) {
						g2.drawImage(flyingDutchman.getImg(), c*size+size, r*size+size, size, size,null, this);
					}
					for (KrabbyPatty k : patties) {
						if (here.equals(k.getLoc())) {
							g2.drawImage(k.getImg(), c*size+size, r*size+size, size, size,null, this);
						}
					}
				} catch (NullPointerException e) {};
				
			}
		}		
		if (explorer.intersects(finish)) {
			nonLevelAbuser++; 
			if (nonLevelAbuser == 1) 
				level++; 
			gameComplete = true; 
			switch (level) {
				case 2: 
				nonLevelAbuser = 0; 
				setBoard("mazes/maze2.txt"); 
				break; 

				case 3:
				nonLevelAbuser = 0; 
				setBoard("mazes/maze3.txt"); 
				break;
			}
		}
		switch (level) {
			case 2:
			if (explorer.intersects(portal)) {
				int random = (int)(Math.random()*blankXCoords.size()); 
				int randomX = blankXCoords.get(random), randomY = blankYCoords.get(random); 
				explorer = new Explorer(new Location(randomX, randomY), size);
			}
			if (plankton.intersects(portal)) {
				int random = (int)(Math.random()*blankXCoords.size()); 
				int randomX = blankXCoords.get(random), randomY = blankYCoords.get(random); 
				plankton = new Plankton(new Location(randomX, randomY), size);
			}
			if (explorer.intersects(plankton)) {
				explorer.decreaseLife();
				if (explorer.getLives() == 0) {
					explorer = new Explorer(new Location(1, 1), size); 
				}
			}
			for (int i = 0; i < patties.size(); i++) {
				if (explorer.intersects(patties.get(i))) {
					explorer.increasePattyCount();
					patties.remove(i); 
				}
				if (plankton.intersects(patties.get(i))) {
					plankton.increasePattyCount(); 
					patties.remove(i); 
				}
			}
			break; 

			case 3:
			if (explorer.intersects(portal)) {
				int random = (int)(Math.random()*blankXCoords.size()); 
				int randomX = blankXCoords.get(random), randomY = blankYCoords.get(random); 
				explorer = new Explorer(new Location(randomX, randomY), size);
			}
			if (plankton.intersects(portal)) {
				int random = (int)(Math.random()*blankXCoords.size()); 
				int randomX = blankXCoords.get(random), randomY = blankYCoords.get(random); 
				plankton = new Plankton(new Location(randomX, randomY), size);
			}
			if (flyingDutchman.intersects(portal)) {
				int random = (int)(Math.random()*blankXCoords.size()); 
				int randomX = blankXCoords.get(random), randomY = blankYCoords.get(random); 
				flyingDutchman = new FlyingDutchman(new Location(randomX, randomY), size);
			}
			if (explorer.intersects(plankton) || explorer.intersects(flyingDutchman)) {
				explorer.decreaseLife();
				if (explorer.getLives() == 0) {
					explorer = new Explorer(new Location(1, 1), size); 
				}
			}
			for (int i = 0; i < patties.size(); i++) {
				if (explorer.intersects(patties.get(i))) {
					explorer.increasePattyCount();
					patties.remove(i); 
				}
				if (plankton.intersects(patties.get(i))) {
					plankton.increasePattyCount(); 
					patties.remove(i); 
				}
				if (flyingDutchman.intersects(patties.get(i))) {
					flyingDutchman.increasePattyCount();
					patties.remove(i); 
				}
			}
			break; 
		}
		if (gameComplete) {
			int hor = size;
			int vert = maze.length*size+ (2)*size;
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("LEVEL " + (level - 1) + " COMPLETED!",hor,vert);
		}
		// display stats
		switch (level) {
			case 1:
			int hor = size, vert = 300;
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Steps: " + explorer.getSteps() ,hor,vert);

			//display lives
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Lives: " + explorer.getLives(), hor, vert + 50);

			//display patty count
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Krabby Patty Count: " + explorer.getPattyCount(), hor, vert + 100);
			break; 

			case 2:
			int hor1 = size, vert1 = 300;
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Steps: " + explorer.getSteps() ,hor1,vert1);

			//display lives
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Lives: " + explorer.getLives(), hor1, vert1 + 50);

			//display patty count
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Krabby Patty Count: " + explorer.getPattyCount(), hor1, vert1 + 100);
			break; 

			case 3: 
			int hor2 = size, vert2 = 400;
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Steps: " + explorer.getSteps() ,hor2,vert2);

			//display lives
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Lives: " + explorer.getLives(), hor2, vert2 + 50);

			//display patty count
			g2.setFont(new Font("Arial",Font.BOLD,20));
			g2.setColor(Color.PINK);
			g2.drawString("Krabby Patty Count: " + explorer.getPattyCount(), hor2, vert2 + 100);
			break; 
		}
		
	}


	public void keyPressed(KeyEvent e){
		explorer.move(e.getKeyCode(), maze); 
		// Call explorer method
		repaint();
	}

	/*** empty methods needed for interfaces **/
	public void keyReleased(KeyEvent e){}
	public void keyTyped(KeyEvent e){}

	public void actionPerformed(ActionEvent e) {
		switch (level) {
			case 2:
			plankton.move(0, maze);
			repaint(); 
			break; 

			case 3:
			plankton.move(0, maze); 
			flyingDutchman.move(0, maze); 
			repaint(); 
			break; 
		}
	}

	public void setBoard(String fileName){
		File file = new File(fileName.startsWith("mazes/") ? fileName : ("mazes/" + fileName)); 
		ArrayList<String> initialArray = new ArrayList<String>(); 
		blankXCoords.clear(); 
		blankYCoords.clear(); 
		try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            String text = null, texter = "";
            while ((text = bufferedReader.readLine()) != null) {
				texter += text + " ";
                initialArray.add(text); 
            }
			
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } 
		
		int rowLength = initialArray.size();
		int colLength = initialArray.get(0).length(); 
		char[][] tempArr = new char[rowLength][colLength]; 
		
		for (int i = 0; i < initialArray.size(); i++) {
			for (int j = 0; j < initialArray.get(0).length(); j++) {
				tempArr[i][j] = initialArray.get(i).charAt(j); 
				switch (tempArr[i][j]) {
					case ' ': 
					blankXCoords.add(i); 
					blankYCoords.add(j); 
					break; 

					case 'F':
					finish = new MazeElement(new Location(i, j), size, "assets/finish.png");
					tempArr[i][j] = ' '; 
					break; 

					case 'E':
					explorer = new Explorer(new Location(i, j), size);
					tempArr[i][j] = ' '; 
					break; 

					case 'P':
					portal = new Portal(new Location(i, j), size, "assets/portal.png"); 
					tempArr[i][j] = ' ';
					break; 

					case 'O':
					plankton = new Plankton(new Location(i, j), size); 
					tempArr[i][j] = ' '; 
					break; 

					case 'K':
					patties.add(new KrabbyPatty(new Location(i, j), size, "assets/krabbypatty.png")); 
					tempArr[i][j] = ' '; 
					break; 

					case 'D': 
					flyingDutchman = new FlyingDutchman(new Location(i, j), size); 
					tempArr[i][j] = ' '; 
					break; 
				}
			}
		}
		maze = tempArr;
	}

	public static void main(String[] args){
		MazeProject app = new MazeProject();
	}
}