package application;

import java.util.Random;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Micheal extends Enemy{
	
	private  Image imgEast, imgWest, imgFlash;
	private ImageView imageView;
	
	private int xPos, yPos, dir;
	
	public final static int EAST = 0;
	public final static int WEST = 1; 
	public final static int NORTH = 2;
	public final static int SOUTH = 3; 
	
	EnvironmentManager em;
	boolean Appear;
	
	Random rnd;
	
	public Micheal(EnvironmentManager em)
	{
		super();
		imgEast=new Image("file:MichealRunRight.gif");
		imgWest=new Image("file:MichealRunLeft.gif");
		imgFlash=new Image("file:michealFlash.gif");
		
		rnd=new Random();
		
		imageView=new ImageView(imgEast);
		
		Appear=false;
		jumpscare=false;
		
		imageView.setX(-300);
		
		dir=EAST;
		
		this.em=em;
		
	}
	
	public int getX()
	{
		return xPos;
	}
	
	public int getY()
	{
		return yPos;
	}
	
	public void setX(int x)
	{
		xPos=x;
		imageView.setX(x);
	}
	
	public void setY(int y)
	{
		yPos=y;
		imageView.setY(y);
	}
	
	public ImageView getNode()
	{
		return imageView;
	}
	
	public boolean isComing()
	{
		Appear=true;
		return Appear;
		
	}
	
	public void chase(double playerX, double playerY)
	{
		
			if (playerY != yPos &&Appear==true) 
			{
				if (yPos>playerY )
				{
					yPos-=3;
				}
				
				else if (yPos<playerY&&Appear==true)
				{
					yPos+=3;
				}
			}
			
			if (playerX != xPos+6 &&Appear==true) 
			{
				if (xPos+6>=playerX)
				{
					imageView.setImage(imgWest);
					xPos-=3;
				}
				
				else if (xPos+6<=playerX&&Appear==true)
				{
					imageView.setImage(imgEast);
					xPos+=3;
				}
			}
			
			else if ((playerX==imageView.getX()+6 && playerY==imageView.getY()))
			{
				xPos+=0;
				yPos+=0;
				
				System.out.println("STOOP");
			}
			
			
			imageView.setX(xPos);
			imageView.setY(yPos);
			
		 
	}
	
	public boolean FLASH()
	{
		if (em.rect.getBoundsInParent().intersects(imageView.getBoundsInParent()))
		{
			if (imageView.getX()+10<=em.rect.getX()+em.rect.getWidth() && imageView.getX()+10>=em.rect.getX())
			{
				xPos+=0;
				yPos+=0;
				imageView.setImage(imgFlash);
				Appear=false;
			}
			if (imageView.getX()+imgEast.getWidth()<=em.rect.getX()+em.rect.getWidth() && imageView.getX()+imgEast.getWidth()>=em.rect.getX())
			{
				xPos+=0;
				yPos+=0;
				imageView.setImage(imgFlash);
				Appear=false;
			}
			
			if(dir==NORTH || dir==SOUTH)
			{
				xPos+=0;
				yPos+=0;
				imageView.setImage(imgFlash);
				Appear=false;
			}
			
		}
		else
		{
			Appear=true;
		}
		return Appear;
		
	}
	
	public boolean SCARE(ImageView player)
	{
		if (player.getBoundsInParent().intersects(imageView.getBoundsInParent()))
		{
			jumpscare=true;
		}
		
		return jumpscare;
	}

	@Override
	protected void setDir(int nextInt) {
		// TODO Auto-generated method stub
		
	}
	
	

}
