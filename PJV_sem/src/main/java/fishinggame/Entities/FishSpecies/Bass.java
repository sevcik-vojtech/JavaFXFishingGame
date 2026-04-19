package fishinggame.Entities.FishSpecies;

import fishinggame.Entities.Fish;
import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Bass extends Fish {
  // Random spawn within bounds
  public Bass(int id){
    super(id, 10, 4, 100, "Bass",
      new ImageView(new Image("fish_sprites/bass.png")), 4,
      FishingView.WATER_LEVEL, 700, FishingView.BOBBER_START_X + 40, 2000);
  }

  // Spawns on an exact position
  public Bass(double x, double y, int id){
    super(x, y, id, 10, 4, 100, "Bass",
      new ImageView(new Image("fish_sprites/bass.png")), 4,
      FishingView.WATER_LEVEL, 700, FishingView.BOBBER_START_X + 40, 2000);
  }
}
