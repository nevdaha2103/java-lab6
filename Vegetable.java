import java.util.Objects;

public abstract class Vegetable {
    protected String name;
    protected double weight;
    protected double calories;
    protected String color;
    protected boolean isFresh;
    
    public Vegetable(String name, double weight, double calories, String color, boolean isFresh) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must be positive");
        if (calories < 0) throw new IllegalArgumentException("Calories cannot be negative");
        
        this.name = name;
        this.weight = weight;
        this.calories = calories;
        this.color = color;
        this.isFresh = isFresh;
    }
    
    public String getName() {
        return name;
    }
    
    public double getWeight() {
        return weight;
    }
    
    public double getCalories() {
        return calories;
    }
    
    public double getTotalCalories() {
        return (weight / 100.0) * calories;
    }
    
    public String getColor() {
        return color;
    }
    
    public boolean isFresh() {
        return isFresh;
    }
    
    public void setFresh(boolean fresh) {
        this.isFresh = fresh;
    }
    
    public abstract String getType();
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vegetable vegetable = (Vegetable) obj;
        return Double.compare(vegetable.weight, weight) == 0 &&
               Double.compare(vegetable.calories, calories) == 0 &&
               isFresh == vegetable.isFresh &&
               Objects.equals(name, vegetable.name) &&
               Objects.equals(color, vegetable.color);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, weight, calories, color, isFresh);
    }
    
    @Override
    public String toString() {
        return String.format("%s (%.0fg, %.1f cal/100g, %s, Fresh: %s)", 
            name, weight, calories, color, isFresh);
    }
}