package fishinggame.Entities;

public class Movable {
  protected double posX, posY, velocityX, velocityY;
  protected final double startX, startY;

  Movable(double x, double y){
    posX = x;
    posY = y;
    startX = x;
    startY = y;
    velocityX = 0;
    velocityY = 0;
  }

  public void setPosX(double x){ posX = x; }
  public void setPosY(double y){ posY = y; }
  public void setVelocityX(double vel){ velocityX = vel; }
  public void setVelocityY(double vel){ velocityY = vel; }

  public double getVelocityX(){ return velocityX; }
  public double getVelocityY(){ return velocityY; }
  public double getPosX(){
    return posX;
  }
  public double getPosY(){
    return posY;
  }

  public void reset(){
    setPosX(startX);
    setPosY(startY);
    setVelocityX(0);
    setVelocityY(0);
  }
}
