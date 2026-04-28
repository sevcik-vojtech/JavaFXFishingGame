package fishinggame.Entities;

import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

import static java.lang.Math.abs;

public class Hook extends Movable {
  private ImageView sprite;
  int spriteOffsetX;
  int spriteOffsetY;
  boolean caught;
  Fish caughtFish;

  public Hook(double x, double y){
    super(x, y);
    Image hookImage = new Image("hook.png");
    sprite = new ImageView(hookImage);
    spriteOffsetX = (int)hookImage.getWidth()/2;
    spriteOffsetY = (int)hookImage.getHeight()/2;
    sprite.setX(x - spriteOffsetX);
    sprite.setY(y - spriteOffsetY);
    caught = false;
  }

  @Override
  public void setPosX(double posX) {
    this.posX = posX;
    sprite.setX(posX - spriteOffsetX);
  }
  @Override
  public void setPosY(double posY) {
    this.posY = posY;
    sprite.setY(posY - spriteOffsetY);
  }

  public void setSprite(ImageView sprite) {
    this.sprite = sprite;
  }
  public void setCaught(boolean c){ this.caught = c; }
  public void setCaughtFish(Fish c){ this.caughtFish = c; }

  public ImageView getSprite(){
    return sprite;
  }
  public boolean getCaught(){ return this.caught; }
  public Fish getCaughtFish(){ return caughtFish; }

  public void move(double grav, double lineLength, double bobberX, double bobberY, double dTime){
    grav *= 5; // Hook needs to be more responsive
    setVelocityY(getVelocityY() + (grav * dTime));

    if(bobberY < FishingView.WATER_LEVEL && lineLength > 300){
      lineLength = 300;
    }

    double dx = getPosX() - bobberX;
    double dy = getPosY() - bobberY;
    double currentDist = Math.sqrt(dx * dx + dy * dy);

    // Line
    if (currentDist > lineLength) {
      // Set hook to be at the end of the line
      double ratio = lineLength / currentDist;
      setPosX(bobberX + dx * ratio);
      setPosY(bobberY + dy * ratio);

      // Normalize vector
      double nx = dx / currentDist;
      double ny = dy / currentDist;

      // Velocity in the direction of the line
      double velLine = getVelocityX() * nx + getVelocityY() * ny;

      // Remove velocity component moving away from bobber
      if(velLine > 0){
        setVelocityX(getVelocityX() - velLine * nx);
        setVelocityY(getVelocityY() - velLine * ny);
      }

      // Damping
      double dampingFactor = Math.pow(0.7, dTime * 60); // 60 - target FPS
      setVelocityX(getVelocityX() * dampingFactor);
      setVelocityY(getVelocityY() * dampingFactor);
    }

    // Condition fixes jitter
    if(abs(getPosX() - bobberX) >= 0.1){
      // Apply velocity
      setPosX(getPosX() + getVelocityX() * dTime * 100);
      setPosY(getPosY() + getVelocityY() * dTime * 100);
    }

    if(bobberX <= 240){
      reset();
    }
  }
}
