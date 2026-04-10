package fishinggame.Views;

import fishinggame.Entities.Bobber;
import fishinggame.Entities.Fish;
import fishinggame.Entities.Hook;
import fishinggame.GameState;
import javafx.animation.AnimationTimer;
import javafx.geometry.Orientation;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class FishingView {
  Group worldLayer;
  Group uiLayer;
  Pane fishingPane;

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
  final double BOBBER_START_X = 200;
  final double BOBBER_START_Y = 200;
  final double WATER_LEVEL = BOBBER_START_Y + 150;
  final double FLOOR_LEVEL = WATER_LEVEL + 10000;
  final double OPPOSITE_BANK = 10000;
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
    fishingPane.getChildren().addAll(worldLayer, uiLayer);
    bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y, BOBBER_SIZE, Color.RED);
    hook = new Hook(BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH, 5, Color.GREEN);
    fish = new ArrayList<>();
    rodBobberLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y);
    bobberHookLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH);
    start = false;
    reelingIn = false;
    onMarket = onM;

    generateFish();
    updateCamera(hook.getPosX(), hook.getPosY());
    buildScene();
  }

  public double calculateDeltaTime() {
    long currentTime = System.nanoTime();

    // Calculate difference in nanoseconds
    long elapsedNanos = currentTime - lastTime;

    // Update lastTime for the next frame
    lastTime = currentTime;

    // Convert to seconds (1 billion nanoseconds = 1 second)
    // We return a double so we can handle tiny fractions of time
    return elapsedNanos / 1_000_000_000.0;
  }

  private final AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
    double deltaTime = calculateDeltaTime();
     for(Fish f : fish){
       f.move(hook, deltaTime);
     }

     if(!start)
       return;

     // changes start based on reelingIn
     start = bobber.move(GRAVITY, reelInSpeed, WATER_LEVEL, reelingIn, start, deltaTime);
     hook.move(GRAVITY, WATER_LEVEL, lineLength, bobber.getPosX(), bobber.getPosY(), deltaTime);
     updateCamera(hook.getPosX(), hook.getPosY());

     // Catch reeled in fish
     if(bobber.getPosX() == BOBBER_START_X && bobber.getPosY() == BOBBER_START_Y && hook.getCaught()){
       hook.setCaught(false);
       state.getFishBasket().add(hook.getCaughtFish().getSpecies());
       fish.remove(hook.getCaughtFish());
       worldLayer.getChildren().remove(hook.getCaughtFish().getSprite());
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

    /*
    balanceLabel = new Label("Coins: " + state.getCoins());
    balanceLabel.setLayoutY(25);
    uiLayer.getChildren().add(balanceLabel);
     */

    basketLabel = new Label();
    basketLabel.setLayoutY(40);
    uiLayer.getChildren().add(basketLabel);

    worldLayer.getChildren().add(rodBobberLine);
    worldLayer.getChildren().add(bobberHookLine);
  }

  public void controls(){
    sliderX = new Slider(0, maxThrowPower, 0);
    sliderX.setLayoutX(BOBBER_START_X);
    sliderX.setLayoutY(BOBBER_START_Y + 80);
    sliderX.setPrefWidth(SLIDER_LENGTH);
    sliderX.setMaxWidth(SLIDER_LENGTH);
    worldLayer.getChildren().add(sliderX);

    sliderY = new Slider(0, maxThrowPower, 0);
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

    Button marketButton = new Button("<- Market");
    marketButton.setOnAction(event -> onMarket.run());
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
  }

  public void buildScene(){
    controls();
    assets();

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
      if(!state.getFishBasket().isFull()) {
        castRod(sliderX.getValue(), sliderY.getValue(), state.getLineLength() * sliderLength.getValue());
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
    generateFishSpecies(10, "Bass", WATER_LEVEL, 700, BOBBER_START_X + 40, 2000);
    generateFishSpecies(5, "Catfish", 700, 1000, BOBBER_START_X + 40, 2000);
  }

  public void generateFishSpecies(int n, String species, double boundT,
                              double boundB, double boundL, double boundR){
    for(int i = 0; i < n; i++){
      double destX = ThreadLocalRandom.current().nextInt((int) boundL, (int) boundR + 1);
      double destY = ThreadLocalRandom.current().nextInt((int) boundT, (int) boundB + 1);
      Fish f = new Fish(destX, destY, i, 10, species, boundT, boundB, boundL, boundR);
      fish.add(f);
    }
  }

  public void updateCamera(double hookX, double hookY) {
    double tx = ((double)RESOLUTION_X / 2) - hookX;
    double ty = ((double)RESOLUTION_Y / 2) - hookY;

    // Apply the movement to the world container
    worldLayer.setTranslateX(tx);
    worldLayer.setTranslateY(ty);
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
