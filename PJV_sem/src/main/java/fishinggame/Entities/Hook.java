package fishinggame.Entities;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Hook extends Movable {
  private Circle sprite;
  boolean caught;
  Fish caughtFish;

  public Hook(double x, double y, double s, Color c){
    super(x, y);
    sprite = new Circle(x, y, s, c);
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

  public void setSprite(Circle sprite) {
    this.sprite = sprite;
  }
  public void setSpriteColor(Color c) {
    this.sprite.setFill(c);
  }
  public void setSpriteRadius(double s) {
    this.sprite.setRadius(s);
  }
  public void setCaught(boolean c){ this.caught = c; }
  public void setCaughtFish(Fish c){ this.caughtFish = c; }

  public Circle getSprite(){
    return sprite;
  }
  public boolean getCaught(){ return this.caught; }
  public Fish getCaughtFish(){ return caughtFish; }

  // TODO REDO
  public void move(double grav, double waterLevel, double lineLength, double bobberX, double bobberY, double dTime){
    // Slowed movement underwater
    grav *= 0.3;
    if(getPosY() > waterLevel){

      //setVelocityX(0);
      //setVelocityY(1);
    }

    // Gravity
    setVelocityY(getVelocityY() * dTime * 100 + grav);

    // Reeling in
    if(bobberX != getPosX()) {
      setVelocityX((getPosX() - bobberX) * -0.1);
      if(bobberX <= 240){
        reset();
      }
    }

    if(bobberY + lineLength != getPosY()) {
      setVelocityY((getPosY() - bobberY - lineLength) * -0.1);
    }

    // Move right/left, up/down
    setPosX(getPosX() + getVelocityX() * dTime * 100);
    setPosY(getPosY() + getVelocityY() * dTime * 100);

    // Line length
    if (getPosY() > waterLevel + lineLength) {
      setPosY(waterLevel + lineLength);
      setVelocityX(0);
    }
  }


  @Override
  public void reset(){
    setPosX(startX);
    setPosY(startY);
    setVelocityX(0);
    setVelocityY(0);
    caught = false;
  }
}
