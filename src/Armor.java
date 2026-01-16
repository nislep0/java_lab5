import java.util.Objects;

public final class Armor extends Ammunition {
    public enum ArmorType { CHEST, LEGGINGS, BOOTS, GAUNTLETS }

    private final ArmorType armorType;

    public Armor(String name, double weightKg, double price, ArmorType armorType) {
        super(name, weightKg, price);
        this.armorType = Objects.requireNonNull(armorType, "armorType is null.");
    }

    public ArmorType getArmorType() {
        return armorType;
    }

    @Override
    public String getCategory() {
        return "Armor/" + armorType;
    }
}
