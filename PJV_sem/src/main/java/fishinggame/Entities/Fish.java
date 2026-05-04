package fishinggame.Entities;

import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.concurrent.ThreadLocalRandom;
import static java.lang.Math.abs;
import javafx.scene.media.AudioClip;

public class Fish extends Movable {
  // Attributes
  int id;
  double weight;
  int cost;
  double movementSpeed;
  String species;
  ImageView sprite;
  int spriteOffsetX;
  int spriteOffsetY;

  // Internal variables
  boolean caught;
  double destX, destY;
  private boolean isResting;
  private long waitEndTime = 0;
  boolean facingLeft;
  AudioClip biteSound;

  // Constants
  final double HOOK_TOLERANCE = 1;
  final double SEARCH_RADIUS = 30;
  final double BOUND_T;
  final double BOUND_B;
  final double BOUND_L;
  final double BOUND_R;

  // Random spawn within bounds
  public Fish(int id, double weight, int cost,
              double movementSpeed, String species, ImageView sprite, int spriteOffsetX,
              double boundT, double boundB, double boundL, double boundR){
    int x = ThreadLocalRandom.current().nextInt((int)boundL, (int)boundR + 1);
    int y = ThreadLocalRandom.current().nextInt((int)boundT, (int)boundB + 1);
    super(x, y);
    this.id = id;
    this.weight = weight;
    this.cost = cost;
    this.movementSpeed = movementSpeed;
    this.species = species;
    this.sprite = sprite;
    this.spriteOffsetX = spriteOffsetX;
    spriteOffsetY = (int)sprite.getImage().getHeight()/2;
    this.sprite.setX(x - this.spriteOffsetX);
    this.sprite.setY(y - spriteOffsetY);
    BOUND_T = boundT;
    BOUND_B = boundB;
    BOUND_L = boundL;
    BOUND_R = boundR;

    caught = false;
    destX = x;
    destY = y;
    facingLeft = true;
    isResting = true;

    URL resource = getClass().getResource("/sounds/fish_bite.mp3");
    if(resource != null) {
      biteSound = new AudioClip(resource.toString());
    }
  }

  // Spawn at (x, y)
  public Fish(double x, double y, int id, double weight, int cost,
              double movementSpeed, String species, ImageView sprite, int spriteOffsetX,
              double boundT, double boundB, double boundL, double boundR){
    super(x, y);
    this.id = id;
    this.weight = weight;
    this.cost = cost;
    this.movementSpeed = movementSpeed;
    this.species = species;
    this.sprite = sprite;
    this.spriteOffsetX = spriteOffsetX;
    spriteOffsetY = (int)sprite.getImage().getHeight()/2;
    this.sprite.setX(x - this.spriteOffsetX);
    this.sprite.setY(y - spriteOffsetY);
    BOUND_T = boundT;
    BOUND_B = boundB;
    BOUND_L = boundL;
    BOUND_R = boundR;

    caught = false;
    destX = x;
    destY = y;
    facingLeft = true;
    isResting = true;

    URL resource = getClass().getResource("/sounds/fish_bite.mp3");
    if(resource != null) {
      biteSound = new AudioClip(resource.toString());
    }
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

  public void setSprite(ImageView sprite) { this.sprite = sprite; }
  public void setSpecies(String s) { this.species = s; }
  public void setWeight(double w) { this.weight = w; }
  public void setCost(int c) { this.cost = c; }
  public void setId(int i) { this.id = i; }

  public String getSpecies(){ return species; }
  public double getWeight(){ return weight; }
  public int getCost(){ return cost; }
  public ImageView getSprite(){ return sprite; }
  public int getId(){ return id; }

  private void faceTheRightWay(){
    if((destX < this.posX && !facingLeft) ||
       (destX > this.posX && facingLeft)){
      flip();
    }
  }

  private void flip(){
    sprite.setScaleX(sprite.getScaleX() * -1);
    facingLeft = !facingLeft;
    if(spriteOffsetX == 4){
      spriteOffsetX = (int)sprite.getImage().getWidth() - 4;
    }
    else{
      spriteOffsetX = 4;
    }
  }

  public void move(Hook hook, double dTime){
    if(caught){
      setPosX(hook.getPosX());
      setPosY(hook.getPosY());
      return;
    }

    // get hooked
    if(abs(getPosX() - hook.getPosX()) < HOOK_TOLERANCE &&
       abs(getPosY() - hook.getPosY()) < HOOK_TOLERANCE &&
       !hook.getCaught()){
      caught = true;
      hook.setCaught(true);
      hook.setCaughtFish(this);
      biteSound.play();
      if(!facingLeft){
        flip();
      }
      return;
    }

    // follow hook
    if(abs(getPosX() - hook.getPosX()) < SEARCH_RADIUS &&
       abs(getPosY() - hook.getPosY()) < SEARCH_RADIUS &&
       !hook.getCaught()){
      destX = hook.getPosX();
      destY = hook.getPosY();
      faceTheRightWay();
    }
    else if(isResting){
      if(System.currentTimeMillis() < waitEndTime){ // Still waiting
        return;
      }
      else{ // Waiting ended
        isResting = false;
        destX = ThreadLocalRandom.current().nextInt((int) BOUND_L, (int) BOUND_R + 1);
        destY = ThreadLocalRandom.current().nextInt((int) BOUND_T, (int) BOUND_B + 1);
        faceTheRightWay();
      }
    }
    else if(abs(getPosX() - destX) < HOOK_TOLERANCE && // AI
            abs(getPosY() - destY) < HOOK_TOLERANCE){  // in dest => rest
      isResting = true;
      int waitDuration = ThreadLocalRandom.current().nextInt(0, 3000 + 1); // Waits 0 - 3 s
      waitEndTime = System.currentTimeMillis() + waitDuration;

      setVelocityX(0);
      setVelocityY(0);
      return;
    }

    // set velocity to dest
    double diffX = destX - getPosX();
    double diffY = destY - getPosY();
    double distance = Math.sqrt(diffX * diffX + diffY * diffY);
    double speedModX = ThreadLocalRandom.current().nextInt(5, 10 + 1);
    double speedModY = ThreadLocalRandom.current().nextInt(5, 10 + 1);
    setVelocityX((diffX / distance) * movementSpeed * (speedModX / 10));
    setVelocityY((diffY / distance) * movementSpeed * (speedModY / 10));

    // move based on velocity
    setPosX(getPosX() + getVelocityX() * dTime);
    setPosY(getPosY() + getVelocityY() * dTime);
  }
}













