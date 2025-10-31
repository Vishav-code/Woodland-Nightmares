package application;

import java.util.Random;

import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

public abstract class Enemy {
    protected Image imgEast, imgWest, imgIdle;
    protected ImageView imageView;
    protected int direction;
    boolean jumpscare=false;
    boolean test;
    protected int xPos, yPos;
	public Rectangle gazeBounds, proximityBounds;


    public abstract void chase(double playerX, double playerY);

    public abstract ImageView getNode();

    public int getX() {
        return xPos;
    }

    public int getY() {
        return yPos;
    }
    
    public boolean FLASH()
    {
    	return test ;
    }

    public void setX(int x) {
        xPos = x;
        imageView.setX(xPos);
    }

    public void setY(int y) {
        yPos = y;
        imageView.setY(yPos);
    }

	public void Roam(double width, double height) {
		
		
	}

	public boolean SCARE(ImageView node) {
		return test;
		
	}

	protected abstract void setDir(int nextInt);

	public int getDir() {
		
		return (Integer) null;
	}

	public boolean isComing() {
		return test;
		
	}
}
