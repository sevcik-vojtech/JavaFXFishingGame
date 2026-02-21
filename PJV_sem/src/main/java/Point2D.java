package main.java;

public class Point2D {
  Double x, y;

  Point2D(Double x_pos, Double y_pos){
    x = x_pos;
    y = y_pos;
  }

  Double dist(Point2D other){
    return Math.sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
  }
}
