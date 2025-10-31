/*ICS4U1 CPT: Horror game
 * Vishavjit Buttar
 * Mr. Conway
 * 
 * Description: This program is a horror game where you must collect a certain amount of quota to 
 * win. This game goes on forever and has a procedurally generating map with monsters that move 
 * randomly that you must avoid. I suggest to check out the info button to get knowledge of the 
 * monsters before you play. The controls are up, down, left, right, and ctrl to run. The high 
 * score will be listed in a text file know as Highscores, and will have the best score on the top. 
 * 
 * 
 * Resources:
 * https://docs.oracle.com/javase/8/javafx/graphics-tutorial/camera.htm -> Camera
 * https://www.youtube.com/watch?v=ugzxCcpoSdE -> Drawing tiles
 * https://docs.oracle.com/javafx/2/api/javafx/scene/effect/BoxBlur.html -> Box blur for environment
 * https://docs.oracle.com/javase/8/javafx/api/javafx/scene/Group.html -> Group root
 * 
 */


package application;
	
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.transform.Translate;
import javafx.stage.Stage;
import javafx.util.Duration;


public class Main extends Application {
	
	//Title screen image
	private Image imgTitle=new Image("file:ghost-forest (1).gif");
	private Image img=new Image("file:Test.jpg");
	private ImageView ivTitle=new ImageView(imgTitle);
	private Image imgGuy=new Image("file:TheGuy.jpg");
	private ImageView ivGuy=new ImageView(imgGuy);
	
	//NPC
	private Image imgGirl=new Image("file:creepygirl2.gif");
	ImageView ivGirl=new ImageView(imgGirl);
	
	//Homebase image
	private Image imgHouse=new Image("file:HomeBase.png");
	private ImageView imgView = new ImageView(imgHouse);
	
	//Title Screen Buttons gifs
	private ImageView ivStart;
	private Image gifImage;
	private Image imgStart=new Image("file:StaRT.png");
	private Image imgInfo=new Image("file:info.png");
	private ImageView ivInfo=new ImageView(imgInfo);
	private GridPane root2=new GridPane();
	
	Image imgMicheal=new Image("file:Micheal.gif"); 
	ImageView ivMich=new ImageView(imgMicheal);
	
	//Tiles
	Tile TileManager;
	
	//Monsters
	TheClown clown;
	Micheal micheal;
	TheWendigo wendigo;
	TheAngel angel;
	Enemy enemy;
	
	
	//Shop
	Shop shop=new Shop();
	//Timelines
	private Timeline timeline=new Timeline();
	Duration duration;
	private Timeline clockMicheal=new Timeline();
	private Timeline clockMichealSpawn=new Timeline();
	private Timeline clock=new Timeline();
	private Timeline clockAngelRoam=new Timeline();
	private Timeline clockWendigo;
	private KeyFrame kf;
	
	//JumpScare images
	boolean jumpscare=false;
	Image MichealJumpScare=new Image("file:MichealScare.gif");
	ImageView ivMScare=new ImageView(MichealJumpScare);
	
	//Pictures of all monsters for combo box
	Image imgMich=new Image("file:MichealRunLeft.gif");
	Image imgAng=new Image("file:TheAngel.gif");
	Image imgWend=new Image("file:WendigoIdle.gif");
	Image imgClown=new Image("file:clownIdle.gif");
	
	ImageView ivMonster=new ImageView();
	
	//Scene
	Scene scene;
	
	//Camera
	private Translate cameraTranslate = new Translate();
	
	//Game Panel for game
	GamePanel gp;
	
	//Tile Manager to set all tiles
	TileManager tile;
	
	//Title
	private Label lbl=new Label();
	Label lblScore;
	
	//Stats for Character 
	public int health, stamina;
	
	//Root
	private Pane root;
	
	//Player
	Player player;
	
	//NPC Sarah
	Sarah sarah;
	
	//Environment (Darkness and lighting)
	private EnvironmentManager environmentManager;
	
	//Camera
	private camera camera;
	
	
	//Smooth movement variables
	public boolean up, down, right, left, sprint;
	
	//Stage Switcher
	private int stage=0;
	
	//Buttons for title Screen
	private Button btnPlay;
	
	//Booleans
	Boolean Clownswitch;
	Boolean test=false;
	
	//Random
	Random rnd=new Random();
	
	//Coins for next level and score
	int coins=5;
	int score=0;
	private boolean nextRound=false;
	private ArrayList <Integer>scores=new ArrayList<Integer>();
	
	//Animation Timers
	AnimationTimer timerPlayer, clownTimer, TileTimer, MichealsTimer, GameTimer, HomeBaseTimer, AngelTimer;
	private double startTime;
	
