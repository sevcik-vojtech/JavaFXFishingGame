import java.awt.*;

public class Fish {
  String species;
  Double weight;
  Point2D pos, cur_speed, mov_speed;

  Fish(String s, Double w, Point2D p, Point2D ms){
    species = s;
    weight = w;
    pos = p;
    mov_speed = ms;
  }


}
