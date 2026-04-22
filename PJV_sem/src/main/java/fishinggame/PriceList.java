package fishinggame;

import java.util.Map;

public class PriceList {
  private static final Map<String, Integer> priceList = Map.of(
    "Line", 15,
    "Rod Upgrade", 30
  );

  public int getPrice(String item){
    if(!priceList.containsKey(item)) {
      return Integer.MAX_VALUE;
    }
    return priceList.get(item);
  }
}
