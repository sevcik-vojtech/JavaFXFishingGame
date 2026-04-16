package fishinggame.Entities.FishSpecies;

import fishinggame.Entities.Fish;
import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.concurrent.ThreadLocalRandom;

public class Bass extends Fish {

  // Spawns randomly within bounds
  Bass(int id){
    super(
      ThreadLocalRandom.current().nextInt((int) FishingView.BOBBER_START_X + 40, (int) 2000 + 1),
      ThreadLocalRandom.current().nextInt((int) FishingView.WATER_LEVEL, (int) 700 + 1),
      id,
      10,
      4,
      "Bass",
      FishingView.WATER_LEVEL,
      700,
      FishingView.BOBBER_START_X + 40,
      2000);
    this.setSprite(new ImageView(new Image("fish_sprites/bass.png")));
  }

  // Spawns on an exact position
  Bass(double x, double y, int id){
    super(
      x,
      y,
      id,
      10,
      4,
      "Bass",
      FishingView.WATER_LEVEL,
      700,
      FishingView.BOBBER_START_X + 40,
      2000);
    this.setSprite(new ImageView(new Image("fish_sprites/bass.png")));
  }
}
