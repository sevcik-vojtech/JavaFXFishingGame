package fishinggame.Entities.FishSpecies;

import fishinggame.Entities.Fish;
import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class LakeSquid extends Fish {
  public LakeSquid(int id){
    super(id, 10, 100, 200, "Lake Squid",
      new ImageView(new Image("fish_sprites/lake_squid.png")), 16,
      FishingView.WATER_LEVEL + 300, 1000, FishingView.BOBBER_START_X + 2040, 6000);
  }

  public LakeSquid(double x, double y, int id){
    super(x, y, id, 10, 100, 200, "Lake Squid",
      new ImageView(new Image("fish_sprites/lake_squid.png")), 16,
      FishingView.WATER_LEVEL + 300, 1000, FishingView.BOBBER_START_X + 2040, 6000);
  }
}
