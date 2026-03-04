import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.concurrent.ThreadLocalRandom;

import static java.lang.Math.abs;

public class Fish extends Movable {
  String species;
  double weight;
  Circle sprite;
  boolean caught;
  double destX, destY;
  final double HOOK_TOLERANCE = 1;
  final double SEARCH_RADIUS = 30;
  final double WATER_LEVEL;
  final double FLOOR_LEVEL;
  final double BOUND_L;
  final double BOUND_R;
  final double MOVEMENT_SPEED;

  Fish(double x, double y, double w, String s, double wl, double fl, double bl, double br){
    super(x, y);
    species = s;
    weight = w;
    sprite = new Circle(x, y, 5, Color.BLUE);
    caught = false;
    destX = x;
    destY = y;
    WATER_LEVEL = wl;
    FLOOR_LEVEL = fl;
    BOUND_L = bl;
    BOUND_R = br;
    MOVEMENT_SPEED = 1;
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

  public void move(double hookX, double hookY){
    if(caught){
      setPosX(hookX);
      setPosY(hookY);
    }

    // get hooked
    if(abs(getPosX() - hookX) < HOOK_TOLERANCE &&
       abs(getPosY() - hookY) < HOOK_TOLERANCE){
      caught = true;
      return;
    }

    // follow hook
    if(abs(getPosX() - hookX) < SEARCH_RADIUS &&
       abs(getPosY() - hookY) < SEARCH_RADIUS){
      setVelocityX((getPosX() - hookX) * -0.1);
      setVelocityY((getPosY() - hookY) * -0.1);
    }
    else{ // AI
      // in dest => new dest
      if(abs(getPosX() - destX) < HOOK_TOLERANCE &&
         abs(getPosY() - destY) < HOOK_TOLERANCE){
        destX = ThreadLocalRandom.current().nextInt((int) BOUND_L, (int) BOUND_R + 1);
        destY = ThreadLocalRandom.current().nextInt((int) WATER_LEVEL, (int) FLOOR_LEVEL + 1);
      }

      // move to dest
      double diffX = destX - getPosX();
      double diffY = destY - getPosY();
      double distance = Math.sqrt(diffX * diffX + diffY * diffY);

      setVelocityX((diffX / distance) * MOVEMENT_SPEED);
      setVelocityY((diffY / distance) * MOVEMENT_SPEED);
    }

    // move based on velocity
    setPosX(getPosX() + getVelocityX());
    setPosY(getPosY() + getVelocityY());
  }
}













