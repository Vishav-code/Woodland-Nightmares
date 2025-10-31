package application;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Bounds;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import java.util.Random;

//Angel Class
public class TheAngel extends Enemy {
    private boolean controlsInverted;
    private boolean playerTooClose;
    private boolean fleeing;
    private int fleeingSpeed;
    private Timeline clock2;
    public final static int EAST = 0;
	public final static int WEST = 1; 
	public final static int NORTH = 2;
	public final static int SOUTH = 3; 
    Player player;
    private int dir;
    private Image imgHouse=new Image("file:HomeBase.png");

    public TheAngel(double x, double y, Player player) {
        super();
        
        //Constructor initialize default values
        imgEast = new Image("file:TheAngel1.gif");
        dir=EAST;
        imageView = new ImageView(imgEast);
        imageView.setX(x);
        imageView.setY(y);
        
        xPos=(int)imageView.getX();
        yPos=(int)imageView.getY();
        
       //Invert controls for player
        controlsInverted = false;
        playerTooClose = false;
        fleeing = false;
        fleeingSpeed = 4; // Adjust as needed
        gazeBounds = new Rectangle(x - 100, y - 100, 200, 200);
        proximityBounds = new Rectangle(x - 100, y - 100, 350, 350);
        
        this.player = player;

    }

    //chases the player!
    @Override
    public void chase(double playerX, double playerY) {
    	proximityBounds.setX(imageView.getX());
    	proximityBounds.setY(imageView.getY());
        if (fleeing) {
            // Flee from the player
            flee(playerX, playerY);
        } else {
            // Check if the player is in the gaze or proximity bounds
            playerTooClose = player.getNode().getBoundsInParent().intersects(proximityBounds.getBoundsInParent());
            if (playerTooClose) {
                // Invert controls
            	proximityBounds.setX(-500);
                controlsInverted = true;
                invertControls(true);
            }
        
            //Player touches angel, the controls go back to normal
            if (player.getNode().getBoundsInParent().intersects(imageView.getBoundsInParent()))
            {
            	controlsInverted=false;
            	invertControls(false);
            	imageView.setX(4000);
            	fleeing=true;
            }
            
            if (controlsInverted==true)
            {
            	KeyFrame kfAngelRoam=new KeyFrame(Duration.millis(7000), new
    					EventHandler<ActionEvent>() {
    				public void handle(ActionEvent e) {
    					
    					controlsInverted=false;
    					 invertControls(false);
    					
    				}	
    	});
    			clock2=new Timeline(kfAngelRoam);
    			clock2.setCycleCount(1);
    			clock2.play();
            }
            
        }
       
    }
    

    
    public ImageView getNode() {
        return imageView;
    }
    
    //Roams around when nothing happens
    public void Roam(double imgWidth, double imgHeight)
    {
    	if (dir==EAST)
		{
			if (xPos>=imgWidth+imgEast.getWidth())
			{
				xPos+=0;
				imageView.setX(xPos);
			}
			else
			{
			xPos+=1;
			imageView.setX(xPos);
			}
		}
		else if (dir==WEST)
		{
			if (xPos<=0)
			{
				xPos+=0;
				imageView.setX(xPos);
			}
			else 
			{
			xPos-=1;
			imageView.setX(xPos);
			}
		}
		else if (dir==NORTH)
		{
			if (yPos<=0)
			{
				yPos+=0;
				imageView.setY(yPos);
			}
			else
			{
			yPos-=1;
			imageView.setY(yPos);
			}
		}
		else if (dir==SOUTH)
		{
			if (yPos>=imgHeight+imgEast.getHeight())
			{
				yPos+=0;
				imageView.setY(yPos);
			}
			else
			{
				yPos+=1;
				imageView.setY(yPos);
			}
		}
		else if (dir==4)
		{
			xPos+=0;
			yPos+=0;
			imageView.setX(xPos);
			imageView.setY(yPos);
		}
		
    	
    	proximityBounds.setX(imageView.getX());
    	proximityBounds.setY(imageView.getY());
    }

    //Runs away from player
    private void flee(double playerX, double playerY) {
    	 double deltaX = playerX - imageView.getX();
    	    double deltaY = playerY - imageView.getY();

    	    // Calculate the distance squared without 
    	    double distanceSquared = deltaX * deltaX + deltaY * deltaY;

    	    if (distanceSquared > 0) {
    	        // Calculate the inverse distance
    	        double inverseDistance = 1 / distanceSquared;

    	        //vector to get the direction
    	        double scale = fleeingSpeed * inverseDistance;
    	        double xMove = deltaX * scale;
    	        double yMove = deltaY * scale;

    	        if (xMove >= 0 && xMove + imageView.getBoundsInParent().getWidth() <=imgHouse.getWidth() &&
    	                yMove >= 0 && yMove + imageView.getBoundsInParent().getHeight() <= imgHouse.getHeight()) {
    	                // Move away from the player only if within bounds
    	                imageView.setX(xMove);
    	                imageView.setY(yMove);
    	            }
    	    }
    }

    private void invertControls(boolean invert) {
    	if (player != null) {
            player.InvertControls(invert);
        }
    }

	@Override
	protected void setDir(int dir) {
		
		this.dir=dir;
	}
}


