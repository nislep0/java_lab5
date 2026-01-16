import java.util.List;

public class Lab5 {

  static void main() {
    try {
      Knight knight = getKnight();

      System.out.println("Knight: " + knight.getName());
      System.out.println("\nEquipped items:");
      knight.printLoadout();

      double totalCost = knight.totalCost();
      double totalWeight = knight.totalWeight();
      System.out.printf("%nTotal cost: %.2f%n", totalCost);
      System.out.printf("Total weight: %.2f kg%n", totalWeight);

      knight.sortByWeight();
      System.out.println("\nSorted by weight (asc):");
      knight.printLoadout();

      double minPrice = 1000.0;
      double maxPrice = 3000.0;
      List<Ammunition> inRange = knight.findByPriceRange(minPrice, maxPrice);

      System.out.printf("%nItems with price in [%.2f .. %.2f]:%n", minPrice, maxPrice);
      if (inRange.isEmpty()) {
        System.out.println("(none)");
      } else {
        for (Ammunition item : inRange) {
          System.out.println(item.toShortString());
        }
      }

    } catch (IllegalArgumentException e) {
      System.err.println("Input error: " + e.getMessage());
    } catch (Exception e) {
      System.err.println("Unexpected error: " + e.getMessage());
      e.printStackTrace();
    }
  }

  private static Knight getKnight() {
    Knight knight = new Knight("Sir Lancelot");

    Ammunition helmet = new Helmet("Steel Helmet", 2.5, 1200.0, Helmet.ProtectionLevel.MEDIUM);
    Ammunition chestplate = new Armor("Chestplate", 8.0, 4500.0, Armor.ArmorType.CHEST);
    Ammunition gauntlets = new Armor("Gauntlets", 1.6, 900.0, Armor.ArmorType.GAUNTLETS);
    Ammunition sword = new Weapon("Longsword", 1.8, 3000.0, Weapon.WeaponKind.SWORD, 85);
    Ammunition shield = new Shield("Kite Shield", 5.2, 2700.0, Shield.ShieldMaterial.WOOD_METAL);

    knight.equip(helmet);
    knight.equip(chestplate);
    knight.equip(gauntlets);
    knight.equip(sword);
    knight.equip(shield);
    return knight;
  }
}