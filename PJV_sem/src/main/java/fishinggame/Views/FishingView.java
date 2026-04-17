package fishinggame.Views;

import fishinggame.Entities.Bobber;
import fishinggame.Entities.Fish;
import fishinggame.Entities.FishSpecies.Bass;
import fishinggame.Entities.FishSpecies.Catfish;
import fishinggame.Entities.Hook;
import fishinggame.GameState;
import javafx.animation.AnimationTimer;
import javafx.geometry.Orientation;
import javafx.geometry.Side;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class FishingView {
  Group worldLayer;
  Group uiLayer;
  Pane fishingPane;
  Pane worldPane;

  // Entities
  Bobber bobber;
  Hook hook;
  ArrayList<Fish> fish;

  // Assets
  Line rodBobberLine;
  Line bobberHookLine;
  Label basketLabel;
  Label balanceLabel;

  // Controls
  Slider sliderX;
  Slider sliderY;
  Slider sliderLength;

  // Outside behavior
  Runnable onMarket;

  // State
  GameState state;
  boolean start;
  boolean reelingIn;

  // Attributes
  double maxLineLength = 500;
  double lineLength = 0;
  int reelInSpeed = 3;
  int maxThrowPower = 20;

  // Constants
  final int RESOLUTION_X;
  final int RESOLUTION_Y;
  final public static double BOBBER_START_X = 200;
  final public static double BOBBER_START_Y = 200;
  final public static double WATER_LEVEL = 350;
  final double FLOOR_LEVEL = WATER_LEVEL + 1000;
  final double OPPOSITE_BANK = 6000;
  final double BOBBER_SIZE = 10;
  final double GRAVITY = 0.5;
  final double INITIAL_LINE_LENGTH = 40;
  final double SLIDER_LENGTH = 100;

  private long lastTime = System.nanoTime();

  public FishingView(GameState s, int resX, int resY, Runnable onM){
    RESOLUTION_X = resX;
    RESOLUTION_Y = resY;
    state = s;
    worldLayer = new Group();
    uiLayer = new Group();
    fishingPane = new Pane();
    worldPane = new Pane();
    worldPane.getChildren().add(worldLayer);
    fishingPane.getChildren().addAll(worldPane, uiLayer);
    bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y, BOBBER_SIZE, Color.RED);
    hook = new Hook(BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH, 5, Color.GREEN);
    fish = new ArrayList<>();
    rodBobberLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y);
    bobberHookLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH);
    start = false;
    reelingIn = false;
    onMarket = onM;

    // Backround
    Image backroundImage = new Image("test_backround.png");
    double focalX = BOBBER_START_X;
    double focalY = BOBBER_START_Y + INITIAL_LINE_LENGTH;
    double tx = ((double)RESOLUTION_X / 2) - focalX;
    double ty = ((double)RESOLUTION_Y / 2) - focalY;
    BackgroundSize worldSize = new BackgroundSize(
      6000,
      1350,
      false, false, false, false
    );
    BackgroundImage background = new BackgroundImage(
      backroundImage,
      BackgroundRepeat.NO_REPEAT,
      BackgroundRepeat.NO_REPEAT,
      new BackgroundPosition(
        Side.LEFT, tx, false, // Position the image's (0,0) at the calculated tx
        Side.TOP, ty, false    // Position the image's (0,0) at the calculated ty
      ),
      worldSize
    );
    worldPane.setBackground(new Background(background));

    generateFish();
    updateCamera(hook.getPosX(), hook.getPosY());
    buildScene();
  }

  public double calculateDeltaTime() {
    long currentTime = System.nanoTime();
    long elapsedNanos = currentTime - lastTime;
    lastTime = currentTime;

    // To seconds
    return elapsedNanos / 1_000_000_000.0;
  }

  private final AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
    double deltaTime = calculateDeltaTime();
     for(Fish f : fish){
       f.move(hook, deltaTime);
     }

     // changes start based on reelingIn
      if(start){
        start = bobber.move(GRAVITY, reelInSpeed, WATER_LEVEL, reelingIn, deltaTime);
        hook.move(GRAVITY, lineLength, bobber.getPosX(), bobber.getPosY(), deltaTime);
        updateCamera(hook.getPosX(), hook.getPosY());
      }

     // Catch reeled in fish
     if(!start && hook.getCaught()){
       hook.setCaught(false);
       state.getFishBasket().add(hook.getCaughtFish().getSpecies());
       fish.remove(hook.getCaughtFish());
       worldLayer.getChildren().remove(hook.getCaughtFish().getSprite());
       hook.setCaughtFish(null);
       printBasket();
     }

     drawFishline();
    }
  };

  public AnimationTimer getTimer(){
    return this.timer;
  }

  public Pane getFishingPane(){
    return this.fishingPane;
  }

  public void assets(){
    Line waterSurface = new Line(BOBBER_START_X, WATER_LEVEL, OPPOSITE_BANK, WATER_LEVEL);
    worldLayer.getChildren().add(waterSurface);

    Rectangle shore = new Rectangle(BOBBER_START_X + 10040, FLOOR_LEVEL, Color.GREEN);
    shore.setX(-10000);
    shore.setY(BOBBER_START_Y + 100);
    worldLayer.getChildren().add(shore);

    worldLayer.getChildren().add(rodBobberLine);
    worldLayer.getChildren().add(bobberHookLine);
  }

  public void controls(){
    sliderX = new Slider(0, 1, 0);
    sliderX.setLayoutX(BOBBER_START_X);
    sliderX.setLayoutY(BOBBER_START_Y + 80);
    sliderX.setPrefWidth(SLIDER_LENGTH);
    sliderX.setMaxWidth(SLIDER_LENGTH);
    worldLayer.getChildren().add(sliderX);

    sliderY = new Slider(0, 1, 0);
    sliderY.setOrientation(Orientation.VERTICAL);
    sliderY.setLayoutY(BOBBER_START_Y - SLIDER_LENGTH);
    sliderY.setLayoutX(BOBBER_START_X - 40);
    sliderY.setPrefHeight(SLIDER_LENGTH);
    sliderY.setMaxHeight(SLIDER_LENGTH);
    worldLayer.getChildren().add(sliderY);

    sliderLength = new Slider(0, 1, 0);
    sliderLength.setLayoutX(BOBBER_START_X + 20);
    sliderLength.setLayoutY(BOBBER_START_Y);
    sliderLength.setOrientation(Orientation.VERTICAL);
    sliderLength.setPrefHeight(INITIAL_LINE_LENGTH);
    sliderLength.setMaxHeight(INITIAL_LINE_LENGTH);
    sliderLength.setScaleY(-1);
    worldLayer.getChildren().add(sliderLength);

    VBox topLeftBox = new VBox();
    uiLayer.getChildren().add(topLeftBox);

    Button marketButton = new Button("<- Market");
    marketButton.setOnAction(event -> onMarket.run());
    topLeftBox.getChildren().add(marketButton);

    basketLabel = new Label();
    topLeftBox.getChildren().add(basketLabel);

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
  }

  public void buildScene(){
    worldLayer.getChildren().clear();
    uiLayer.getChildren().clear();
    controls();
    assets();
    printBasket();

    worldLayer.getChildren().add(bobber.getSprite());
    worldLayer.getChildren().add(hook.getSprite());
    for(Fish f : fish){
      worldLayer.getChildren().add(f.getSprite());
    }
  }

  public void onMousePressed(){
    if(start){
      reelingIn = true;
    }
    else{
      if(!state.getFishBasket().isFull() && sliderX.getValue() != 0) {
        castRod(sliderX.getValue() * state.getCastPower(),
                sliderY.getValue() * state.getCastPower(),
                sliderLength.getValue() * state.getLineLength());
      }
    }
  }

  public void onMouseReleased(){
    reelingIn = false;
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

  public void generateFish(){
    for(int i = 0; i < 10; i++){ fish.add(new Bass(i)); }
    for(int i = 10; i < 15; i++){ fish.add(new Catfish(i)); }
  }

  public void updateCamera(double hookX, double hookY) {
    double tx = ((double)RESOLUTION_X / 2) - hookX;
    double ty = ((double)RESOLUTION_Y / 2) - hookY;

    // Apply the movement to the world container
    worldPane.setTranslateX(tx);
    worldPane.setTranslateY(ty);
  }

  void printBasket(){
    basketLabel.setText(state.getFishBasket().toString());
  }

  public void drawFishline(){
    rodBobberLine.setEndX(bobber.getPosX());
    rodBobberLine.setEndY(bobber.getPosY());
    bobberHookLine.setStartX(bobber.getPosX());
    bobberHookLine.setStartY(bobber.getPosY());
    bobberHookLine.setEndX(hook.getPosX());
    bobberHookLine.setEndY(hook.getPosY());
  }

}
