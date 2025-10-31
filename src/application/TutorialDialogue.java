package application;

import javafx.application.Platform;
import javafx.scene.control.Alert;

public class TutorialDialogue extends SarahDialogue{
	
	public void displayDialogue() {
		Platform.runLater(new Runnable() {
			public void run()
			{
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Friendly NPC");
        alert.setHeaderText("Greetings Recruit!");
        alert.setHeight(300);
        alert.setX(300);
        alert.setContentText("Welcome to the WN Company! We take GREAT pride in the work we do HERE.\nWhy don't you go to the beds and get some rest... we will start tomorrow.. heh heh");
        alert.showAndWait();
			}
		});
	}
}

