package application;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Tile {
	
	public Image image;
	public ImageView iv;
	public boolean collision=false;
	public int xPos;
	
	
	 public void setImage(Image image) 
	 {
		 this.image = image;
		 iv=new ImageView(this.image);
	 }

	 public Image getImage() 
	 {
		 return image;
	 }
	 
	public void setX(int x)
	{
		xPos=x;
		iv.setX(xPos);
	}

}
