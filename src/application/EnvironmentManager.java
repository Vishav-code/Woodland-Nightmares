package application;

import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlendMode;
import javafx.scene.effect.BoxBlur;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class EnvironmentManager {

    private Group environmentGroup;
    private Circle lightSource;
    public Arc arc;
    private Rectangle darkBackground;
    
    public Rectangle rect;

    public EnvironmentManager() {
    	Canvas canvas = new Canvas(400, 400);
    	GraphicsContext gc = canvas.getGraphicsContext2D();
    	
        // Create a group to contain the environment elements
        environmentGroup = new Group();

        // Create a dark background
        darkBackground = new Rectangle(0, 0, 2500, 2500);
        darkBackground.setFill(Color.BLACK);
        darkBackground.setOpacity(0.80);
        environmentGroup.getChildren().add(darkBackground);

        //Create FlashLight
        arc = new Arc(100, 100, 200, 200, 45, 90);
		arc.setType(ArcType.ROUND);
		arc.setFill(Color.LIGHTYELLOW);
		arc.setOpacity(0.15);
		arc.setRotate(90);
		
		rect=new Rectangle(arc.getCenterX(), arc.getCenterY(), 140, 120);
		
		
        
        // Create a circular light source
        lightSource = new Circle(300, 300, 70, Color.LIGHTYELLOW);
        lightSource.setOpacity(0.07);

        // Apply a blend effect to simulate the circular light source
        BoxBlur boxBlur = new BoxBlur(10, 10, 3);
        lightSource.setEffect(boxBlur);
        lightSource.setBlendMode(BlendMode.SRC_ATOP);
        
        //Apply blur to flashlight as well
        arc.setEffect(boxBlur);
        arc.setBlendMode(BlendMode.SRC_ATOP);

        // Add nodes to the environment group
        environmentGroup.getChildren().addAll(lightSource, arc);
    }

    public Group getEnvironmentGroup() {
        return environmentGroup;
    }

    public void updateLightSourcePosition(double x, double y, int dir) {
        lightSource.setCenterX(x+15);
        lightSource.setCenterY(y+30);
        
        
        darkBackground.setX(x-700);
        darkBackground.setY(y-600);
        
        
        if (dir==0)
        {
        arc.setCenterX(x+115);
        arc.setCenterY(y+139);
        arc.setRotate(90);
        rect.setRotate(0);
        
        rect.setX(arc.getCenterX()-90);
        rect.setY(arc.getCenterY()-155);
        }
        else if (dir==1)
        {
        	arc.setCenterX(x-100);
            arc.setCenterY(y+120);
        	arc.setRotate(270);
        	rect.setRotate(180);
        	
        	rect.setX(arc.getCenterX()-20);
            rect.setY(arc.getCenterY()-155);
        }
        else if(dir==2)
        {
        	arc.setCenterX(x+5);
            arc.setCenterY(y);
        	arc.setRotate(360);
        	rect.setRotate(270);
        	   rect.setX(arc.getCenterX()-90);
               rect.setY(arc.getCenterY()-155);
        }
        else if (dir==3)
        {
        	arc.setCenterX(x+20);
            arc.setCenterY(y+200);
        	arc.setRotate(180);
        	rect.setRotate(90);
        	rect.setX(arc.getCenterX()-90);
            rect.setY(arc.getCenterY()-155);
        }
        
       
    }
}
