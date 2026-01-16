public abstract class Ammunition {
    private final String name;
    private final double weightKg;
    private final double price;

    protected Ammunition(String name, double weightKg, double price) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name is empty.");
        }
        if (weightKg <= 0) {
            throw new IllegalArgumentException("weightKg must be > 0.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("price must be >= 0.");
        }
        this.name = name.trim();
        this.weightKg = weightKg;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public double getPrice() {
        return price;
    }

    /** Type label for printing; subclasses override. */
    public abstract String getCategory();

    public String toShortString() {
        return String.format("%s [%s] weight=%.2fkg price=%.2f",
                name, getCategory(), weightKg, price);
    }

    @Override
    public String toString() {
        return toShortString();
    }
}