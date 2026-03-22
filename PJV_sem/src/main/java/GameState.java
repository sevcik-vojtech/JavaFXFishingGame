public class GameState {
  private FishBasket fishBasket;
  private int coins;

  GameState(){
    fishBasket = new FishBasket();
    coins = 0;
  }

  public void setCoins(int val){
    this.coins = val;
  }

  public FishBasket getFishBasket(){
    return fishBasket;
  }

  public int getCoins() {
    return coins;
  }
}
