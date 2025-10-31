package application;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Player {

    private Image imgEast, imgWest, imgNorth, imgSouth, imgIdleDown, imgIdleRight, imgIdleLeft, imgIdleUp, imgDead;
    private ImageView iviewPlayer;
    public boolean isDead, Energy;
    public final static int EAST = 0, WEST = 1, UP = 2, DOWN = 3;
    int dir;
    private double xPos, yPos, width, height;
    boolean collision, coll;
    Timeline clock;
    public int speed, stamina;
    public int score=0;
	private TileManager tm;
	private boolean invert;


    public Player(TileManager tm) {
        imgEast = new Image("file:Right.gif");
        imgWest = new Image("file:Left.gif");
        imgNorth = new Image("file:Up.gif");
        imgSouth = new Image("file:Down.gif");
        imgIdleDown = new Image("file:IdleDown.png");
        imgIdleRight = new Image("file:IdleRight.png");
        imgIdleLeft = new Image("file:IdleLeft.png");
        imgIdleUp = new Image("file:IdleUp.png");

        iviewPlayer = new ImageView(imgIdleDown);

        dir = 5;

        isDead = false;
        
        invert=false;
        
        coll=false;
        
        speed=6;

        iviewPlayer.setX(xPos);
        iviewPlayer.setY(yPos);
        
        stamina=100;
        Energy=true;
        
        clock=new Timeline();
        
        
        this.tm = tm;
        
        collision=false;
    }

    public double getHeight() {
        height = imgEast.getHeight();
        return height;
    }

    public double getWidth() {
        width = imgEast.getWidth();
        return width;
    }

    public int getDirection() {
        return dir;
    }

    public ImageView getNode() {

        if (dir == EAST) {
            iviewPlayer.setImage(imgEast);
        } else if (dir == WEST) {
            iviewPlayer.setImage(imgWest);
        } else if (dir == UP) {
            iviewPlayer.setImage(imgNorth);
        } else if (dir == DOWN) {
            iviewPlayer.setImage(imgSouth);
        } else if (dir == 5) {
            iviewPlayer.setImage(imgIdleDown);
        } else if (dir == 6) {
            iviewPlayer.setImage(imgIdleRight);
        } else if (dir == 7) {
            iviewPlayer.setImage(imgIdleLeft);
        } else {
            iviewPlayer.setImage(imgIdleUp);
        }

        return iviewPlayer;
    }

    public double getX() {
        return xPos;
    }

    public double getY() {
        return yPos;
    }

    //kill the player
    public void killPlayer() {
        iviewPlayer.setImage(imgDead);
        isDead = true;
    }

    //Movement for player
    public void moveEast() {
    	if (invert==false) {
    		dir = EAST;
    		xPos += speed;
    		iviewPlayer.setX(xPos);
    	}
    	else if (invert==true)
    	{//Inverted Movement
    		 dir = WEST;
    	     xPos -= speed;
    	     iviewPlayer.setX(xPos);
    	}
    	
    	
  
    }

    public void moveWest() {
    	if (invert==false) {
    		
    		dir = WEST;
    		xPos -= speed;
        	iviewPlayer.setX(xPos);
    	}
    	else if (invert==true)
    	{//Inverted Movement
    		 dir = EAST;
    	     xPos += speed;
    	     iviewPlayer.setX(xPos);
    	}
    	

    }

    public void moveUp() {
    	if (invert==false)
    	{
    		dir = UP;
    		yPos -= speed;
    		iviewPlayer.setY(yPos);
    		
    	}
    	else if (invert==true)
    	{//Inverted Movement
    		 dir = DOWN;
    	     yPos += speed;
    	     iviewPlayer.setY(yPos);
    	}
 
    }

    public void moveDown() {
    	if (invert==false) {

    		
    		dir = DOWN;
    		yPos += speed;
    		iviewPlayer.setY(yPos);
    	}
    	else if (invert==true)
    	{//Inverted Movement
    		
    		 dir = UP;
    	     yPos -= speed;
    	     iviewPlayer.setY(yPos);
    	}
    	
        
    }

    public void setDir(int dir) {
        this.dir = dir;
    }
    
    public int getDir()
    {
    	return dir;
    }

    public void setLocation(double x, double y) {
        if (isDead == false) {
            xPos = x;
            yPos = y;

            iviewPlayer.setX(xPos);
            iviewPlayer.setY(yPos);
        }
    }
    
    public void setSpeed(int speed)
    {
    	this.speed=speed;
    	
    }
    
    public int getSpeed()
    {
    	return speed;
    }

    public void setX(double x) {
        xPos = x;
        iviewPlayer.setX(xPos);
    }

    public void setY(double y) {
        yPos = y;
        iviewPlayer.setY(yPos);  
    }

    public ImageView getImageView() 
    {
        return iviewPlayer;
    }
    
 // Collision detection method
    public void Collisions(Pane root) {
    	if (coll==false) {
    	 for (int i = 0; i < tm.xCords.size(); i++) {
    	        int tileX = tm.xCords.get(i) * tm.gp.tileSize; // Multiply by tile size for accurate collision
    	        int tileY = tm.yCords.get(i) * tm.gp.tileSize; // Multiply by tile size for accurate collision

    	        // Check for collision with the player's bounding box
    	        if (xPos < tileX + tm.gp.tileSize && xPos + 30 > tileX && yPos < tileY + tm.gp.tileSize && yPos + 40 > tileY) {
    	            
    	            // Revert to the previous position to prevent movement into the tile
    	        	if (dir == EAST) {
    	                xPos -= speed;
    	            } 
    	        	
    	        	else if (dir == WEST) {
    	                xPos += speed;
    	            } 
    	        	
    	        	else if (dir == UP) {
    	                yPos += speed;
    	            } 
    	        	
    	        	else if (dir == DOWN) {
    	                yPos -= speed;
    	            }
    	            
    	            // Set the player's position
    	            iviewPlayer.setX(xPos);
    	            iviewPlayer.setY(yPos);

    	        }
    	    }
    	 
    	 for (int i=0; i<tm.lootImg.size();i++)
    	 if (iviewPlayer.getBoundsInParent().intersects(tm.lootImg.get(i).getBoundsInParent()))
    		{
    		 	score++;
    		 	tm.lootImg.get(i).setX(-100);
    		}
    	
    	}
    
    }
    
    public int getScore()
    {
    	return score;
    }
    
    public void setScore(int score)
    {
    	this.score=score;
    }
    
    public void setColl()
    {
    	coll=true;
    }
    
    public void CollisionsStart()
    {
    	if (dir == EAST) {
            xPos -= speed;
        } 
    	
    	else if (dir == WEST) {
            xPos += speed;
        } 
    	
    	else if (dir == UP) {
            yPos += speed;
        } 
    	
    	else if (dir == DOWN) {
            yPos -= speed;
        }
    	
    	iviewPlayer.setX(xPos);
    	iviewPlayer.setY(yPos);
    }
    
    
    
    public void InvertControls(boolean invert)
    {
    	this.invert=invert;
    	
    }
    
   
   
    
    
}
