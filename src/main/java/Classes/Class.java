package Classes;

import Enums.ClassTypes;
import Items.Armor.Chestplate;
import Items.Armor.Helmet;
import Items.Armor.Leggings;
import Skills.Skills;

public abstract class Class {

  private int health;
  private double dodgeChange;
  private Skills[] skills;
  private ClassTypes type;
  private Helmet helmet;
  private Chestplate chestplate;
  private Leggings leggings;
}
