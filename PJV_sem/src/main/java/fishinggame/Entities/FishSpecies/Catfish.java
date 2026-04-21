package fishinggame.Entities.FishSpecies;

import fishinggame.Entities.Fish;
import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Catfish extends Fish {
  // Random spawn within bounds
  public Catfish(int id){
    super(id, 20, 8, 80, "Catfish",
            new ImageView(new Image("fish_sprites/catfish.png")), 4,
            FishingView.WATER_LEVEL + 200, 1000, FishingView.BOBBER_START_X + 40, 3000);
  }

  // Spawns on an exact position
  public Catfish(double x, double y, int id){
    super(x, y, id, 20, 8, 80, "Catfish",
            new ImageView(new Image("fish_sprites/catfish.png")), 4,
            FishingView.WATER_LEVEL + 200, 1000, FishingView.BOBBER_START_X + 40, 3000);
  }
}
