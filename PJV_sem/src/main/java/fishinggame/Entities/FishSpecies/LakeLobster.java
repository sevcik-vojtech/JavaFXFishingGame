package fishinggame.Entities.FishSpecies;

import fishinggame.Entities.Fish;
import fishinggame.Views.FishingView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class LakeLobster extends Fish {
  public LakeLobster(int id){
    super(id, 10, 400, 10, "Lake Lobster",
      new ImageView(new Image("fish_sprites/lake_lobster.png")), 4,
      FishingView.FLOOR_LEVEL, FishingView.FLOOR_LEVEL, FishingView.BOBBER_START_X + 40, FishingView.OPPOSITE_BANK);
  }

  public LakeLobster(double x, double y, int id){
    super(x, y, id, 10, 400, 10, "Lake Lobster",
      new ImageView(new Image("fish_sprites/lake_lobster.png")), 4,
      FishingView.FLOOR_LEVEL, FishingView.FLOOR_LEVEL, FishingView.BOBBER_START_X + 40, FishingView.OPPOSITE_BANK);
  }
}


