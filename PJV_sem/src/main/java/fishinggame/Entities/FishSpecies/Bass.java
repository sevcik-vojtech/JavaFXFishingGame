package fishinggame.Entities.FishSpecies;

import fishinggame.Entities.Fish;
import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.concurrent.ThreadLocalRandom;

public class Bass extends Fish {
  final static double boundT = FishingView.WATER_LEVEL;
  final static double boundB = 700;
  final static double boundL = FishingView.BOBBER_START_X + 40;
  final static double boundR = 2000;
  final static double weight = 10;
  final static double cost = 4;
  final static String species = "Bass";
  final static ImageView sprite = new ImageView(new Image("fish_sprites/bass.png"));

  Bass(int id){
    double randomSpawnX = ThreadLocalRandom.current().nextInt((int) boundL, (int) boundR + 1);
    double randomSpawnY = ThreadLocalRandom.current().nextInt((int) boundT, (int) boundB + 1);
    super(randomSpawnX, randomSpawnY, id, weight, cost, species, boundT, boundB, boundL, boundR);
    this.setSprite(sprite);
  }

  Bass(double x, double y, int id){
    super(x, y, id, weight, cost, species, boundT, boundB, boundL, boundR);
    this.setSprite(sprite);
  }
}
