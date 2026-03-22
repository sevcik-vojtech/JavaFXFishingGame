import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class GameLoop extends Application {
  // Scene
  Group root;
  Group uiLayer;
  Pane rootPlusUi;
  Scene scene;

  // Entities
  Bobber bobber;
  Hook hook;
  ArrayList<Fish> fish;
  FishBasket fishBasket;

  // Assets
  Line rodBobberLine;
  Line bobberHookLine;
  Label basketLabel;

  // States
  boolean start;
  boolean reelingIn;
  boolean market = false;

  // Attributes
  double maxLineLength = 500;
  double lineLength = 0;
  int reelInSpeed = 3;
  int maxThrowPower = 20;

  // Constants
  final int RESOLUTION_X = 1280;
  final int RESOLUTION_Y = 720;
  final double BOBBER_START_X = 200;
  final double BOBBER_START_Y = 200;
  final double WATER_LEVEL = BOBBER_START_Y + 150;
  final double FLOOR_LEVEL = WATER_LEVEL + 10000;
  final double OPPOSITE_BANK = 10000;
  final double BOBBER_SIZE = 10;
  final double GRAVITY = 0.5;
  final double INITIAL_LINE_LENGTH = 40;

  public GameLoop(){
    super();
    root = new Group();
    uiLayer = new Group();
    rootPlusUi = new Pane();
    rootPlusUi.getChildren().addAll(root, uiLayer);
    scene = new Scene(rootPlusUi, RESOLUTION_X, RESOLUTION_Y);
    bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y, BOBBER_SIZE, Color.RED);
    hook = new Hook(BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH, 5, Color.GREEN);
    fish = new ArrayList<>();
    fishBasket = new FishBasket();
    rodBobberLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y);
    bobberHookLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH);
    start = false;
    reelingIn = false;

    generateFish();
    updateCamera(hook.getPosX(), hook.getPosY());
  }

  // movement handler
  private final AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
    for(Fish f : fish){
      f.move(hook);
    }

    if(!start)
      return;

    // changes start based on reelingIn
    start = bobber.move(GRAVITY, reelInSpeed, WATER_LEVEL, reelingIn, start);
    hook.move(GRAVITY, WATER_LEVEL, lineLength, bobber.getPosX(), bobber.getPosY());
    updateCamera(hook.getPosX(), hook.getPosY());

    // Catch reeled in fish
    if(bobber.getPosX() == BOBBER_START_X && bobber.getPosY() == BOBBER_START_Y && hook.getCaught()){
      hook.setCaught(false);
      fishBasket.add(hook.getCaughtFish().getSpecies());
      fish.remove(hook.getCaughtFish());
      root.getChildren().remove(hook.getCaughtFish().getSprite());
      printBasket();
    }

    drawFishline();
    }
  };

  // Scene
  @Override
  public void start(Stage stage) {
    controls();
    assets();

    root.getChildren().add(bobber.getSprite());
    root.getChildren().add(hook.getSprite());
    for(Fish f : fish){
      root.getChildren().add(f.getSprite());
    }

    stage.setTitle("Mr. McHoppins' rainy day");
    stage.setScene(scene);
    stage.show();
    timer.start();
  }

  public void assets(){
    Line waterSurface = new Line(BOBBER_START_X, WATER_LEVEL, OPPOSITE_BANK, WATER_LEVEL);
    root.getChildren().add(waterSurface);

    Rectangle shore = new Rectangle(BOBBER_START_X + 10040, FLOOR_LEVEL, Color.GREEN);
    shore.setX(-10000);
    shore.setY(BOBBER_START_Y + 100);
    root.getChildren().add(shore);

    basketLabel = new Label();
    basketLabel.setLayoutY(25);
    uiLayer.getChildren().add(basketLabel);

    root.getChildren().add(rodBobberLine);
    root.getChildren().add(bobberHookLine);
  }

  public void controls(){
    Slider sliderX = new Slider(0, maxThrowPower, 0);
    sliderX.setLayoutY(WATER_LEVEL - 20);
    sliderX.setLayoutX(60);
    sliderX.setLayoutY(BOBBER_START_Y + 80);
    root.getChildren().add(sliderX);

    Slider sliderY = new Slider(0, maxThrowPower, 0);
    sliderY.setOrientation(Orientation.VERTICAL);
    root.getChildren().add(sliderY);

    Slider sliderLength = new Slider(0, maxLineLength, 0);
    sliderLength.setLayoutX(120);
    sliderLength.setOrientation(Orientation.VERTICAL);
    root.getChildren().add(sliderLength);

    Button marketButton = new Button("Market");
    marketButton.setOnAction(event -> {
      bobber.reset();
      hook.reset();
      drawFishline();
      start = false;
      updateCamera(-1000, BOBBER_START_Y);
    });
    uiLayer.getChildren().add(marketButton);

    Button resetButton = new Button("RESET");
    resetButton.setLayoutX(RESOLUTION_X - 50);
    resetButton.setOnAction(event -> {
      bobber.reset();
      hook.reset();
      drawFishline();
      start = false;
      updateCamera(hook.getPosX(), hook.getPosY());
    });
    uiLayer.getChildren().add(resetButton);

    scene.setOnMousePressed(event -> {
      if (event.getButton() == MouseButton.PRIMARY) { // Check for Left Click
        if(start){
          reelingIn = true;
        }
        else{
          if(!fishBasket.isFull()) {
            castRod(sliderX.getValue(), sliderY.getValue(), sliderLength.getValue());
          }
        }
      }
    });

    scene.setOnMouseReleased(event -> {
      if (event.getButton() == MouseButton.PRIMARY) {
        reelingIn = false;
      }
    });
  }

  public void drawFishline(){
    rodBobberLine.setEndX(bobber.getPosX());
    rodBobberLine.setEndY(bobber.getPosY());
    bobberHookLine.setStartX(bobber.getPosX());
    bobberHookLine.setStartY(bobber.getPosY());
    bobberHookLine.setEndX(hook.getPosX());
    bobberHookLine.setEndY(hook.getPosY());
  }

  public void generateFish(){
    generateSpecies(10, "Bass", WATER_LEVEL, 700, BOBBER_START_X + 40, 2000);
    generateSpecies(5, "Catfish", 700, 1000, BOBBER_START_X + 40, 2000);
  }

  public void generateSpecies(int n, String species, double boundT,
                           double boundB, double boundL, double boundR){
    for(int i = 0; i < n; i++){
      double destX = ThreadLocalRandom.current().nextInt((int) boundL, (int) boundR + 1);
      double destY = ThreadLocalRandom.current().nextInt((int) boundT, (int) boundB + 1);
      Fish f = new Fish(destX, destY, i, 10, species, boundT, boundB, boundL, boundR);
      fish.add(f);
    }
  }

  void castRod(double sliderX, double sliderY, double sliderLength){
    if(bobber.getPosX() == BOBBER_START_X && bobber.getPosY() == BOBBER_START_Y){
      bobber.setVelocityX(sliderX);
      bobber.setVelocityY(sliderY * -1);
      hook.setVelocityX(sliderX);
      hook.setVelocityY(sliderY * -1);
      lineLength = sliderLength;
      start = true;
    }
  }

  public void updateCamera(double hookX, double hookY) {
    double tx = ((double)RESOLUTION_X / 2) - hookX;
    double ty = ((double)RESOLUTION_Y / 2) - hookY;

    // Apply the movement to the world container
    root.setTranslateX(tx);
    root.setTranslateY(ty);
  }

  void printBasket(){
    basketLabel.setText(fishBasket.toString());
  }

  public static void main(String[] args){
    launch();
  }
}

