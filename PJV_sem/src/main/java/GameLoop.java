import java.util.ArrayList;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GameLoop extends Application {
  //static ArrayList<Fish> fishes = new ArrayList<>();
  //static Boolean run = true;

  @Override
  public void start(Stage stage) {
    Label label = new Label("Hello, JavaFX!");

    StackPane root = new StackPane(label);
    Scene scene = new Scene(root, 400, 200);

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

