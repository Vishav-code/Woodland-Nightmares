package application;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Translate;

public class camera {

    private Translate translate;
    private double imageWidth;
    private double imageHeight;
    public double offsetX, offsetY;
    public camera(double imageWidth, double imageHeight) {
        translate = new Translate();
        
        this.imageWidth = imageWidth;
        this.imageHeight = imageHeight;
        
    }

    public void update(double targetX, double targetY, double sceneWidth, double sceneHeight) {
    	   offsetX = targetX - sceneWidth / 2;
           offsetY = targetY - sceneHeight / 2;

          // Ensure the camera stays within the bounds
          double offsetMaxX = imageWidth - sceneWidth;
          double offsetMaxY = imageHeight - sceneHeight;

          if (offsetX > offsetMaxX) {
              offsetX = offsetMaxX;
          } else if (offsetX < 0) {
              offsetX = 0;
          }

          if (offsetY > offsetMaxY) {
              offsetY = offsetMaxY;
          } else if (offsetY < 0) {
              offsetY = 0;
          }

          translate.setX(-offsetX);
          translate.setY(-offsetY);
    }

    public Translate getTranslate() {
        return translate;
    }
}
