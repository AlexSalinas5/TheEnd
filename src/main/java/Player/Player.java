package Player;

import Enums.StatusEffectsTypes;
import Items.Items;

public class Player {

  private String name;
  private Class class_;
  private Items[] inventory;
  private StatusEffectsTypes[] statusEffectTypes;

  public Player(
      String name, Class class_, Items[] inventory, StatusEffectsTypes[] statusEffectTypes) {
    this.name = name;
    this.class_ = class_;
    this.inventory = inventory;
    this.statusEffectTypes = statusEffectTypes;
  }
}
