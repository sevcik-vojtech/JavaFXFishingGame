import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Bobber {
  private Integer posX, posY;
  private Circle sprite;

  Bobber(Integer x, Integer y, Double s, Color c){
    posX = x;
    posY = y;
    sprite = new Circle(s, c);
  }

  public void setPosX(int posX) {
    this.posX = posX;
  }
  public void setPosY(int posY) {
    this.posY = posY;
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

  public Integer getPosX(){
    return posX;
  }
  public Integer getPosY(){
    return posY;
  }
  public Circle getSprite(){
    return sprite;
  }
}
