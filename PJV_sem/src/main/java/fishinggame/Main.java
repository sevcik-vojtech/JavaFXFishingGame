package fishinggame;

import fishinggame.Views.FishingView;
import fishinggame.Views.ShopView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;

public class Main extends Application {
  Scene scene;
  GameState gameState;
  FishingView fishingView;
  ShopView shopView;

  final int RESOLUTION_X = 1200;
  final int RESOLUTION_Y = 740;

  public Main(){
    super();
    gameState = new GameState();
    fishingView = new FishingView(gameState, RESOLUTION_X, RESOLUTION_Y, this::onMarket);
    shopView = new ShopView(gameState, RESOLUTION_X, RESOLUTION_Y, this::onLake);
    scene = new Scene(fishingView.getFishingPane(), RESOLUTION_X, RESOLUTION_Y);
  }

  // Scene
  @Override
  public void start(Stage stage){
    mouseControls();

    stage.setTitle("Mr. McHoppins' rainy day");
    stage.setScene(scene);
    stage.show();
    fishingView.getTimer().start();
  }

  public void mouseControls(){
    scene.setOnMousePressed(event -> {
      if(event.getButton() == MouseButton.PRIMARY){ // Check for Left Click
        fishingView.onMousePressed();
      }
    });

    scene.setOnMouseReleased(event -> {
      if(event.getButton() == MouseButton.PRIMARY){
        fishingView.onMouseReleased();
      }
    });
  }

  public void onMarket(){
    shopView.buildScene(); // Rebuild the whole scene
    scene.setRoot(shopView.getShopPane());
    gameState.setScreenState(GameState.SCREEN.SHOP);
  }

  public void onLake(){
    fishingView.buildScene();
    scene.setRoot(fishingView.getFishingPane());
    gameState.setScreenState(GameState.SCREEN.FISHING);
  }

  public static void main(String[] args){
    launch();
  }
}

