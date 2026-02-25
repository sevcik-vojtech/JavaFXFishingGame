import java.util.ArrayList;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class GameLoop extends Application {
  //static ArrayList<Fish> fishes = new ArrayList<>();
  //static Boolean run = true;

  @Override
  public void start(Stage stage) {
    Group root = new Group();
    Scene scene = new Scene(root, 800, 450);

    Label label = new Label("Hello, JavaFX!");
    root.getChildren().add(label);

    Circle circle = new Circle();
    circle.setCenterX(300.0f);
    circle.setCenterY(135.0f);
    circle.setRadius(10);

    root.getChildren().add(circle);

    stage.setTitle("JavaFX Test");
    stage.setScene(scene);
    stage.show();
  }

  public static void main(String[] args){
    launch();
    /*Tackle tackle = new Tackle(new Point2D(0.0, 0.0), new Point2D(1.0, 1.0));
    Fish test_fish = new Fish("Bass", 2.3, new Point2D(1.0, 1.0));
    fishes.add(test_fish);

    while(run){
      for(Fish fish : fishes){
        if(fish.pos.dist(tackle.pos) <= Math.sqrt(2))
          System.out.println("Fish caught!");
      }
      run = false;
    }*/

  }
}

