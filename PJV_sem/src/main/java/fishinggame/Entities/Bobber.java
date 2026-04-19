package fishinggame.Entities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Bobber extends Movable {
  private ImageView sprite;
  private final int spriteOffset;

  public Bobber(double x, double y, double s, Color c){
    super(x, y);
    Image bobberImage = new Image("bobber.png");
    spriteOffset = (int)bobberImage.getWidth()/2;
    sprite = new ImageView(bobberImage);
    sprite.setX(x - spriteOffset);
    sprite.setY(y - spriteOffset);

  }

  @Override
  public void setPosX(double posX) {
    this.posX = posX;
    sprite.setX(posX - spriteOffset);
  }
  @Override
  public void setPosY(double posY) {
    this.posY = posY;
    sprite.setY(posY - spriteOffset);
  }

  public void setSprite(ImageView sprite) {
    this.sprite = sprite;
  }

  public ImageView getSprite(){
    return sprite;
  }

  public boolean move(double grav, int reelSpeed, double waterLevel, boolean reelingIn, double dTime){
    // Gravity
    setVelocityY(getVelocityY() + grav);

    // Reeling in
    if(reelingIn){
      setVelocityX(getVelocityX() - reelSpeed);
      if(getPosX() <= 240){
        reset();
        return false;
      }
    }

    // Apply movement
    setPosX(getPosX() + getVelocityX() * dTime * 100);
    setPosY(getPosY() + getVelocityY() * dTime * 100);

    // Water
    if(getPosY() > waterLevel) {
      setPosY(waterLevel);
      setVelocityY(0);
      setVelocityX(0);
    }

    //System.out.println("(" + getPosX() + ", " + getPosY() + ")");
    return true;
  }

}
