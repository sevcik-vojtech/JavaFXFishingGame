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
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class GameLoop extends Application {
  final int WATER_LEVEL = 200;
  final int MAX_THROW_POWER = 20;
  final int REEL_IN_SPEED = 3;
  final double BOBBER_START_X = 100;
  final double BOBBER_START_Y = 100;
  final double BOBBER_SIZE = 10;
  final int RESOLUTION_X = 800;
  final int RESOLUTION_Y = 450;

  Group root;
  Bobber bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y, BOBBER_SIZE, Color.BLUE);
  Boolean start = false;
  Boolean reelingIn = false;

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
      if(reelingIn) {
        velocityX -= REEL_IN_SPEED;
        if(bobber.getPosX() <= 200){
          resetBobber();
        }
      }

      bobber.setPosX(bobber.getPosX() + velocityX);
      bobber.setPosY(bobber.getPosY() + velocityY);

      // Water
      if (bobber.getPosY() > WATER_LEVEL) {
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

    controls(root);
    assets(root);

    root.getChildren().add(bobber.getSprite());

    scene.setOnMousePressed(event -> {
      if (event.getButton() == MouseButton.PRIMARY) { // Check for Left Click
        reelingIn = true;
      }
    });

    scene.setOnMouseReleased(event -> {
      if (event.getButton() == MouseButton.PRIMARY) {
        reelingIn = false;
      }
    });

    stage.setTitle("Mi Bombo");
    stage.setScene(scene);
    stage.show();
    timer.start();
  }

  public void assets(Group root){
    Line waterSurface = new Line(0, WATER_LEVEL, RESOLUTION_X, WATER_LEVEL);
    root.getChildren().add(waterSurface);

    Circle rodTop = new Circle(BOBBER_START_X, BOBBER_START_Y, 5, Color.RED);
    root.getChildren().add(rodTop);

    Rectangle shore = new Rectangle(200, 350, Color.GREEN);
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
      if(bobber.getPosX() == BOBBER_START_X && bobber.getPosY() == BOBBER_START_Y){
        velocityX = sliderX.getValue();
        velocityY = sliderY.getValue() * -1;
        start = true;
      }
    });
    root.getChildren().add(startButton);

    Button resetButton = new Button("RESET");
    resetButton.setLayoutX(RESOLUTION_X - 50);
    resetButton.setOnAction(event -> {
      resetBobber();
    });
    root.getChildren().add(resetButton);
  }

  public void resetBobber(){
    bobber.setPosX(BOBBER_START_X);
    bobber.setPosY(BOBBER_START_Y);
    velocityX = 0;
    velocityY = 0;
    start = false;
  }

  public static void main(String[] args){
    launch();
  }
}

