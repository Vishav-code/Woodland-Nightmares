package application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Random;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class TileManager {
	
	Tile tile[];	
	
	Image Wall=new Image("file:grasss1.png");
	Image Floor=new Image("file:grasss.png");
	Image loot=new Image("file:Coin11.png");
	
	ImageView lootiv=new ImageView(loot);
	
	ArrayList <ImageView> lootImg= new ArrayList <ImageView>();
	
	int MapTileNum[][];
	int wallCords[][]= new int[80][80];
	ArrayList <Integer> yCords=new ArrayList<Integer>();
	ArrayList <Integer> xCords=new ArrayList<Integer>();
	
	ArrayList <Integer> yCordsLoot=new ArrayList<Integer>();
	ArrayList <Integer> xCordsLoot=new ArrayList<Integer>();
	int tileNums;
	
	
	private String lineOfText;
	
	GamePanel gp=new GamePanel();
	public TileManager()
	{
		tile=new Tile[10];
		getTileImage();
		loadMap();
		
		MapTileNum=new int[gp.maxScreenCol][gp.macScreenRow];
	}
	
	public void loadMap()
	{
		try {
			File textFile = new File("MainMap.txt");
			FileReader in = new FileReader(textFile);
			BufferedReader readFile = new BufferedReader(in);
			
			int col=0;
			int row=0;

			while (( lineOfText = readFile.readLine())!= null && col<gp.maxScreenCol && row<gp.macScreenRow ) 
			{ 
				
				while (col<gp.maxScreenCol)
				{
					String numbers[]= lineOfText.split(" ");
					int num= Integer.parseInt(numbers[col]);
					
					MapTileNum[col][row]=num;
					col++;
				}
				if (col== gp.maxScreenCol)
				{
					col=0;
					row++;
				}
			} 
			readFile.close(); 
			in.close(); 
			
		}
		catch(Exception e)
		{
			
		}
	}
	
	public void getTileImage()
	{
		tile[0]=new Tile();
		tile[0].setImage(Wall);
		
		tile[1]=new Tile();
		tile[1].setImage(Floor);//The INt X9880s  
		
		tile[2]=new Tile();
		tile[2].setImage(loot);
		
	}
	
	public void setTiles(Pane root)
	{
		int col=0;
		int row=0;
		int x=0;
		int y=0;
		 while (col < gp.maxScreenCol && row < gp.macScreenRow) {
			 
			 int tileNum= MapTileNum[col][row];
			 
			 if (MapTileNum[col][row] == 1) {
				 
		            xCords.add(col);
		            yCords.add(row);

		        }
			 
			 if (MapTileNum[col][row]==2)
			 {
				 xCordsLoot.add(col);
				 yCordsLoot.add(row);
			 }
			 
		        ImageView currentImageView = new ImageView(tile[tileNum].getImage()); // Create a new tile

		        currentImageView.setX(x);
		        currentImageView.setY(y);

		       root.getChildren().add(currentImageView); // Add the new image
		        
		        col++;
		        x += gp.tileSize;
		        
		        //Move to the next row
		        if (col == gp.maxScreenCol) {
		            col = 0;
		            x = 0;
		            row++;
		            y += gp.tileSize;
		        }
		    }
		 
		 for (int i = 0; i < lootImg.size(); i++) {
		        ImageView coinImageView = lootImg.get(i);
		        root.getChildren().add(coinImageView);
		    }
	
	}
	

	public void roomGenerator(Pane root) {
	    Random rnd = new Random();
	    int RoomType;

	    for (int i = 0; i < 25; i++) {
	        int col = rnd.nextInt(gp.maxScreenCol - 10) + 5;
	        int row = rnd.nextInt(gp.macScreenRow - 10) + 5;
	        
	        int lengthSmall=rnd.nextInt(5)+4;
	        int WidthSmall=rnd.nextInt(5)+4;
	        
	        int lengthBig=rnd.nextInt(8)+6;
	        int WidthBig=rnd.nextInt(8)+6;

	        RoomType = rnd.nextInt(2);

	        if (RoomType == 0) 
	        {
	        	isSpaceAvailable(col, row, lengthSmall, WidthSmall);
	            if (isSpaceAvailable(col, row, lengthSmall, WidthSmall))
	            {
	                createRoom(col, row, lengthSmall, WidthSmall, root);
	                System.out.println("Small Room Made!");
	            }
	            else
	            {
	            	System.out.println("REPEAT");
	            	i--;
	            	continue;
	            	
	            }
	        } 
	        
	        else if (RoomType == 1) 
	        {
	        	isSpaceAvailable(col, row, lengthSmall, WidthSmall);
	            if (isSpaceAvailable(col, row, lengthBig, WidthBig)) 
	            {
	                createRoom(col, row, lengthBig, WidthBig, root);
	                System.out.println("BIG Room Made!");
	            }
	            else
	            {
	            	System.out.println("REPEAT");
	            	i--;
	            	continue;
	            }
	        }
	    }
	}

	private boolean isSpaceAvailable(int col, int row, int width, int height) {
//	    // Check if the space is within bounds
//	    if (col + width >= gp.maxScreenCol || row + height >= gp.macScreenRow) {
//	        return false;
//	    }
		
		if (col - 2 < 0 || col + width + 2 >= gp.maxScreenCol || row - 2 < 0 || row + height + 2 >= gp.macScreenRow) {
	        return false;
	    }

	    
	    if (col+height==gp.maxScreenCol)
	    {
	    	col=col-2;
	    	System.out.print("UPPPP");
	    }
	    // Check if the space is already occupied
	    for (int i = col - 2; i < col + width + 2; i++) {
	        for (int j = row - 2; j < row + height + 2; j++) {
	            if (MapTileNum[i][j] == 1) {
	                return false;
	            }
	        }
	    }

	    return true;
	}

	private void createRoom(int col, int row, int width, int height, Pane root) {
		
		Random rnd=new Random();
		
		int door=rnd.nextInt(4);
		int doorPosition;
		
	    // Top Wall
	    for (int i = col; i < col + width + 1; i++) {
	        MapTileNum[i][row] = 1;
	    }

	    // Right Wall
	    for (int i = row + 1; i < row + height + 1; i++) {
	        MapTileNum[col + width][i] = 1;
	    }

	    // Bottom Wall
	    for (int i = col + width; i >= col; i--) {
	        MapTileNum[i][row + height] = 1;
	    }

	    // Left Wall
	    for (int i = row + height - 1; i >= row + 1; i--) {
	        MapTileNum[col][i] = 1;
	    }

	    // Create single-space wide doors
	    if (door == 0) {
	        doorPosition = rnd.nextInt(width - 2) + col + 1;
	        MapTileNum[doorPosition][row] = 0;
	    } 
	    
	    else if (door == 1) {
	        doorPosition = rnd.nextInt(height - 2) + row + 1;
	        MapTileNum[col + width][doorPosition] = 0;
	    } 
	    
	    else if (door == 2) {
	        doorPosition = rnd.nextInt(width - 2) + col + 1;
	        MapTileNum[doorPosition][row + height] = 0;
	    } 
	    
	    else if (door == 3) {
	        doorPosition = rnd.nextInt(height - 2) + row + 1;
	        MapTileNum[col][doorPosition] = 0;
	    }
	    
	    // Randomly spawn 0-2 coins within the room
	    int numCoins = rnd.nextInt(3); // 0, 1, or 2 coins
	    for (int i = 0; i < numCoins; i++) {
	    	
	    	int coinX = rnd.nextInt(width - 2) + col + 1; 
	    	int coinY = rnd.nextInt(height - 2) + row + 1; 
		    	
		    	
	    	  // Ensure that the coin is within the room boundaries
	        if (coinX < col + 1) {
	            coinX = col + 1;
	        } else if (coinX > col + width - 2) {
	            coinX = col + width - 2;
	        }

	        if (coinY <= row + 1) {
	            coinY += 2;
	        } else if (coinY >= row + height - 2) {
	            coinY = row + height - 2;
	        }


	        ImageView coinImageView = new ImageView(loot); // Create a new ImageView for each coin
	        coinImageView.setX(coinX * gp.tileSize); // Multiply by tile size for accurate positioning
	        coinImageView.setY(coinY * gp.tileSize); 

	        lootImg.add(coinImageView);
	       
	       
	       
	    
	}
	}
	
	public void ClearMap(Pane root)
	{
		for (int row = 0; row < MapTileNum.length; row++) {
		    for (int col = 0; col < MapTileNum[row].length; col++) {
		    	
		    	MapTileNum[col][row]=0;
		    	
		    }
		    }
		
		xCords.clear();
		yCords.clear();
		for (int i=0; i<lootImg.size();i++)
		{
			lootImg.get(i).setX(-100);
			root.getChildren().remove(lootImg.get(i));
		}
		lootImg.clear();
	}
		 
		    
	}
	
	



