package main.java;

import java.util.ArrayList;

public class GameLoop {
  static ArrayList<Fish> fishes = new ArrayList<>();
  static Boolean run = true;

  public static void main(String[] args){
    Tackle tackle = new Tackle(new Point2D(0.0, 0.0), new Point2D(1.0, 1.0));
    Fish test_fish = new Fish("Bass", 2.3, new Point2D(1.0, 1.0));
    fishes.add(test_fish);

    while(run){
      for(Fish fish : fishes){
        if(fish.pos.dist(tackle.pos) <= Math.sqrt(2))
          System.out.println("Fish caught!");
      }
      run = false;
    }

  }
}

