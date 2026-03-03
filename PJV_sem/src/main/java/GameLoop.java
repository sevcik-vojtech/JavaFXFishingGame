import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Orientation;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseButton;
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
  final double GRAVITY = 0.5;

  Bobber bobber = new Bobber(BOBBER_START_X, BOBBER_START_Y, BOBBER_SIZE, Color.BLUE);
  Hook hook = new Hook(BOBBER_START_X, BOBBER_START_Y, 5, Color.GREEN);
  Line rodBobberLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y);
  Line bobberHookLine = new Line(BOBBER_START_X, BOBBER_START_Y, BOBBER_START_X, BOBBER_START_Y);
  Boolean start = false;
  Boolean reelingIn = false;

  // movement handler
  private AnimationTimer timer = new AnimationTimer() {
    @Override
    public void handle(long now) {
      if(!start)
        return;

      // changes start based on reelingIn
      start = bobber.move(GRAVITY, REEL_IN_SPEED, WATER_LEVEL, reelingIn, start);
      hook.move(GRAVITY, WATER_LEVEL, 100, bobber.getPosX());

      // Draw fishline
      // TODO ugly
      rodBobberLine.setEndX(bobber.getPosX());
      rodBobberLine.setEndY(bobber.getPosY());
      bobberHookLine.setStartX(bobber.getPosX());
      bobberHookLine.setStartY(bobber.getPosY());
      bobberHookLine.setEndX(hook.getPosX());
      bobberHookLine.setEndY(hook.getPosY());
      
    }
  };

  // Scene
  @Override
  public void start(Stage stage) {
    Group root = new Group();
    Scene scene = new Scene(root, RESOLUTION_X, RESOLUTION_Y);

    controls(root, scene);
    assets(root);

    root.getChildren().add(bobber.getSprite());
    root.getChildren().add(hook.getSprite());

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

    root.getChildren().add(rodBobberLine);
    root.getChildren().add(bobberHookLine);
  }

  public void controls(Group root, Scene scene){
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
        bobber.setVelocityX(sliderX.getValue());
        bobber.setVelocityY(sliderY.getValue() * -1);
        hook.setVelocityX(sliderX.getValue());
        hook.setVelocityY(sliderY.getValue() * -1);
        start = true;
      }
    });
    root.getChildren().add(startButton);

    Button resetButton = new Button("RESET");
    resetButton.setLayoutX(RESOLUTION_X - 50);
    resetButton.setOnAction(event -> {
      bobber.reset();
      hook.reset();
      // TODO ugly
      rodBobberLine.setEndX(BOBBER_START_X);
      rodBobberLine.setEndY(BOBBER_START_Y);
      bobberHookLine.setStartX(BOBBER_START_X);
      bobberHookLine.setStartY(BOBBER_START_Y);
      bobberHookLine.setEndX(BOBBER_START_X);
      bobberHookLine.setEndY(BOBBER_START_Y);


      start = false;
    });
    root.getChildren().add(resetButton);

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
  }

  public static void main(String[] args){
    launch();
  }
}

