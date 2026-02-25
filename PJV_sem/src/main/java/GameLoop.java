import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXML;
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
  Circle circle;

  // movement
  private double velocityX = 10;
  private double velocityY = -10;
  private double gravity = 0.5;

  // movement handler
  private AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
      velocityY += gravity;

      circle.setCenterY(circle.getCenterY() + velocityY);
      circle.setCenterX(circle.getCenterX() + velocityX);

      // Water
      if (circle.getCenterY() > 200) {
        velocityY *= 0.5;
        velocityX *= 0.2;
        gravity = 0.3;
      }
    }
  };

  // scene
  @Override
  public void start(Stage stage) {
    root = new Group();
    Scene scene = new Scene(root, 800, 450);

    Slider sliderX = new Slider(0, 20, 0);
    root.getChildren().add(sliderX);

    Slider sliderY = new Slider(0, 20, 0);
    root.getChildren().add(sliderY);

    Button startButton = new Button("YEET!");
    root.getChildren().add(startButton);

    Line waterSurface = new Line(0, 200, 800, 200);
    root.getChildren().add(waterSurface);

    Rectangle shore = new Rectangle(200, 350, Color.GREEN);
    shore.setY(200);
    root.getChildren().add(shore);

    circle = new Circle(10, Color.BLUE);
    circle.setCenterX(100.0f);
    circle.setCenterY(100.0f);
    root.getChildren().add(circle);

    stage.setTitle("Mi Bombo");
    stage.setScene(scene);
    stage.show();
    timer.start();
  }

  public static void main(String[] args){
    launch();
  }
}

