package PeteTheBaker;

import java.util.Map;

public class PeteBaker {
  public static int cakes(Map<String, Integer> recipe, Map<String, Integer> available) {
    return recipe.entrySet().stream().mapToInt(item -> available.getOrDefault(item.getKey(), 0) / item.getValue()).min().orElse(0);
  }
}