	double TotalHeight, TotalWidth;
	
	
	public void start(Stage primaryStage) {
		try {
			
			
			//Pane root = new Pane();
			root = new Pane();
			scene = new Scene(root,1280, 720);
			
			
			//Environment Object
			environmentManager = new EnvironmentManager();
			
			//Tile Management object
			tile=new TileManager();
			
			//Player Object
			player = new Player(tile);
			
			//Monster Objects	
			
			Enemy clown=new TheClown();
			Enemy micheal=new Micheal(environmentManager);
			Enemy angel=new TheAngel(2000, 0, player);
			Enemy wendigo=new TheWendigo();
			
			//Game Screen for when you are actually in the WOODS
			gp=new GamePanel();
			
			//Camera
			camera = new camera(imgHouse.getWidth(), imgHouse.getHeight());
			
			//NPC sarah object
			sarah=new Sarah();
			
			 // Load the GIF image
			gifImage = new Image(("file:START.gif"));
			Image clownScare=new Image ("file:clownScare");
			ImageView IvClownScare= new ImageView (clownScare);

	        // Create an ImageView to display the button, this will be switched with gif later
	        ivStart = new ImageView(imgStart);
	        ivStart.setY(200);
	        ivStart.setX(10);
	        
	        //Other Buttons
	        ivInfo.setX(10);
	        ivInfo.setY(310);
	        
	        //Npc Girl
	        ivGirl.setX(920);
	        ivGirl.setY(570);
	        
	        TotalHeight=primaryStage.getHeight();
	        
			 // Set up the camera translation
	       root.getTransforms().add(cameraTranslate);
	       
	       
	       //Collisions for Objects
	       Rectangle rect=new Rectangle();
			rect.setWidth(450);
			rect.setHeight(450);
			rect.setY(-700);
			rect.setFill(Color.RED);
			rect.setOpacity(0.5);
			
			 Rectangle rectWendigo=new Rectangle();
			 rectWendigo.setWidth(450);
			 rectWendigo.setHeight(450);
			 rectWendigo.setY(-700);
			 rectWendigo.setFill(Color.YELLOW);
			 rectWendigo.setOpacity(0.5);
			
			Rectangle bed=new Rectangle(); 
			bed.setWidth(150);
			bed.setHeight(90);
			bed.setX(1138);
			bed.setY(500);
			bed.setFill(Color.PURPLE);
			bed.setOpacity(0.4);
			
			
			Rectangle SarahBox=new Rectangle(); 
			SarahBox.setFill(Color.RED);
			SarahBox.setWidth(200);
			SarahBox.setHeight(200);
			SarahBox.setX(190);
			SarahBox.setY(450);
            
			//Fonts
			Font f = Font.loadFont("file:Ghastly Panic.ttf", 100);
			
			//COLLIONS FOR TUTORIAL AREA----------------------------------------------------------------
			Rectangle rect2=new Rectangle();
			rect2.setWidth(240);
			rect2.setHeight(428);
			
			Rectangle rect3=new Rectangle();
			rect3.setX(308);
			rect3.setWidth(280);
			rect3.setHeight(428);
			
			Rectangle rect4=new Rectangle();
			rect4.setY(400);
			rect4.setWidth(120);
			rect4.setHeight(400);
			
			Rectangle rect5=new Rectangle();
			rect5.setY(680);
			rect5.setWidth(480);
			rect5.setHeight(200);
			
			Rectangle rect6=new Rectangle();
			rect6.setY(690);
			rect6.setX(480);
			rect6.setWidth(400);
			rect6.setHeight(200);
			rect6.setFill(Color.RED);
			
			Rectangle rect7=new Rectangle();
			rect7.setY(270);
			rect7.setX(588);
			rect7.setWidth(400);
			rect7.setHeight(100);
			rect7.setFill(Color.RED);
			
			Rectangle rect8=new Rectangle();
			rect8.setX(851);
			rect8.setY(315);
			rect8.setWidth(500);
			rect8.setHeight(180);
			
			Rectangle rect9=new Rectangle();
			rect9.setX(1050);
			rect9.setY(619);
			rect9.setWidth(400);
			rect9.setHeight(100);
			
			Rectangle rect10=new Rectangle();
			rect10.setX(364);
			rect10.setY(525);
			rect10.setWidth(100);
			rect10.setHeight(200);
			rect10.setFill(Color.ROSYBROWN);
			
			Rectangle rect11=new Rectangle();
			rect11.setX(883);
			rect11.setY(760);
			rect11.setWidth(400);
			rect11.setHeight(100);
			
			Rectangle rectGirl=new Rectangle();
			rectGirl.setX(870);
			rectGirl.setY(520);
			rectGirl.setWidth(100);
			rectGirl.setHeight(100);
			
			Rectangle rectDeposit=new Rectangle();
			rectDeposit.setX(980);
			rectDeposit.setY(660);
			rectDeposit.setWidth(60);
			rectDeposit.setHeight(60);
			
			//SOUNDS-----------------------------------------------------------------------------------
			
			File f1 = new File("Micheal'sWhistle.mp3");
			Media media = new Media(f1.toURI().toString());
			MediaPlayer mplayer = new MediaPlayer(media);
			
			File f3 = new File("Micheal.mp3");
			Media media1 = new Media(f3.toURI().toString());
			MediaPlayer mplayer3 = new MediaPlayer(media1);
			mplayer3.setVolume(2);
			
			File f2 = new File("Opening.wav");
			Media media2 = new Media(f2.toURI().toString());
			MediaPlayer mplayer2 = new MediaPlayer(media2);
			
			File f4 = new File("First.mp3");
			Media media4 = new Media(f4.toURI().toString());
			MediaPlayer mplayer4 = new MediaPlayer(media4);
			
			File f5 = new File("Second.mp3");
			Media media5 = new Media(f5.toURI().toString());
			MediaPlayer mplayer5 = new MediaPlayer(media5);
			
			//TITLE SCREEN SECTION------------------------------------------------------------------------
	        
	        root.getChildren().addAll(ivTitle,ivStart, lbl, ivInfo);
			
			
			 // Start the animation when the mouse enters the ImageView
	        ivStart.setOnMouseEntered(event -> {
	            ivStart.setImage(gifImage);
	        });

	        // Stop the animation when the mouse exits the ImageView
	        ivStart.setOnMouseExited(event -> {
	        	
	        	ivStart.setImage(imgStart);	
	        	
	        });
	        
	                
	        
	        ivStart.setOnMouseClicked(event-> {
	        	
	        	root.getChildren().clear();
	        	root.getChildren().add(ivGuy);
	        	primaryStage.setWidth(1024);
			    primaryStage.setHeight(1024);
			    mplayer2.play();
			    mplayer2.setOnEndOfMedia(() -> {
			    	root.getChildren().clear();
			    	root.getChildren().addAll(imgView, player.getNode(), lblScore,sarah.getNode(), angel.getNode(), ivGirl, shop.getNode());
					
					//Add EnvironmentManager's environmentGroup to the root pane
			        root.getChildren().addAll(environmentManager.getEnvironmentGroup());
		        	clockAngelRoam.play();
			         
			        primaryStage.setWidth(600);
			        primaryStage.setHeight(600);
			        primaryStage.setX(400);
			        primaryStage.setY(10);
	               
	            });
		        
		       
		        
	        	
	        });
		
			//Title
			lbl.setTextFill(Color.DARKRED);
			lbl.setText("Rush & Retribution");
			lbl.setFont(f);
			lbl.setPrefWidth(700);
		    lbl.setLayoutX(0);
			lbl.setLayoutY(0);
			lbl.setAlignment(Pos.CENTER );
			
			Label lblQuota=new Label();
			lblQuota.setTextFill(Color.YELLOW);
			lblQuota.setText("Quota Needed: "+coins);
			
			//Get Title screen image
			imgView.setPreserveRatio(true);
			imgView.setX(0);
			imgView.setY(0);
			
			//MONSTER INFO SECTION-------------------------------------------------------------------
			ivInfo.setOnMouseClicked(event-> {//If Clicked on info then this will make a grid pane
				
				root.getChildren().clear();
				
				root2.setPadding(new Insets(10, 10, 10, 10));
				
				//Title
				Label lblTitle = new Label();
				lblTitle.setFont(Font.font("Britannic Bold", 28));
				lblTitle.setPrefSize(250, 50);
				lblTitle.setText("MONSTER INFO");
				lblTitle.setAlignment(Pos.CENTER);
				
				//Micheal's title
				Label lblMichealTitle = new Label();
				lblMichealTitle.setFont(Font.font("Britannic Bold", 20));
				lblMichealTitle.setPrefSize(250, 50);
				lblMichealTitle.setText("Micheal:");
				lblMichealTitle.setAlignment(Pos.CENTER);
				
				//angel title
				Label lblAngelTitle = new Label();
				lblAngelTitle.setFont(Font.font("Britannic Bold", 20));
				lblAngelTitle.setPrefSize(250, 50);
				lblAngelTitle.setText("The Angel:");
				lblAngelTitle.setAlignment(Pos.CENTER);
				
				//clown title
				Label lblClownTitle = new Label();
				lblClownTitle.setFont(Font.font("Britannic Bold", 20));
				lblClownTitle.setPrefSize(250, 50);
				lblClownTitle.setText("The Clown:");
				lblClownTitle.setAlignment(Pos.CENTER);
				
				//wendigo title
				Label lblWendigoTitle = new Label();
				lblWendigoTitle.setFont(Font.font("Britannic Bold", 20));
				lblWendigoTitle.setPrefSize(250, 50);
				lblWendigoTitle.setText("The Wendigo:");
				lblWendigoTitle.setAlignment(Pos.CENTER);
				
				//Descriptions for all monsters
				Label lblMicheal=new Label();
				lblMicheal.setFont(Font.font("Britannic Bold", 15));
				lblMicheal.setText("Beware of his whistle, use your flash\nlight on him for 4 seconds \nto make him dissapear!");
				lblMicheal.setAlignment(Pos.CENTER);
				
				Label lblAngel=new Label();
				lblAngel.setFont(Font.font("Britannic Bold", 15));
				lblAngel.setText("DON'T TOUCH THE ANGEL, if you do...\ngood luck for the next 10 seconds..");
				lblAngel.setAlignment(Pos.CENTER);
				
				Label lblClown=new Label();
				lblClown.setFont(Font.font("Britannic Bold", 15));
				lblClown.setText("Don't get too close to the clown..\nhe can't see but he will hear.. heh.");
				lblClown.setAlignment(Pos.CENTER);
				
				Label lblWendigo=new Label();
				lblWendigo.setFont(Font.font("Britannic Bold", 15));
				lblWendigo.setText("Your flashlight will be disabled for 7 seconds if you flash your \nlight at the wendigo.");
				lblWendigo.setAlignment(Pos.CENTER);
				
				//For spacing
				HBox hbox=new HBox();
				hbox.setSpacing(20);
				hbox.getChildren().addAll(lblMicheal, lblClown, lblAngel, lblWendigo);
				
				//To go back to the main menu
				Button btn=new Button();
				btn.setText("Go Back");
				btn.setPrefSize(120, 60);
				btn.setOnAction(e -> {
					root.getChildren().remove(root2);
					root.getChildren().addAll(ivTitle,ivStart, lbl, ivInfo);
				});
				
				//To select Images of monster
				ComboBox<String> cboMonsters = new ComboBox<String>();
				cboMonsters.getItems().addAll("Micheal", "TheAngel", "TheClown", "TheWendigo");
				cboMonsters.setPromptText("View a Monster:");
				cboMonsters.setVisibleRowCount(3);
				cboMonsters.setOnAction(e->comboClick(cboMonsters));
				
				GridPane.setColumnSpan(hbox, 4);
				
				root2.add(lblTitle, 2, 0);
				root2.add(lblMichealTitle, 0, 1);
				root2.add(lblClownTitle, 1, 1);
				root2.add(lblAngelTitle, 2, 1);
				root2.add(lblWendigoTitle, 3, 1);
				
				root2.add(hbox, 0, 2);
				
				root2.add(cboMonsters, 1, 3);
				root2.add(btn, 2, 4);
				
				//add to my pane
				root.getChildren().add(root2);
				
			});
			
			//NPC SECTION-----------------------------------------------------------------------
			SarahDialogue friendlyNPC = new TutorialDialogue();
			SarahDialogue neutralNPC = new Night2Dialogue();
			SarahDialogue hostileNPC = new Night3Dialogue();
			
			//PLAYER SECTION---------------------------------------------------------------------
			
			//Scoring System
			lblScore=new Label();
			lblScore.setLayoutX(200);
			lblScore.setTextFill(Color.LIGHTYELLOW);
			lblScore.setText("Quota: "+player.getScore());
			//Camera
			timerPlayer = new AnimationTimer() {
                public void handle(long val) {
                	//System.out.println("oOOO");
                	handleInput(); // Move handleInput call here
                    update();
                }
            };
            timerPlayer.start();
			
			//smooth movement variables
			up = false;
			down = false; 
			left = false;
			right = false;
			sprint=false;
			
			player.setX(255);
			player.setY(0);
			
			//MONSTER SECTION------------------------------------------------------------------
			
			//timer for both clown and wendigo
			clownTimer = new AnimationTimer() {
				public void handle(long now) {
					
					//jumpscare follows camera
					ivMScare.setX(camera.offsetX);
					ivMScare.setY(camera.offsetY);
					//Bounds for clown
					rect.setX(clown.getX()-100);
					rect.setY(clown.getY()-100);
					//Bounds for wendigo
					rectWendigo.setX(wendigo.getX()-100);
					rectWendigo.setY(wendigo.getY()-100);
					
					//If player is near bounds of clown, it will chase
					if (rect.getBoundsInParent().intersects(player.getNode().getBoundsInParent())==true)
					{
						
						clown.chase(player.getY(), player.getX());
					}
					else
					{
						clown.Roam(imgHouse.getWidth(), imgHouse.getHeight());
					}
					
					//If player is near bounds of wendigo, it will chase
					if (rectWendigo.getBoundsInParent().intersects(player.getNode().getBoundsInParent())==true)
					{
						
						wendigo.chase(player.getY(), player.getX());
					}
					else
					{
						wendigo.Roam(imgHouse.getWidth(), imgHouse.getHeight());
					}
					
					if (wendigo.getNode().getBoundsInParent().intersects(player.getNode().getBoundsInParent()))
					{
						root.getChildren().remove(environmentManager.arc);
						environmentManager.arc.setCenterX(environmentManager.arc.getCenterX()+5000);
						clockWendigo.play();//Flickers the flashlight
					}
					
					if (player.getNode().getBoundsInParent().intersects(clown.getNode().getBoundsInParent()) &&jumpscare==false)//If clown catches player
					{
						System.out.println("CLOWNNNNNNNN");
						root.getChildren().clear();
						root.getChildren().add(IvClownScare);
						primaryStage.setHeight(clownScare.getHeight());
						primaryStage.setWidth(clownScare.getWidth());
						mplayer.stop();
						mplayer3.play();
						
						jumpscare=true;
						try
						{
						// creates a File object
						File textFile = new File("Highscores.txt");
						FileReader in = new FileReader(textFile);
						BufferedReader readFile = new BufferedReader(in);
						// Variable to hold the file string line.
						String lineOfText;
						
						// Will read each line until the end of the file.
						while ((lineOfText = readFile.readLine())!= null)
						{
							scores.add(Integer.parseInt(lineOfText));
						}
						readFile.close(); //Close BufferedReader
						in.close(); // Close the FileReader
						}
						catch (FileNotFoundException e)
						{
						System.out.println("File does not exist or not found");
						System.err.println("FileNotFoundException: " +
						e.getMessage());
						}
						catch (IOException e)
						{
						System.out.println("Problem reading file.");
						System.err.println("IOException: "+ e.getMessage());
						}
						
													
						//Adds high score to list and sorts the list 
						scores.add(score);
						bubbleSort(scores);
						
						
						try
						{//Write new score
						File dataFile = new File("Highscores.txt");
						FileWriter out= new FileWriter (dataFile);
						
						//Write new scores to the file
						BufferedWriter writeFile = new BufferedWriter(out);
						
						for (int i=0; i<scores.size();i++)
						{
							writeFile.write(Integer.toString(scores.get(i)));
							writeFile.newLine();
						}
							writeFile.close();
							out.close();
						}
						catch (IOException e)
						{
						System.out.println("Problem writing to file.");
						System.err.println("IOException: "+ e.getMessage());
						}

						
						
					}
					
					
				}
			};
			
			//Collisions for tiles in tile map
			TileTimer = new AnimationTimer() {
				public void handle(long now) {
						
						player.Collisions(root);
						lblScore.setText("Quota: "+player.getScore());
						lblScore.setLayoutX(camera.offsetX);
						lblScore.setLayoutY(camera.offsetY);
						
						lblQuota.setText("Quota Needed: "+coins);
						lblQuota.setLayoutX(camera.offsetX+80);
						lblQuota.setLayoutY(camera.offsetY);
						
						root.getChildren().remove(lblScore);
						root.getChildren().add(lblScore);
						
					}
				};
			
				//Timer for micheal jumpscare
				MichealsTimer = new AnimationTimer() {
					public void handle(long now) {
					
						System.out.println(jumpscare);
					clockMichealSpawn.stop();
						
					ivMScare.setX(camera.offsetX);
					ivMScare.setY(camera.offsetY);
						
						
						micheal.chase(player.getX(), player.getY());
						micheal.FLASH();
						micheal.SCARE(player.getNode());
						
						
						if (micheal.FLASH()==false)
						{
							clockMicheal.play();
						}
						else
						{
							clockMicheal.stop();
						}
						
						if (micheal.SCARE(player.getNode())==true && jumpscare==false)
						{
							System.out.println("SCARRE");
							root.getChildren().clear();
							root.getChildren().add(ivMScare);
							primaryStage.setHeight(MichealJumpScare.getHeight());
							primaryStage.setWidth(MichealJumpScare.getWidth());
							mplayer.stop();
							mplayer3.play();
							try
							{
							// creates a File object
							File textFile = new File("Highscores.txt");
							FileReader in = new FileReader(textFile);
							BufferedReader readFile = new BufferedReader(in);
							// Variable to hold the file string line.
							String lineOfText;
							
							// Will read each line until the end of the file.
							while ((lineOfText = readFile.readLine())!= null)
							{
								scores.add(Integer.parseInt(lineOfText));
							}
							readFile.close(); //Close BufferedReader
							in.close(); // Close the FileReader
							}
							catch (FileNotFoundException e)
							{
							System.out.println("File does not exist or not found");
							System.err.println("FileNotFoundException: " +
							e.getMessage());
							}
							catch (IOException e)
							{
							System.out.println("Problem reading file.");
							System.err.println("IOException: "+ e.getMessage());
							}
							
														
							//Adds high score to list and sorts the list 
							scores.add(score);
							bubbleSort(scores);
							
							
							try
							{
							File dataFile = new File("Highscores.txt");
							FileWriter out= new FileWriter (dataFile);
							
							//Write new scores to the file
							BufferedWriter writeFile = new BufferedWriter(out);
							
							for (int i=0; i<scores.size();i++)
							{
								writeFile.write(Integer.toString(scores.get(i)));
								writeFile.newLine();
							}
								writeFile.close();
								out.close();
							}
							catch (IOException e)
							{
							System.out.println("Problem writing to file.");
							System.err.println("IOException: "+ e.getMessage());
							}

							
							jumpscare=true;
						}
						
						
						
					}
				};
				
				//keyframe for micheal when being flashed
				KeyFrame kfMicheal = new KeyFrame(Duration.millis(4000), new
						EventHandler<ActionEvent>() {
							public void handle(ActionEvent e) {
								
								micheal.setX(-200);
								MichealsTimer.stop();
								mplayer.stop();
								clockMichealSpawn.play();
								
							}
				});
				
				clockMicheal= new Timeline(kfMicheal);
				clockMicheal.setCycleCount(1);
				
				//When Wendigo attacks you, flashlight flickers
				KeyFrame kfWendi = new KeyFrame(Duration.millis(7000), new
						EventHandler<ActionEvent>() {
							public void handle(ActionEvent e) {
								environmentManager.arc.setCenterX(environmentManager.arc.getCenterX()-5000);
								
							}
				});
				
				clockWendigo= new Timeline(kfWendi);
				clockWendigo.setCycleCount(1);
				
				//Randomize clown and wendigo movements
				KeyFrame kf= new KeyFrame(Duration.millis(rnd.nextInt(3000) + 2000), new
						EventHandler<ActionEvent>() {
							public void handle(ActionEvent e) {
								
								clown.setDir(rnd.nextInt(5));
								wendigo.setDir(rnd.nextInt(5));
								
					            clownTimer.start();

							}	
				});
								
				clock = new Timeline(kf);
				clock.setCycleCount(Timeline.INDEFINITE);
			
				//Determine when micheal spawns
			KeyFrame kfMichealSpawn = new KeyFrame(Duration.millis(rnd.nextInt(5000) + 15000), new
					EventHandler<ActionEvent>() {
						public void handle(ActionEvent e) {
							
							mplayer.play();
							MichealsTimer.start();
						}	
			});
							
			clockMichealSpawn = new Timeline(kfMichealSpawn);
			clockMichealSpawn.setCycleCount(Timeline.INDEFINITE);
			
			//Angel movement
			KeyFrame kfAngelRoam=new KeyFrame(Duration.millis(rnd.nextInt(2000) + 3000), new
					EventHandler<ActionEvent>() {
				public void handle(ActionEvent e) {
					
					angel.setDir(rnd.nextInt(4));
					AngelTimer.start();
					
				}	
	});
			timeline=new Timeline();
			timeline.setCycleCount(Timeline.INDEFINITE);
	
	
	
			clockAngelRoam=new Timeline(kfAngelRoam);
			clockAngelRoam.setCycleCount(Timeline.INDEFINITE);
			
			//Roam and chase if applicable
			AngelTimer= new AnimationTimer() {
				public void handle(long now) {
					
					angel.Roam(imgHouse.getWidth(), imgHouse.getHeight());
					angel.chase(player.getX(), player.getY());
				}
				};
			
			//GAME AND LEVELS SECTION-------------------------------------------------------------------------------------
			
				//Main timer for in game events
			GameTimer = new AnimationTimer() {
				public void handle(long now) {
					player.getScore();	
					
					if (stage==0)
					{
						//When you talk to the npc
						if (SarahBox.getBoundsInParent().intersects(player.getNode().getBoundsInParent()))
						{
							 friendlyNPC.displayDialogue();
							 up=false;
							 down=false;
							 right=false;
							 left=false;
							 SarahBox.setX(-400);
					
						}
					if (player.getScore()>=coins)
					{//If you surpass the quota
						 root.getChildren().clear();
						 root.getChildren().addAll(imgView, player.getNode(), sarah.getNode(), ivGirl);
						 
						 TileTimer.stop();
						 clockMicheal.stop();
						 clockMichealSpawn.stop();
						 MichealsTimer.stop();
						 clownTimer.stop();
						 clock.stop();
						 
						rectGirl.setX(870);
						rectGirl.setY(520);
						 
						 player.setX(255);
						 player.setY(0);
						 
						 //Clears the map for next level
						 tile.ClearMap(root);
						 
						 test=false;
						 SarahBox.setX(190);
						 bed.setX(1000);
						 sarah.Stages(2);
						 
						 //Switch camera views
						 camera = new camera(imgHouse.getWidth(), imgHouse.getHeight());
						 
						 //Increase quota and add score to high score
						 score+=player.getScore();
						 player.setScore(0);
						 coins=coins+5;
						 stage=1;
						 
					}
					}
					
					if (stage==1)
					{//Same thing here but the npc changes dialogue
						if (SarahBox.getBoundsInParent().intersects(player.getNode().getBoundsInParent()))
						{
							 up=false;
							 down=false;
							 right=false;
							 left=false;
							 neutralNPC.displayDialogue();
							 SarahBox.setX(-400);
						}
						if (player.getScore()>=coins)
						{
							 root.getChildren().clear();
							 root.getChildren().addAll(imgView, player.getNode(), sarah.getNode());
							 
							 TileTimer.stop();
							 clockMicheal.stop();
							 clockMichealSpawn.stop();
							 MichealsTimer.stop();
							 clownTimer.stop();
							 clock.stop();
							 
							 
							//Clears the map for next level
							 tile.ClearMap(root);
							 
							 mplayer.stop();
							 
							 sarah.Stages(3);
							 player.setX(255);
							 player.setY(0);
							 
							 test=false;
							 SarahBox.setX(190);
							 bed.setX(1000);
							 
							 camera = new camera(imgHouse.getWidth(), imgHouse.getHeight());
							 
							 score+=player.getScore();
							 player.setScore(0);
							 coins=coins+1;
							 stage=2;
						}
					}
					
					if (stage==2)
					{//Same thing here but now the girl npc is gone
						if (SarahBox.getBoundsInParent().intersects(player.getNode().getBoundsInParent()))
						{
							 up=false;
							 down=false;
							 right=false;
							 left=false;
							 hostileNPC.displayDialogue();
							 SarahBox.setX(-400);
						}
						if (player.getScore()>=coins)
						{
							 root.getChildren().clear();
							 root.getChildren().addAll(imgView, player.getNode(), sarah.getNode());
							 
							 TileTimer.stop();
							 clockMicheal.stop();
							 clockMichealSpawn.stop();
							 MichealsTimer.stop();
							 clownTimer.stop();
							 clock.stop();
							 
							//Clears the map for next level
							 tile.ClearMap(root);
							 
							 player.setX(255);
							 player.setY(0);
							 
							 coins=coins+1;
							 stage=3;
							 
							 test=false;
							 SarahBox.setX(190);
							 bed.setX(1000);
							 sarah.Stages(3);
							
							 camera = new camera(imgHouse.getWidth(), imgHouse.getHeight());
							 
							 score+=player.getScore();
							 player.setScore(0);
							
						}
					}
					
					if (stage>2 )
					{//This allows it to go one forever, tutorial is now complete
						if (player.getScore()>=coins)
						{
							root.getChildren().clear();
							 root.getChildren().addAll(imgView, player.getNode(), sarah.getNode());
							 
							 TileTimer.stop();
							 clockMicheal.stop();
							 clockMichealSpawn.stop();
							 MichealsTimer.stop();
							 clownTimer.stop();
							 clock.stop();
							 
							//Clears the map for next level
							 tile.ClearMap(root);
							 
							 player.setX(255);
							 player.setY(0);
							 
							 coins=coins+1;
							 test=false;
							 SarahBox.setX(190);
							 bed.setX(1000);
							 sarah.Stages(3);
							
							 camera = new camera(imgHouse.getWidth(), imgHouse.getHeight());
							 
							 score+=player.getScore();
							 player.setScore(0);
							 
							 System.out.println(score);
						
						}	
					}
					
				}
			};
			
			GameTimer.start();
			
			//Timer for when you are your home base
			HomeBaseTimer = new AnimationTimer() {
				public void handle(long now) {
					
					
					//If you touch the bed
					if (bed.getBoundsInParent().intersects(player.getNode().getBoundsInParent())&&test==false)
					{
						
						//New map is made
						tile.getTileImage();
						tile.loadMap();
						tile.roomGenerator(root);
						tile.setTiles(root);
						
						//player is set at 48
						player.setX(48);
						
						//All monster timers play
						 micheal.isComing();
					     clockMichealSpawn.play();
					     clock.play();
					     timeline.play();
						
					     //Remove and add everything to root again
						root.getChildren().removeAll(imgView, player.getNode(),environmentManager.getEnvironmentGroup(), clown.getNode(), micheal.getNode(), rect, angel.getNode());
						
						camera=new camera(gp.screenWidth, gp.screenHeight);
						
						root.getChildren().add(player.getNode());
						root.getChildren().addAll(clown.getNode(),micheal.getNode(), angel.getNode(),wendigo.getNode(),environmentManager.getEnvironmentGroup(), lblQuota);
						TileTimer.start();//Collisions
						
						
						test=true;
						bed.setX(-400);
					}
					
					//For walls of home base collisions
					if (player.getNode().getBoundsInParent().intersects(rect2.getBoundsInParent()) ||player.getNode().getBoundsInParent().intersects(rect3.getBoundsInParent())||player.getNode().getBoundsInParent().intersects(rect4.getBoundsInParent())||player.getNode().getBoundsInParent().intersects(rect5.getBoundsInParent())||player.getNode().getBoundsInParent().intersects(rect6.getBoundsInParent())||player.getNode().getBoundsInParent().intersects(rect7.getBoundsInParent()) || player.getNode().getBoundsInParent().intersects(rect8.getBoundsInParent())||player.getNode().getBoundsInParent().intersects(rect9.getBoundsInParent())||player.getNode().getBoundsInParent().intersects(rect10.getBoundsInParent()) ||player.getNode().getBoundsInParent().intersects(rect11.getBoundsInParent()) )
					{
						if (test==false) {
						player.CollisionsStart();
						}
					}
					
				
					//If you talk to the girl in the base first time
					if (stage==0&&player.getNode().getBoundsInParent().intersects(rectGirl.getBoundsInParent()))
					{
						mplayer4.play();
						player.setSpeed(0);
						rectGirl.setX(-400);
						 mplayer4.setOnEndOfMedia(() -> {
							 player.setSpeed(6);
						 });
					}
					
					//If you talk to the girl in the base second time
					if (stage==1&&player.getNode().getBoundsInParent().intersects(rectGirl.getBoundsInParent()))
					{
						mplayer5.play();
						player.setSpeed(0);
						rectGirl.setX(-400);
						 mplayer5.setOnEndOfMedia(() -> {
							 player.setSpeed(6);
						 });
					}
					
				}
			};
			HomeBaseTimer.start();
			
			//STAGE SECTION----------------------------------------------------------------------------------------------
			
			primaryStage.setScene(scene);
			primaryStage.show();
			//Title
			primaryStage.setTitle("R&R");
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
	
	private void handleInput() {
		
		//Smooth movement
		scene.setOnKeyPressed(new EventHandler<KeyEvent>(){
			public void handle(KeyEvent e)
			{
				
				if (e.getCode() == KeyCode.UP)
				{
					player.setDir(2);
					up =  true; 
					
				}

				else if (e.getCode() == KeyCode.DOWN)
				{
					player.setDir(3);
					down = true;
				}
				else if (e.getCode() == KeyCode.LEFT)
				{
					player.setDir(1);
					left = true;
				}

				else if (e.getCode() == KeyCode.RIGHT)
				{
					player.setDir(0);
					right = true;
				}
				else if (e.getCode()==KeyCode.CONTROL)
				{ 
					player.setSpeed(10);     
				}
				
			
				
			}
		});
	
		
		scene.setOnKeyReleased(new EventHandler<KeyEvent>(){
			public void handle(KeyEvent e)
			{
				
				
				if (e.getCode() == KeyCode.UP)
				{
					up =  false; 
					player.setDir(8);
				}
				else if (e.getCode() == KeyCode.DOWN)
				{
					down = false;
					player.setDir(5);
				}
				else if (e.getCode() == KeyCode.LEFT)
				{
					left = false;
					player.setDir(7);
				}
				else if (e.getCode() == KeyCode.RIGHT)
				{
					right = false;
					player.setDir(6);
				}
				else if (e.getCode()==KeyCode.CONTROL)
				{
					player.setSpeed(6);
				}

			}

		});
			
		}
	


	//Update the environement, position of light and also player
	private void update() {
		handleInput();
		
		 // Update the position of the light source based on the player's position
		 environmentManager.updateLightSourcePosition(player.getX(), player.getY(), player.getDir());
		//Smooth Movement
		if (up==true)
		{
			if (test==false && player.getY() >0)
			{
				player.moveUp();
			}
			else if (test==true && player.getY()>0)
			{
				player.moveUp();
			}
		}
		else if (down==true /*&& player.getY()<imgHouse.getHeight()-player.getHeight()&&test==false*/)
		{
			if (test==false && player.getY()<imgHouse.getHeight()-player.getHeight())
			{
				player.moveDown();
			}
			else if (test==true && player.getY()<gp.screenHeight-player.getHeight())
			{
				player.moveDown();
			}
		}
		else if (right==true)
		{
			if (player.getX()<imgHouse.getWidth()-player.getWidth()&&test==false)
			{
				player.moveEast();
			}
			else if (test==true && player.getX()<gp.screenWidth-player.getWidth())
			{
				player.moveEast();
			}
		}
		else if (left==true )
		{
			if (player.getX() >0&&test==false)
			{
				player.moveWest();
			}
			
			if (test==true && player.getX()>0)
			{
				player.moveWest();
			}
		}
		
		
		
		
		
player.getNode();

//Camera

	    camera.update(player.getX(), player.getY(), scene.getWidth(), scene.getHeight());

	    // Set the camera translation to the root
	    root.getTransforms().setAll(camera.getTranslate());
	
    }
	
	
	private void comboClick(ComboBox C)
	{
		if (C.getValue().equals("Micheal"))
		{
			ivMonster.setImage(imgMich);
			root2.add(ivMonster, 2, 3);
		}
		
		if (C.getValue().equals("TheWendigo"))
		{
			ivMonster.setImage(imgWend);
			root2.add(ivMonster, 2, 3);
		}
		
		if (C.getValue().equals("TheClown"))
		{
			ivMonster.setImage(imgClown);
			root2.add(ivMonster, 2, 3);
		}
		
		if (C.getValue().equals("TheAngel"))
		{
			ivMonster.setImage(imgAng);
			root2.add(ivMonster, 2, 3);
		}
	}
	
	
	// Bubble Sort algorithm for sorting in descending order
    private void bubbleSort(ArrayList<Integer> list) {
        int n = list.size();
        boolean swapped;

        do {
            swapped = false;

            for (int i = 1; i < n; i++) {
                if (list.get(i - 1) < list.get(i)) {
                    // Swap list.get(i-1) and list.get(i)
                    int temp = list.get(i - 1);
                    list.set(i - 1, list.get(i));
                    list.set(i, temp);
                    swapped = true;
                }
            }

            // After each pass, the largest element is at the end, so reduce the range
            n--;
        } while (swapped);
    }
	
	
}
