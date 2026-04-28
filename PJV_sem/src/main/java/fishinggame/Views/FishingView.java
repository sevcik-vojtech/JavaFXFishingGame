package fishinggame.Views;

import fishinggame.Entities.Bobber;
import fishinggame.Entities.Fish;
import fishinggame.Entities.FishSpecies.Bass;
import fishinggame.Entities.FishSpecies.Catfish;
import fishinggame.Entities.FishSpecies.LakeLobster;
import fishinggame.Entities.FishSpecies.LakeSquid;
import fishinggame.Entities.Hook;
import fishinggame.GameState;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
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

  // Controls
  Slider sliderX;
  Slider sliderLength;

  // Outside behavior
  Runnable onMarket;

  // State
  GameState state;
  boolean start;
  boolean reelingIn;

  // Attributes
  double lineLength = 0;

  // Constants
  final int RESOLUTION_X;
  final int RESOLUTION_Y;
  final public static double BOBBER_START_X = 200;
  final public static double BOBBER_START_Y = 200;
  final public static double WATER_LEVEL = 350;
  final public static double FLOOR_LEVEL = WATER_LEVEL + 950;
  final public static double BANK = 240;
  final public static double OPPOSITE_BANK = 8000;
  final double GRAVITY = 50;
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
    bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y);
    hook = new Hook(BOBBER_START_X, BOBBER_START_Y + INITIAL_LINE_LENGTH);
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
        start = bobber.move(GRAVITY, WATER_LEVEL, reelingIn, deltaTime);
        hook.move(GRAVITY, lineLength, bobber.getPosX(), bobber.getPosY(), deltaTime);
        updateCamera(hook.getPosX(), hook.getPosY());
      }

     // Catch reeled in fish
     if(!start && hook.getCaught()){
       hook.setCaught(false);
       state.getFishBasket().add(hook.getCaughtFish());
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
    // Background
    ImageView background = new ImageView(new Image("test_background.png", 10000, 3000, true, true));
    background.setX(-2000);
    background.setY(-1201);
    worldLayer.getChildren().add(background);

    /*Line waterSurface = new Line(BOBBER_START_X, WATER_LEVEL, OPPOSITE_BANK, WATER_LEVEL);
    worldLayer.getChildren().add(waterSurface);*/

    /*Rectangle shore = new Rectangle(BOBBER_START_X + 10040, FLOOR_LEVEL, Color.GREEN);
    shore.setX(-10000);
    shore.setY(BOBBER_START_Y + 100);
    worldLayer.getChildren().add(shore);*/

    worldLayer.getChildren().add(rodBobberLine);
    worldLayer.getChildren().add(bobberHookLine);
  }

  public void controls(){
    VBox labelPlusSliderXBox = new VBox();
    labelPlusSliderXBox.setSpacing(2);
    labelPlusSliderXBox.setLayoutX(BOBBER_START_X);
    labelPlusSliderXBox.setLayoutY(BOBBER_START_Y + 60);

    Label sliderXLabel = new Label("Cast Power");
    sliderX = new Slider(0, 1, 0);
    sliderX.setPrefWidth(SLIDER_LENGTH);
    sliderX.setMaxWidth(SLIDER_LENGTH);

    labelPlusSliderXBox.getChildren().addAll(sliderXLabel, sliderX);
    worldLayer.getChildren().add(labelPlusSliderXBox);

    HBox labelPlusSliderLengthBox = new HBox();
    labelPlusSliderLengthBox.setSpacing(5);
    labelPlusSliderLengthBox.setLayoutX(BOBBER_START_X - 110);
    labelPlusSliderLengthBox.setLayoutY(BOBBER_START_Y);

    Label sliderLengthLabel = new Label("Line length");

    sliderLength = new Slider(0, 1, 0);
    sliderLength.setOrientation(Orientation.VERTICAL);
    sliderLength.setPrefHeight(INITIAL_LINE_LENGTH + 10);
    sliderLength.setMaxHeight(INITIAL_LINE_LENGTH + 10);
    sliderLength.setScaleY(-1);

    labelPlusSliderLengthBox.getChildren().addAll(sliderLengthLabel, sliderLength);
    worldLayer.getChildren().add(labelPlusSliderLengthBox);

    HBox topBar = new HBox();
    topBar.setPadding(new Insets(5));
    topBar.prefWidthProperty().bind(fishingPane.widthProperty());
    uiLayer.getChildren().add(topBar);

    // Top left box
    VBox topLeftBox = new VBox();
    Button marketButton = new Button("<- Market");
    marketButton.setOnAction(event -> onMarket.run());
    basketLabel = new Label();
    topLeftBox.getChildren().addAll(marketButton, basketLabel);

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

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

    topBar.getChildren().addAll(topLeftBox, spacer, resetButton);
  }

  public void buildScene(){
    worldLayer.getChildren().clear();
    uiLayer.getChildren().clear();
    assets();
    controls();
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
                sliderX.getValue() * state.getCastPower(),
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
    for(int i = 0; i < 15; i++){ fish.add(new Bass(i)); }
    for(int i = 15; i < 35; i++){ fish.add(new Catfish(i)); }
    for(int i = 35; i < 40; i++){ fish.add(new LakeLobster(i)); }
    for(int i = 40; i < 50; i++){ fish.add(new LakeSquid(i)); }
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
