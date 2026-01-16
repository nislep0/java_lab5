import java.util.Objects;

public final class Helmet extends Ammunition {
    public enum ProtectionLevel { LOW, MEDIUM, HIGH }

    private final ProtectionLevel protectionLevel;

    public Helmet(String name, double weightKg, double price, ProtectionLevel protectionLevel) {
        super(name, weightKg, price);
        this.protectionLevel = Objects.requireNonNull(protectionLevel, "protectionLevel is null.");
    }

    public ProtectionLevel getProtectionLevel() {
        return protectionLevel;
    }

    @Override
    public String getCategory() {
        return "Helmet/" + protectionLevel;
    }
}