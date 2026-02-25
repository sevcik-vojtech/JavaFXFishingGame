import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Bobber {
  private Double posX, posY;
  private Circle sprite;

  Bobber(Double x, Double y, Double s, Color c){
    posX = x;
    posY = y;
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
  public void setSprite(Circle sprite) {
    this.sprite = sprite;
  }

  public void setSpriteColor(Color c) {
    this.sprite.setFill(c);
  }
  public void setSpriteRadius(double s) {
    this.sprite.setRadius(s);
  }

  public Double getPosX(){
    return posX;
  }
  public Double getPosY(){
    return posY;
  }
  public Circle getSprite(){
    return sprite;
  }
}
