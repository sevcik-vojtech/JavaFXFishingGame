import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import static java.lang.Math.abs;

public class Fish extends Movable {
  String species;
  double weight;
  Circle sprite;
  boolean caught;
  final double HOOK_TOLERANCE = 0.1;

  Fish(double x, double y, double w, String s){
    super(x, y);
    species = s;
    weight = w;
    sprite = new Circle(x, y, 5, Color.YELLOW);
    caught = false;
  }

  @Override
  public void setPosX(double posX) {
    this.posX = posX;
    sprite.setCenterX(posX);
  }
  @Override
  public void setPosY(double posY) {
    this.posY = posY;
    sprite.setCenterY(posY);
  }

  public void setSprite(Circle sprite) { this.sprite = sprite; }
  public void setSpriteColor(Color c) { this.sprite.setFill(c); }
  public void setSpriteRadius(double s) { this.sprite.setRadius(s); }
  public void setSpecies(String s) { this.species = s; }
  public void setWeight(double w) { this.weight = w; }

  public String getSpecies(){ return species; }
  public double getWeight(){ return weight; }
  public Circle getSprite(){ return sprite; }

  public void move(int waterLevel, double hookX, double hookY){
    if(caught){
      setPosX(hookX);
      setPosY(hookY);
    }

    if(abs(getPosX() - hookX) < HOOK_TOLERANCE && abs(getPosY() - hookY) < HOOK_TOLERANCE){
      caught = true;
    }
  }
}













