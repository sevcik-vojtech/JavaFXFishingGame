package fishinggame.Views;

import fishinggame.GameState;
import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.media.AudioClip;

import java.net.URL;
import java.util.Map;

public class ShopView {
  Group worldLayer;
  Group uiLayer;
  Pane shopPane;

  // State
  GameState state;

  // Constants
  final int RESOLUTION_X;
  final int RESOLUTION_Y;

  AudioClip purchaseSound;

  // Outside behavior
  Runnable onLake;

  Label balanceLabel;

  public ShopView(GameState g, int resX, int resY,  Runnable onL){
    state = g;
    RESOLUTION_X = resX;
    RESOLUTION_Y = resY;

    worldLayer = new Group();
    uiLayer = new Group();
    shopPane = new Pane();

    onLake = onL;

    URL resource = getClass().getResource("/sounds/purchase.mp3");
    purchaseSound = new AudioClip(resource.toString());

    shopPane.getChildren().addAll(worldLayer, uiLayer);
    buildScene();
  }

  private final AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {}
  };

  public void assets(){

  }

  public void controls(){
    HBox hBox = new HBox();
    hBox.setPadding(new Insets(5));
    hBox.prefWidthProperty().bind(shopPane.widthProperty());
    uiLayer.getChildren().add(hBox);

    generateShopWindow(hBox);

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    VBox topRight = new VBox();
    Button lakeButton = new Button("Lake ->");
    lakeButton.setOnAction(event -> onLake.run());
    balanceLabel = new Label("Coins: " + state.getCoins());
    topRight.getChildren().addAll(lakeButton, balanceLabel);

    hBox.getChildren().addAll(spacer, topRight);
  }

  public void buildScene(){
    worldLayer.getChildren().clear();
    uiLayer.getChildren().clear();
    assets();
    controls();
  }

  public Pane getShopPane(){
    return shopPane;
  }

  public void sellAllFish(){
    int profit = state.getFishBasket().sellFish();
    state.addCoins(profit);
    balanceLabel.setText("Coins: " + state.getCoins());
    if(profit > 0) {
      purchaseSound.play();
    }
  }

  private void generateShopWindow(HBox items){
    Button sellAllFishButton = new Button("Sell all fish");
    sellAllFishButton.setPrefSize(225, 300);
    sellAllFishButton.setOnAction(e -> sellAllFish());
    items.getChildren().add(sellAllFishButton);
    items.getChildren().add(
      shopItem(
        "Line",
        "Adds 50cm of line to catch deeper-living fish",
        state.getPrice("Line"),
        () -> {
          if(state.getCoins() >= state.getPrice("Line") &&
             state.getLineLength() < 950){
            state.setLineLength(state.getLineLength() + 100);
            state.setCoins(state.getCoins() - state.getPrice("Line"));
            balanceLabel.setText("Coins: " + state.getCoins());
            purchaseSound.play();
          }
        })
    );
    items.getChildren().add(
      shopItem(
        "Rod upgrade",
        "Upgrades your rod to cast further",
        state.getPrice("Rod Upgrade"),
        () -> {
          if(state.getCoins() >= state.getPrice("Rod Upgrade") &&
             state.getCastPower() < 37){
            state.setCastPower(state.getCastPower() + 2);
            state.setCoins(state.getCoins() - state.getPrice("Rod Upgrade"));
            balanceLabel.setText("Coins: " + state.getCoins());
            purchaseSound.play();
          }
        })
    );
  }

  private VBox shopItem(String name, String desc, Integer price, Runnable onPurchase){
    VBox itemBox = new VBox(10);
    itemBox.setAlignment(Pos.CENTER);
    itemBox.setStyle(
      "-fx-background-color: #ffffff;" +  // White background
      "-fx-border-color: #cccccc;" +      // Light gray border
      "-fx-border-width: 2;" +            // Border thickness
      "-fx-border-radius: 10;" +          // Rounded corners
      "-fx-background-radius: 10;" +      // Match background to border
      "-fx-padding: 20;"                  // Space inside the "rectangle"
    );
    itemBox.setPrefSize(225, 300);
    itemBox.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

    Label itemName = new Label(name);
    itemName.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
    Label itemDesc = new Label(desc);
    Label itemPrice = new Label(price.toString());
    Button purchaseButton = new Button("Purchase");
    purchaseButton.setOnAction(event -> onPurchase.run());

    itemBox.getChildren().addAll(itemName, itemDesc, itemPrice, purchaseButton);

    return itemBox;
  }
}
