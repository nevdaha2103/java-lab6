import java.util.Objects;

public class CruciferousVegetable extends Vegetable {
    private boolean hasFlorets;
    private double vitaminCContent;
    
    public CruciferousVegetable(String name, double weight, double calories, 
                               String color, boolean isFresh, boolean hasFlorets, double vitaminCContent) {
        super(name, weight, calories, color, isFresh);
        this.hasFlorets = hasFlorets;
        this.vitaminCContent = vitaminCContent;
    }
    
    @Override
    public String getType() {
        return "Cruciferous Vegetable";
    }
    
    public boolean hasFlorets() {
        return hasFlorets;
    }
    
    public double getVitaminCContent() {
        return vitaminCContent;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        CruciferousVegetable that = (CruciferousVegetable) obj;
        return hasFlorets == that.hasFlorets &&
               Double.compare(that.vitaminCContent, vitaminCContent) == 0;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), hasFlorets, vitaminCContent);
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", Vitamin C: %.1fmg", vitaminCContent);
    }
}