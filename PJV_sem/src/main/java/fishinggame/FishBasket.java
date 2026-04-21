package fishinggame;

import fishinggame.Entities.Fish;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FishBasket {
  private final int maxSize;
  private int totalFishCount = 0; // Tracks the actual number of fish
  private Map<String, Integer> basket;
  private ArrayList<Fish> fish;

  FishBasket() {
    this.maxSize = 5;
    basket = new HashMap<>();
    fish = new ArrayList<>();
  }

  public boolean add(Fish f){
    if(totalFishCount >= maxSize){
      return false;
    }

    basket.merge(f.getSpecies(), 1, Integer::sum);
    fish.add(f);
    totalFishCount++;
    return true;
  }

  public void clearBasket(){
    basket = new HashMap<>();
    fish = new ArrayList<>();
    totalFishCount = 0;
  }

  public int sellFish(){
    int sum = fish.stream().mapToInt(Fish::getCost).sum();
    basket = new HashMap<>();
    fish = new ArrayList<>();
    totalFishCount = 0;
    return sum;
  }

  public boolean isFull(){
    return totalFishCount >= maxSize;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(totalFishCount).append("/").append(maxSize).append("\n");
    for (Map.Entry<String, Integer> entry : basket.entrySet()) {
      sb.append(entry.getValue())
              .append("x ")
              .append(entry.getKey())
              .append("\n");
    }

    return sb.toString().trim();
  }
}