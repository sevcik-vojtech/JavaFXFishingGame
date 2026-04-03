package fishinggame.Views;

import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class ShopView {
  Group worldLayer;
  Group uiLayer;
  Pane shopPane;

  final int RESOLUTION_X;
  final int RESOLUTION_Y;

  public ShopView(int resX, int resY){
    RESOLUTION_X = resX;
    RESOLUTION_Y = resY;

    worldLayer = new Group();
    uiLayer = new Group();
    shopPane = new Pane();
    shopPane.getChildren().addAll(worldLayer, uiLayer);
    generateShopWindow();
  }

  private final AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
    }
  };

  public void assets(){

  }

  public void controls(){

  }

  public Pane getShopPane(){
    return shopPane;
  }

  private void generateShopWindow(){
    HBox items = new HBox();
    items.getChildren().add(shopItem("Blue bobber", 300));
    items.getChildren().add(shopItem("Red bobber", 450));
    items.getChildren().add(shopItem("Yellow bobber", 600));
    items.getChildren().add(shopItem("Purple bobber", 900));

    uiLayer.getChildren().add(items);
  }

  private VBox shopItem(String name, Integer price){
    VBox itemBox = new VBox();

    Label itemName = new Label(name);
    itemBox.getChildren().add(itemName);

    Label itemPrice = new Label(price.toString());
    itemBox.getChildren().add(itemPrice);

    Button purchaseButton = new Button("Purchase");
    purchaseButton.setOnAction(event -> {

    });
    itemBox.getChildren().add(purchaseButton);

    return itemBox;
  }
}
