import java.util.Objects;

public class FruitVegetable extends Vegetable {
    private int seedCount;
    private boolean isRipe;
    
    public FruitVegetable(String name, double weight, double calories, 
                         String color, boolean isFresh, int seedCount, boolean isRipe) {
        super(name, weight, calories, color, isFresh);
        this.seedCount = seedCount;
        this.isRipe = isRipe;
    }
    
    @Override
    public String getType() {
        return "Fruit Vegetable";
    }
    
    public int getSeedCount() {
        return seedCount;
    }
    
    public boolean isRipe() {
        return isRipe;
    }
    
    public void setRipe(boolean ripe) {
        this.isRipe = ripe;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        FruitVegetable that = (FruitVegetable) obj;
        return seedCount == that.seedCount &&
               isRipe == that.isRipe;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), seedCount, isRipe);
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", Seeds: %d, Ripe: %s", 
            seedCount, isRipe);
    }
}