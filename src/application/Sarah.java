package application;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Sarah {
	
	private Image imgStage1, imgStage2, imgStage3;
	private ImageView ivNPC;
	private int xPos, yPos;
	
	
	public Sarah()
	{
		imgStage1=new Image("file:Sarah1.gif");
		imgStage2=new Image("file:Sarah2.gif");
		imgStage3=new Image("file:Sarah3.gif");
		
		ivNPC=new ImageView(imgStage1);
		
		xPos=300;
		yPos=500;
		
		ivNPC.setX(xPos);
		ivNPC.setY(yPos);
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
		ivNPC.setX(x);
	}
	
	public void setY(int y)
	{
		yPos=y;
		ivNPC.setY(y);
	}
	
	public ImageView getNode()
	{
		return ivNPC;
	}
	
	public void Stages(int stage)
	{
		if (stage==1)
		{
			ivNPC.setImage(imgStage1);
		}
		else if (stage==2)
		{
			ivNPC.setImage(imgStage2);
		}
		else if (stage==3)
		{
			ivNPC.setImage(imgStage3);
		}
	}
	
	public void Chase(double playerX, double playerY)
	{
		if (playerY != yPos ) 
		{
			if (yPos>playerY )
			{
				yPos-=3;
			}
			
			else if (yPos<playerY)
			{
				yPos+=3;
			}
		}
		
		if (playerX != xPos+6 ) 
		{
			if (xPos+6>=playerX)
			{
				xPos-=3;
			}
			
			else if (xPos+6<=playerX)
			{
				xPos+=3;
			}
		}
		
		else if ((playerX==ivNPC.getX()+6 && playerY==ivNPC.getY()))
		{
			xPos+=0;
			yPos+=0;
		
		}
		
		
		ivNPC.setX(xPos);
		ivNPC.setY(yPos);
	}
	
	

}
