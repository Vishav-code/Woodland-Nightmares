package application;

import javafx.application.Platform;
import javafx.scene.control.Alert;

public class Night2Dialogue extends SarahDialogue{

	public void displayDialogue() {
		Platform.runLater(new Runnable() {
			public void run()
			{
				Alert alert = new Alert(Alert.AlertType.INFORMATION);
				alert.setTitle("Neutral NPC");
				alert.setHeaderText("Hello there.");
				alert.setContentText("I'm just minding my own business.");
				alert.showAndWait();
			}
		});
    }
}
