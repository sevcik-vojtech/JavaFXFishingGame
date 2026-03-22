package fishinggame.Entities;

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
  private boolean isResting = false;
  private long waitEndTime = 0;
  int id;

  final double HOOK_TOLERANCE = 1;
  final double SEARCH_RADIUS = 30;
  final double BOUND_T;
  final double BOUND_B;
  final double BOUND_L;
  final double BOUND_R;
  final double MOVEMENT_SPEED;

  public Fish(double x, double y, int i, double w, String s, double wl, double fl, double bl, double br){
    super(x, y);
    id = i;
    species = s;
    weight = w;
    sprite = new Circle(x, y, 5, Color.BLUE);
    caught = false;
    destX = x;
    destY = y;
    BOUND_T = wl;
    BOUND_B = fl;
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
  public void setId(int i) { this.id = i; }

  public String getSpecies(){ return species; }
  public double getWeight(){ return weight; }
  public Circle getSprite(){ return sprite; }
  public int getId(){ return id; }

  public void move(Hook hook){
    if(caught){
      setPosX(hook.getPosX());
      setPosY(hook.getPosY());
    }

    // get hooked
    if(abs(getPosX() - hook.getPosX()) < HOOK_TOLERANCE &&
       abs(getPosY() - hook.getPosY()) < HOOK_TOLERANCE &&
       !hook.getCaught()){
      caught = true;
      hook.setCaught(true);
      hook.setCaughtFish(this);
      return;
    }

    // follow hook
    if(abs(getPosX() - hook.getPosX()) < SEARCH_RADIUS &&
       abs(getPosY() - hook.getPosY()) < SEARCH_RADIUS &&
       !hook.getCaught()){
      destX = hook.getPosX();
      destY = hook.getPosY();
    }
    else if(isResting){
      if(System.currentTimeMillis() < waitEndTime){ // Still waiting
        return;
      }
      else{ // Waiting ended
        isResting = false;
        destX = ThreadLocalRandom.current().nextInt((int) BOUND_L, (int) BOUND_R + 1);
        destY = ThreadLocalRandom.current().nextInt((int) BOUND_T, (int) BOUND_B + 1);
      }
    }
    else if(abs(getPosX() - destX) < HOOK_TOLERANCE && // AI
            abs(getPosY() - destY) < HOOK_TOLERANCE){  // in dest => randomly choose new dest
      isResting = true;
      int waitDuration = ThreadLocalRandom.current().nextInt(0, 3000 + 1); // Waits 0 - 3 s
      waitEndTime = System.currentTimeMillis() + waitDuration;

      setVelocityX(0);
      setVelocityY(0);
      return;
    }

    // set velocity to dest
    double diffX = destX - getPosX();
    double diffY = destY - getPosY();
    double distance = Math.sqrt(diffX * diffX + diffY * diffY);
    double speedModX = ThreadLocalRandom.current().nextInt(5, 10 + 1);
    double speedModY = ThreadLocalRandom.current().nextInt(5, 10 + 1);
    setVelocityX((diffX / distance) * MOVEMENT_SPEED * (speedModX / 10));
    setVelocityY((diffY / distance) * MOVEMENT_SPEED * (speedModY / 10));

    // move based on velocity
    setPosX(getPosX() + getVelocityX());
    setPosY(getPosY() + getVelocityY());
  }

  /*@Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    Entities.Fish f = (Entities.Fish) o;
    return id == f.id;
  }

  @Override
  public int hashCode() {
    return Objects.hash(id);
  }*/
}













