package application;

import javafx.application.Platform;
import javafx.scene.control.Alert;

public class Night3Dialogue extends SarahDialogue {
	
	public void displayDialogue() {
		Platform.runLater(new Runnable() {
			public void run()
			{
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setTitle("Hostile NPC");
				alert.setHeaderText("Stay away from me!");
        	    alert.setContentText("I don't want any trouble.");
        	    alert.showAndWait();
			}
		});
    }
}
