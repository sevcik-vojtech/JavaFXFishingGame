package fishinggame;

public class GameState {
  private FishBasket fishBasket;
  private int coins;
  private SCREEN screenState;

  public enum SCREEN{
    FISHING,
    SHOP
  }

  GameState(){
    fishBasket = new FishBasket();
    coins = 0;
    screenState = SCREEN.FISHING;
  }

  public void setCoins(int val){ this.coins = val; }
  public void setScreenState(SCREEN s){ this.screenState = s; }

  public FishBasket getFishBasket(){ return fishBasket; }
  public int getCoins() { return coins; }
  public SCREEN getScreenState() { return screenState; }
}
