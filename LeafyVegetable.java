import java.util.Objects;

public class LeafyVegetable extends Vegetable {
    private boolean hasStem;
    private double fiberContent;
    
    public LeafyVegetable(String name, double weight, double calories, 
                         String color, boolean isFresh, boolean hasStem, double fiberContent) {
        super(name, weight, calories, color, isFresh);
        this.hasStem = hasStem;
        this.fiberContent = fiberContent;
    }
    
    @Override
    public String getType() {
        return "Leafy Vegetable";
    }
    
    public boolean hasStem() {
        return hasStem;
    }
    
    public double getFiberContent() {
        return fiberContent;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        LeafyVegetable that = (LeafyVegetable) obj;
        return hasStem == that.hasStem &&
               Double.compare(that.fiberContent, fiberContent) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), hasStem, fiberContent);
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", Fiber: %.1f%%", fiberContent);
    }
}