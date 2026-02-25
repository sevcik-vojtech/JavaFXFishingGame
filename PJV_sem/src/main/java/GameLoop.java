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
  Group root;
  Bobber bobber = new Bobber(100.0, 100.0, 10.0, Color.BLUE);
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
      if (bobber.getSprite().getCenterY() > 200) {
        bobber.setPosY(200);
        velocityX = 0;
        /*velocityY *= 0.5;
        gravity = 0.3;*/
      }
    }
  };

  // scene
  @Override
  public void start(Stage stage) {
    root = new Group();
    Scene scene = new Scene(root, 800, 450);

    // Controls
    Slider sliderX = new Slider(0, 20, 0);
    sliderX.setLayoutY(180);
    sliderX.setLayoutX(60);
    root.getChildren().add(sliderX);

    Slider sliderY = new Slider(0, 20, 0);
    sliderY.setOrientation(Orientation.VERTICAL);
    root.getChildren().add(sliderY);

    Button startButton = new Button("YEET!");
    startButton.setLayoutY(170);
    startButton.setOnAction(event -> {
      velocityX = sliderX.getValue();
      velocityY = sliderY.getValue() * -1;
      start = true;
    });
    root.getChildren().add(startButton);

    Button resetButton = new Button("RESET");
    resetButton.setLayoutX(750);
    resetButton.setOnAction(event -> {
      bobber.setPosX(100.0);
      bobber.setPosY(100.0);
      start = false;
    });
    root.getChildren().add(resetButton);

    // Graphics
    Line waterSurface = new Line(0, 200, 800, 200);
    root.getChildren().add(waterSurface);

    Rectangle shore = new Rectangle(200, 350, Color.GREEN);
    shore.setY(200);
    root.getChildren().add(shore);

    root.getChildren().add(bobber.getSprite());

    stage.setTitle("Mi Bombo");
    stage.setScene(scene);
    stage.show();
    timer.start();
  }

  public static void main(String[] args){
    launch();
  }
}

