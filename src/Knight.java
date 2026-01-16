import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Knight {
    private final String name;
    private final List<Ammunition> loadout = new ArrayList<>();

    public Knight(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Knight name is empty.");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public void equip(Ammunition item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot equip null item.");
        }
        loadout.add(item);
    }

    public double totalCost() {
        double sum = 0.0;
        for (Ammunition item : loadout) {
            sum += item.getPrice();
        }
        return sum;
    }

    public double totalWeight() {
        double sum = 0.0;
        for (Ammunition item : loadout) {
            sum += item.getWeightKg();
        }
        return sum;
    }

    public void sortByWeight() {
        loadout.sort(Comparator.comparingDouble(Ammunition::getWeightKg));
    }

    public List<Ammunition> findByPriceRange(double minPrice, double maxPrice) {
        if (minPrice < 0 || maxPrice < 0) {
            throw new IllegalArgumentException("Price bounds must be >= 0.");
        }
        if (minPrice > maxPrice) {
            throw new IllegalArgumentException("minPrice cannot be greater than maxPrice.");
        }

        List<Ammunition> result = new ArrayList<>();
        for (Ammunition item : loadout) {
            double p = item.getPrice();
            if (p >= minPrice && p <= maxPrice) {
                result.add(item);
            }
        }
        return result;
    }

    public void printLoadout() {
        if (loadout.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        for (Ammunition item : loadout) {
            System.out.println(item.toShortString());
        }
    }
}