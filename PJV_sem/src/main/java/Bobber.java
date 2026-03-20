import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Bobber extends Movable {
  //private double posX, posY, velocityX, velocityY;
  //private final double startX, startY;
  private Circle sprite;

  Bobber(double x, double y, double s, Color c){
    super(x, y);
    sprite = new Circle(x, y, s, c);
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

  public void setSprite(Circle sprite) {
    this.sprite = sprite;
  }
  public void setSpriteColor(Color c) {
    this.sprite.setFill(c);
  }
  public void setSpriteRadius(double s) {
    this.sprite.setRadius(s);
  }

  public Circle getSprite(){
    return sprite;
  }

  public boolean move(double grav, int reelSpeed, double waterLevel, boolean reelingIn, boolean start){
    // Gravity
    setVelocityY(getVelocityY() + grav);

    // Reeling in
    if(reelingIn) {
      setVelocityX(getVelocityX() - reelSpeed);
      if(getPosX() <= 240){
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
