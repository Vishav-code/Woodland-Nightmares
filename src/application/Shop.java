package application;

import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public class Shop {

	private int coins, stage;
	private boolean check=false;
	
	 Rectangle shop=new Rectangle();
	
	
	public boolean Check(ImageView player)
	{
		shop.setWidth(200);
		shop.setHeight(200);
		shop.setX(600);
		shop.setY(400);
		
		if (player.getBoundsInParent().intersects(shop.getBoundsInParent()))
		{
		check =true;
		}
		return check;
	}
	
	public Rectangle getNode()
	{
		return shop;	
	}
	
	
	
	

}
