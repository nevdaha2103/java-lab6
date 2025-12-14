import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Salad {
    private String name;
    private List<Vegetable> vegetables;
    private List<String> dressings;
    
    public Salad(String name) {
        this.name = name;
        this.vegetables = new ArrayList<>();
        this.dressings = new ArrayList<>();
    }
    
    public void addVegetable(Vegetable vegetable) {
        if (vegetable == null) {
            throw new IllegalArgumentException("Vegetable cannot be null");
        }
        vegetables.add(vegetable);
    }
    
    public void addDressing(String dressing) {
        if (dressing == null || dressing.trim().isEmpty()) {
            throw new IllegalArgumentException("Dressing cannot be null or empty");
        }
        dressings.add(dressing);
    }
    
    public double calculateTotalCalories() {
        double total = 0;
        for (Vegetable veg : vegetables) {
            total += veg.getTotalCalories();
        }
        // Додаємо калорійність заправки (приблизно 50 калорій на столову ложку)
        total += dressings.size() * 50;
        return total;
    }
    
    public double getTotalWeight() {
        double total = 0;
        for (Vegetable veg : vegetables) {
            total += veg.getWeight();
        }
        return total;
    }
    
    public void sortByCalories(boolean ascending) {
        if (ascending) {
            Collections.sort(vegetables, Comparator.comparingDouble(Vegetable::getCalories));
        } else {
            Collections.sort(vegetables, Comparator.comparingDouble(Vegetable::getCalories).reversed());
        }
    }
    
    public void sortByWeight(boolean ascending) {
        if (ascending) {
            Collections.sort(vegetables, Comparator.comparingDouble(Vegetable::getWeight));
        } else {
            Collections.sort(vegetables, Comparator.comparingDouble(Vegetable::getWeight).reversed());
        }
    }
    
    public void sortByFreshness() {
        Collections.sort(vegetables, (v1, v2) -> Boolean.compare(v2.isFresh(), v1.isFresh()));
    }
    
    public List<Vegetable> findVegetablesByCalorieRange(double minCalories, double maxCalories) {
        if (minCalories > maxCalories) {
            throw new IllegalArgumentException("Min calories cannot be greater than max calories");
        }
        
        List<Vegetable> result = new ArrayList<>();
        for (Vegetable veg : vegetables) {
            double vegCalories = veg.getCalories();
            if (vegCalories >= minCalories && vegCalories <= maxCalories) {
                result.add(veg);
            }
        }
        return result;
    }
    
    public List<Vegetable> getVegetables() {
        return new ArrayList<>(vegetables);
    }
    
    public List<String> getDressings() {
        return new ArrayList<>(dressings);
    }
    
    public String getName() {
        return name;
    }
    
    public int getVegetableCount() {
        return vegetables.size();
    }
    
    public void printSaladInfo() {
        System.out.println("=== " + name.toUpperCase() + " ===");
        System.out.printf("Total weight: %.0f grams\n", getTotalWeight());
        System.out.printf("Total calories: %.1f cal\n", calculateTotalCalories());
        System.out.println("Number of vegetables: " + getVegetableCount());
        System.out.println("Dressings: " + String.join(", ", dressings));
        System.out.println("\nVegetables in salad:");
        
        for (int i = 0; i < vegetables.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, vegetables.get(i));
        }
        System.out.println();
    }
}