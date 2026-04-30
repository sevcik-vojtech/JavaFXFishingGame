package fishinggame.Entities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.AudioClip;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.net.URL;

public class Bobber extends Movable {
  private ImageView sprite;
  private final int spriteOffset;
  private int reelInSpeed = 3;
  private boolean firstDip;

  AudioClip waterDropSound;

  public Bobber(double x, double y){
    super(x, y);
    Image bobberImage = new Image("bobber.png");
    spriteOffset = (int)bobberImage.getWidth()/2;
    sprite = new ImageView(bobberImage);
    sprite.setX(x - spriteOffset);
    sprite.setY(y - spriteOffset);
    firstDip = true;

    URL resource = getClass().getResource("/sounds/water_drop.mp3");
    waterDropSound = new AudioClip(resource.toString());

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

  public boolean move(double grav, double waterLevel, boolean reelingIn, double dTime){
    // Reeling in
    if(reelingIn){
      setVelocityX( - reelInSpeed);
      if(getPosX() <= 240){
        reset();
        firstDip = true;
        return false;
      }
    }

    // Apply movement
    setPosX(getPosX() + getVelocityX() * dTime * 100);
    if(getPosY() < waterLevel){
      // Gravity
      setVelocityY(getVelocityY() + (grav * dTime));
      setPosY(getPosY() + getVelocityY() * dTime * 100);
    }

    // Water
    if(getPosY() >= waterLevel) {
      setPosY(waterLevel);
      setVelocityY(0);
      if(!reelingIn){
        setVelocityX(0);
      }
      if(firstDip){
        firstDip = false;
        waterDropSound.play();
      }
    }

    return true;
  }

}
