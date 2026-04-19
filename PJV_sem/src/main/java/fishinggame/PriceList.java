package fishinggame;

import java.util.Map;

public class PriceList {
  private static final Map<String, Integer> priceList = Map.of(
    "Bass", 4,
    "Catfish", 8,
    "Line", 30,
    "Rod Upgrade", 40
  );

  public int getPrice(String item){
    if(!priceList.containsKey(item)) {
      return Integer.MAX_VALUE;
    }
    return priceList.get(item);
  }
}
