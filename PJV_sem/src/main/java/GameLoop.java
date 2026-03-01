import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.geometry.Orientation;
import javafx.geometry.VerticalDirection;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GameLoop extends Application {
  final int WATER_LEVEL = 200;
  final int MAX_THROW_POWER = 20;
  final double BOBBER_START_X = 100;
  final double BOBBER_START_Y = 100;
  final double BOBBER_SIZE = 10;
  final int RESOLUTION_X = 800;
  final int RESOLUTION_Y = 450;

  Group root;
  Bobber bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y, BOBBER_SIZE, Color.BLUE);
  Boolean start = false;

  // movement
  private double velocityX = 0;
  private double velocityY = 0;
  private double gravity = 0.5;

  // movement handler
  private AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
      if(!start)
        return;

      velocityY += gravity;

      bobber.getSprite().setCenterY(bobber.getSprite().getCenterY() + velocityY);
      bobber.getSprite().setCenterX(bobber.getSprite().getCenterX() + velocityX);

      // Water
      if (bobber.getSprite().getCenterY() > WATER_LEVEL) {
        bobber.setPosY(WATER_LEVEL);
        velocityX = 0;
      }
    }
  };

  // scene
  @Override
  public void start(Stage stage) {
    root = new Group();
    Scene scene = new Scene(root, RESOLUTION_X, RESOLUTION_Y);
    root.getChildren().add(bobber.getSprite());

    controls(root);
    assets(root);

    stage.setTitle("Mi Bombo");
    stage.setScene(scene);
    stage.show();
    timer.start();
  }

  public void assets(Group root){
    Line waterSurface = new Line(0, WATER_LEVEL, RESOLUTION_X, WATER_LEVEL);
    root.getChildren().add(waterSurface);

    Rectangle shore = new Rectangle(WATER_LEVEL, 350, Color.GREEN);
    shore.setY(WATER_LEVEL);
    root.getChildren().add(shore);
  }

  public void controls(Group root){
    Slider sliderX = new Slider(0, MAX_THROW_POWER, 0);
    sliderX.setLayoutY(WATER_LEVEL - 20);
    sliderX.setLayoutX(60);
    root.getChildren().add(sliderX);

    Slider sliderY = new Slider(0, MAX_THROW_POWER, 0);
    sliderY.setOrientation(Orientation.VERTICAL);
    root.getChildren().add(sliderY);

    Button startButton = new Button("YEET!");
    startButton.setLayoutY(WATER_LEVEL - 30);
    startButton.setOnAction(event -> {
      velocityX = sliderX.getValue();
      velocityY = sliderY.getValue() * -1;
      start = true;
    });
    root.getChildren().add(startButton);

    Button resetButton = new Button("RESET");
    resetButton.setLayoutX(RESOLUTION_X - 50);
    resetButton.setOnAction(event -> {
      bobber.setPosX(BOBBER_START_X);
      bobber.setPosY(BOBBER_START_Y);
      start = false;
    });
    root.getChildren().add(resetButton);
  }

  public static void main(String[] args){
    launch();
  }
}

