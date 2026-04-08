package fishinggame;

public class GameState {
  private FishBasket fishBasket;
  private int coins;
  private double lineLength;
  private SCREEN screenState;
  private PriceList pricelist;

  public enum SCREEN{
    FISHING,
    SHOP
  }

  GameState(){
    fishBasket = new FishBasket();
    coins = 10000;
    lineLength = 200;
    screenState = SCREEN.FISHING;
    pricelist = new PriceList();
  }

  public void clearBasket(){
    fishBasket = new FishBasket();
  }

  public int getPrice(String item){
    return pricelist.getPrice(item);
  }

  public void setCoins(int val){ this.coins = val; }
  public void addCoins(int val){ this.coins += val; }
  public void setLineLength(double val){ this.lineLength = val; }
  public void setScreenState(SCREEN s){ this.screenState = s; }

  public FishBasket getFishBasket(){ return fishBasket; }
  public int getCoins(){ return coins; }
  public double getLineLength(){ return lineLength; }
  public SCREEN getScreenState() { return screenState; }
}
