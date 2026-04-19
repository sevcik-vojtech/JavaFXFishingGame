package fishinggame.Entities;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import static java.lang.Math.abs;

public class Hook extends Movable {
  private ImageView sprite;
  int spriteOffset;
  boolean caught;
  Fish caughtFish;
  boolean firstTug = false;

  public Hook(double x, double y, double s, Color c){
    super(x, y);
    Image hookImage = new Image("hook.png");
    sprite = new ImageView(hookImage);
    spriteOffset = (int)hookImage.getWidth()/2;
    sprite.setX(x - spriteOffset);
    sprite.setY(y);
    caught = false;
  }

  @Override
  public void setPosX(double posX) {
    this.posX = posX;
    sprite.setX(posX - spriteOffset);
  }
  @Override
  public void setPosY(double posY) {
    this.posY = posY;
    sprite.setY(posY);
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
    setVelocityY(getVelocityY() + grav);

    double dx = getPosX() - bobberX;
    double dy = getPosY() - bobberY;
    double currentDist = Math.sqrt(dx * dx + dy * dy);

    // Line
    if (currentDist > lineLength) {
      firstTug = true;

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
      setVelocityX(getVelocityX() * 0.7);
      setVelocityY(getVelocityY() * 0.7);
    }

    // Second condition fixes jitter
    if(firstTug && abs(getPosX() - bobberX) >= 0.1){
      // Apply velocity
      setPosX(getPosX() + getVelocityX() * dTime * 100);
      setPosY(getPosY() + getVelocityY() * dTime * 100);
    }

    if(bobberX <= 240){
      reset();
      firstTug = false;
    }
  }
}
