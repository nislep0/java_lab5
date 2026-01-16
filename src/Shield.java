import java.util.Objects;

public final class Shield extends Ammunition {
    public enum ShieldMaterial { WOOD, METAL, WOOD_METAL }

    private final ShieldMaterial material;

    public Shield(String name, double weightKg, double price, ShieldMaterial material) {
        super(name, weightKg, price);
        this.material = Objects.requireNonNull(material, "material is null.");
    }

    public ShieldMaterial getMaterial() {
        return material;
    }

    @Override
    public String getCategory() {
        return "Shield/" + material;
    }
}