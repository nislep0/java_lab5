import java.util.Objects;

public final class Weapon extends Ammunition {
    public enum WeaponKind { SWORD, AXE, SPEAR }

    private final WeaponKind weaponKind;
    private final int damage;

    public Weapon(String name, double weightKg, double price, WeaponKind weaponKind, int damage) {
        super(name, weightKg, price);
        this.weaponKind = Objects.requireNonNull(weaponKind, "weaponKind is null.");
        if (damage <= 0) {
            throw new IllegalArgumentException("damage must be > 0.");
        }
        this.damage = damage;
    }

    public WeaponKind getWeaponKind() {
        return weaponKind;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String getCategory() {
        return "Weapon/" + weaponKind;
    }

    @Override
    public String toShortString() {
        return String.format("%s [%s] dmg=%d weight=%.2fkg price=%.2f",
                getName(), getCategory(), damage, getWeightKg(), getPrice());
    }
}