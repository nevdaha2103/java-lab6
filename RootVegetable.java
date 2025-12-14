import java.util.Objects;

public class RootVegetable extends Vegetable {
    private double starchContent;
    private boolean isPeeled;
    
    public RootVegetable(String name, double weight, double calories, 
                        String color, boolean isFresh, double starchContent, boolean isPeeled) {
        super(name, weight, calories, color, isFresh);
        this.starchContent = starchContent;
        this.isPeeled = isPeeled;
    }
    
    @Override
    public String getType() {
        return "Root Vegetable";
    }
    
    public double getStarchContent() {
        return starchContent;
    }
    
    public boolean isPeeled() {
        return isPeeled;
    }
    
    public void setPeeled(boolean peeled) {
        this.isPeeled = peeled;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        RootVegetable that = (RootVegetable) obj;
        return Double.compare(that.starchContent, starchContent) == 0 &&
               isPeeled == that.isPeeled;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), starchContent, isPeeled);
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", Starch: %.1f%%, Peeled: %s", 
            starchContent, isPeeled);
    }
}