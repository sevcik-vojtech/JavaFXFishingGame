
import java.awt.*;

public class Fish {
  String species;
  Double weight;
  Point2D pos, cur_speed;

  Fish(String s, Double w, Point2D p){
    species = s;
    weight = w;
    pos = p;
  }

  String getSpecies(){
    return species;
  }

  Double getWeight(){
    return weight;
  }

  Point2D getPos(){
    return pos;
  }

  Point2D getCur_speed(){
    return cur_speed;
  }


}
