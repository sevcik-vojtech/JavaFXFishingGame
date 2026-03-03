import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Hook extends Movable{
  private Circle sprite;

  Hook(double x, double y, double s, Color c){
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

  public void move(double grav, int reelSpeed, int waterLevel, int lineLength, boolean reelingIn){
    // Slowed movement underwater
    if(getPosY() > waterLevel){
      grav *= 0.5;
      reelSpeed *= 0.5;
      setVelocityX(0);
      setVelocityY(0);
    }

    // Gravity
    setVelocityY(getVelocityY() + grav);

    // Reeling in
    if(reelingIn) {
      setVelocityX(getVelocityX() - reelSpeed);
      if(getPosX() <= 200){
        reset();
      }
    }

    // Move right/left
    setPosX(getPosX() + getVelocityX());
    setPosY(getPosY() + getVelocityY());

    // Line length
    if (getPosY() > waterLevel + lineLength) {
      setPosY(waterLevel + lineLength);
      setVelocityX(0);
    }
  }
}
