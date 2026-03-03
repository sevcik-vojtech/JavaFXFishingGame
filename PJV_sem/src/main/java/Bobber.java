import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Bobber {
  private double posX, posY, velocityX, velocityY;
  private final double startX, startY;
  private Circle sprite;

  Bobber(Double x, Double y, Double s, Color c){
    posX = x;
    posY = y;
    startX = x;
    startY = y;
    velocityX = 0;
    velocityY = 0;
    sprite = new Circle(x, y, s, c);
  }

  public void setPosX(double posX) {
    this.posX = posX;
    sprite.setCenterX(posX);
  }
  public void setPosY(double posY) {
    this.posY = posY;
    sprite.setCenterY(posY);
  }

  public void setVelocityX(double vel){ velocityX = vel; }
  public void setVelocityY(double vel){ velocityY = vel; }

  public void setSprite(Circle sprite) {
    this.sprite = sprite;
  }

  public void setSpriteColor(Color c) {
    this.sprite.setFill(c);
  }
  public void setSpriteRadius(double s) {
    this.sprite.setRadius(s);
  }

  public double getVelocityX(){ return velocityX; }
  public double getVelocityY(){ return velocityY; }
  public double getPosX(){
    return posX;
  }
  public double getPosY(){
    return posY;
  }
  public Circle getSprite(){
    return sprite;
  }

  public void reset(){
    setPosX(startX);
    setPosY(startY);
    setVelocityX(0);
    setVelocityY(0);
  }

  public boolean move(double grav, int reelSpeed, int waterLevel, boolean reelingIn, boolean start){
    // Gravity
    setVelocityY(getVelocityY() + grav);

    // Reeling in
    if(reelingIn) {
      setVelocityX(getVelocityX() - reelSpeed);
      if(getPosX() <= 200){
        reset();
        start = false;
      }
    }

    // Move right/left
    setPosX(getPosX() + getVelocityX());
    setPosY(getPosY() + getVelocityY());

    // Water
    if (getPosY() > waterLevel) {
      setPosY(waterLevel);
      setVelocityX(0);
    }

    return start;
  }

}
