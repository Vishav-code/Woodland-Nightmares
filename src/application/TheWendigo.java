package application;

import java.util.Random;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class TheWendigo extends Enemy{
	
	//global variables
	private int width, height, dir, facing;
	private  Image imgEast, imgWest, imgIdle, imgRoar;
	private ImageView imageView;
	private boolean dead;
	public final static int EAST = 0;
	public final static int WEST = 1; 
	public final static int NORTH = 2;
	public final static int SOUTH = 3; 
	private int xPos, yPos;
	private boolean Found=false;
	private boolean GameOver=false;
	
	
	Random rnd;
	Timeline clock;
	KeyFrame kf;
	Rectangle det;
	
	public TheWendigo()
	{
		super();
		//Images for dead and alive, East and West
		imgEast= new Image("file:WendigoIdle.gif");
		imgWest= new Image("file:WendigoWalkLeft1.gif");
		imgIdle= new Image("file:WendigoWalkRight1.gif");
		imgRoar=new Image("file:WendigoRoar1.gif");
		
		//ImageView
		imageView=new ImageView(imgIdle);
		
		//Dead player boolean
		dead=false;
		
		//starting direction
		dir=EAST;
		
		//starting x and y position
		xPos=3000;
		yPos=3000;
		imageView.setX(xPos);
		imageView.setY(yPos);
		
		//height and width of Clown
		height=(int) imgIdle.getHeight();
		width=(int) imgIdle.getWidth();
		
		//Random
		rnd=new Random();
		
	}
	
	//set x with passed in value
	public void setX(int x) 
	{
		xPos=x;
		imageView.setX(xPos);
	}
	
	//set y with passed in value
	public void setY(int y) 
	{
		yPos=y;
		imageView.setY(yPos);
	}
	
	//get the current x value
	public int getX() 
	{
		return xPos;
	}
	
	//get the current y value
	public int getY() 
	{
		return yPos;
	}
	
	//Move left or right and change the image accordingly
	public void Roam(double imgWidth, double imgHeight) 
	{	
					
		if (dir==EAST)
		{
			if (xPos>=imgWidth+imgIdle.getWidth())
			{
				xPos+=0;
				imageView.setX(xPos);
			}
			else
			{
			imageView.setImage(imgEast);
			xPos+=0.5;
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
			imageView.setImage(imgWest);
			xPos-=0.5;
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
			imageView.setImage(imgEast);
			yPos-=0.5;
			imageView.setY(yPos);
			}
		}
		else if (dir==SOUTH)
		{
			if (yPos>=imgHeight+imgIdle.getHeight())
			{
				yPos+=0;
				imageView.setY(yPos);
			}
			else
			{
				imageView.setImage(imgWest);
				yPos+=0.5;
				imageView.setY(yPos);
			}
		}
		else if (dir==4)
		{
			xPos+=0;
			yPos+=0;
			imageView.setX(xPos);
			imageView.setY(yPos);
			imageView.setImage(imgIdle);
		}
		
		
	}
	
	
	public void Idle()
	{
		imageView.setImage(imgIdle);
		xPos=0;
		yPos=0;
		System.out.print("IDLE");
	}
	
	public void setDir(int dir)
	{
		this.dir=dir;
	}
	
	public int getDir()
	{
		return dir;
	}
	
	
	//chase the player
	public void chase(double playerY, double playerX) 
	{
		if (playerY != yPos+260) 
		{
			if (yPos+60>playerY)
			{
				yPos-=6.1;
			}
			
			else if (yPos+60<playerY)
			{
				yPos+=6.1;
			}
		}
		
		if (playerX != xPos+100) 
		{
			if (xPos+100>=playerX)
			{
				imageView.setImage(imgWest);
				xPos-=6.1;
			}
			
			else if (xPos+100<=playerX)
			{
				imageView.setImage(imgEast);
				xPos+=6.1;
			}
		}
		
		if (playerX==imageView.getX()+100 && playerY==imageView.getY()+60)
		{
			xPos+=0;
			yPos+=0;
		}
		
		
		imageView.setX(xPos);
		imageView.setY(yPos);
		
	}
	
	public ImageView getNode()
	{
		return imageView;
	}
	
	public void roar()
	{
		imageView.setImage(imgRoar);
	}
	
	public int getHeight()
	{
		return height;
	}
	
	public int getWidth()
	{
		return width;
	}
}
