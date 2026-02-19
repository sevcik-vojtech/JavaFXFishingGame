import java.util.ArrayList;

public class GameLoop {
  static ArrayList<Fish> fishes;
  static Boolean run = true;

  public static void main(String[] args){
    Tackle tackle = new Tackle(new Point2D(0.0, 0.0), new Point2D(1.0, 1.0));
    Fish test_fish = new Fish("Bass", 2.3, new Point2D(1.0, 1.0), new Point2D(0.0, 0.0));

    while(run){
      for(Fish f : fishes){

      }

    }
  }
}
