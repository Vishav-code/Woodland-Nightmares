package application;

import javafx.scene.paint.Color;

public class GamePanel {
	
	//SCREEN SETTINGS
	final int orignalTileSize=16; //16 x 16 tile size
	final int scale=3;
	
	final int tileSize=orignalTileSize * scale; //48 x 48 tile size now to adjust for screen res
	final int maxScreenCol=80;
	final int macScreenRow=80;
	
	//Screen Width and Height
	final int screenWidth= maxScreenCol * tileSize;//4800 pixels
	final int screenHeight= macScreenRow * tileSize;//4800 pixels
	
	Color BgColor;
	
	
	public GamePanel()
	{
		//BgColor=(Color.BLACK);
		
	}
	
	public int ScreenWidth()
	{
		return screenWidth;
	}
	
	public int ScreenHeight()
	{
		return screenHeight;
	}
	
	

}
