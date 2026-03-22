import java.util.HashMap;
import java.util.Map;

public class FishBasket {
  private final int maxSize;
  private int totalFishCount = 0; // Tracks the actual number of fish
  private Map<String, Integer> basket = new HashMap<>();

  FishBasket() {
    this.maxSize = 5;
  }

  public boolean add(String f){
    if(totalFishCount >= maxSize){
      return false;
    }

    // If fish not there, set to 1
    // If it is, add 1 to the existing value
    basket.merge(f, 1, Integer::sum);
    totalFishCount++;
    return true;
  }

  public boolean remove(String f){
    if(!basket.containsKey(f)){
      return false;
    }

    int currentCount = basket.get(f);
    if(currentCount > 1){
      basket.put(f, currentCount - 1);
    }
    else{ // Last fish
      basket.remove(f);
    }

    totalFishCount--;
    return true;
  }

  public int getTotalCount(){
    return totalFishCount;
  }

  public void print(){
    if (basket.isEmpty()) {
      return;
    }
    
    for (Map.Entry<String, Integer> entry : basket.entrySet()) {
      String fish = entry.getKey();
      Integer count = entry.getValue();

      System.out.println(count + "x " + fish);
    }
  }
}