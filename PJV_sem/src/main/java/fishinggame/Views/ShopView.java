package fishinggame.Views;

import fishinggame.GameState;
import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;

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
    Button lakeButton = new Button("Lake ->");
    lakeButton.setLayoutX(RESOLUTION_X - 70);
    lakeButton.setOnAction(event -> onLake.run());
    uiLayer.getChildren().add(lakeButton);

    balanceLabel = new Label("Coins: " + state.getCoins());
    balanceLabel.setLayoutY(25);
    balanceLabel.setLayoutX(RESOLUTION_X - 70);
    uiLayer.getChildren().add(balanceLabel);
  }

  public void buildScene(){
    worldLayer.getChildren().clear();
    uiLayer.getChildren().clear();
    assets();
    controls();

    generateShopWindow();
  }

  public Pane getShopPane(){
    return shopPane;
  }

  public void sellAllFish(){
    for(Map.Entry<String, Integer> entry : state.getFishBasket().getBasket().entrySet()){
      state.addCoins(state.getPrice(entry.getKey()) * entry.getValue());
    }
    state.getFishBasket().clearBasket();
    balanceLabel.setText("Coins: " + state.getCoins());
  }

  private void generateShopWindow(){
    HBox items = new HBox();
    Button sellAllFishButton = new Button("Sell all fish");
    sellAllFishButton.setPrefSize(225, 300);
    sellAllFishButton.setOnAction(e -> sellAllFish());
    items.getChildren().add(sellAllFishButton);
    // TODO link balanceLabel to the actual value of coins
    items.getChildren().add(
      shopItem(
        "Line",
        "Adds 50cm of line to catch deeper-living fish",
        300,
        () -> {
          if(state.getCoins() >= 300){
            state.setLineLength(state.getLineLength() + 50);
            state.setCoins(state.getCoins() - 300);
            balanceLabel.setText("Coins: " + state.getCoins());
          }
        })
    );
    items.getChildren().add(
      shopItem(
        "Rod upgrade",
        "Upgrades your rod to cast further",
        450,
        () -> {
          if(state.getCoins() >= 450){
            state.setCastPower(state.getCastPower() + 2);
            state.setCoins(state.getCoins() - 450);
            balanceLabel.setText("Coins: " + state.getCoins());
          }
        })
    );
    items.getChildren().add(
      shopItem(
        "Yellow bobber",
        "DUMMY",
        600,
        () -> {})
    );
    items.getChildren().add(
      shopItem(
        "Purple bobber",
        "DUMMY",
        900,
        () -> {})
    );
    uiLayer.getChildren().add(items);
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
