import java.util.*;

public class Lab6 {
    private static final int INITIAL_CAPACITY = 15;
    
    public static void main(String[] args) {
        try {
            System.out.println("=== LABORATORY WORK #6 ===");
            System.out.println("Topic: Collections in Java");
            System.out.println("Variant: C2=1 (Set), C3=0 (Array with growth factor 30%)");
            System.out.println("========================================\n");
            
            System.out.println("1. TESTING CONSTRUCTORS:");
            System.out.println("=========================");
            
            VegetableArraySet<Vegetable> emptySet = new VegetableArraySet<>();
            System.out.println("Empty set created. Size: " + emptySet.size());
            System.out.println("Is empty: " + emptySet.isEmpty());
            
            Vegetable tomato = new FruitVegetable("Tomato", 200, 18, "Red", true, 50, true);
            VegetableArraySet<Vegetable> singleSet = new VegetableArraySet<>(tomato);
            System.out.println("\nSingle element set created. Size: " + singleSet.size());
            System.out.println("Contains tomato: " + singleSet.contains(tomato));
            
            List<Vegetable> vegetableList = new ArrayList<>();
            vegetableList.add(new LeafyVegetable("Lettuce", 100, 15, "Green", true, true, 2.5));
            vegetableList.add(new RootVegetable("Carrot", 120, 41, "Orange", true, 5.2, true));
            vegetableList.add(new FruitVegetable("Cucumber", 180, 15, "Green", true, 100, true));
            vegetableList.add(new CruciferousVegetable("Broccoli", 200, 34, "Green", true, true, 89.2));
            
            VegetableArraySet<Vegetable> collectionSet = new VegetableArraySet<>(vegetableList);
            System.out.println("\nSet from collection created. Size: " + collectionSet.size());
            
            VegetableArraySet<Vegetable> vegetableSet = new VegetableArraySet<>();
            
            System.out.println("\n2. ADDING VEGETABLES TO SET:");
            System.out.println("============================");
            
            Vegetable lettuce = new LeafyVegetable("Lettuce", 100, 15, "Green", true, true, 2.5);
            Vegetable spinach = new LeafyVegetable("Spinach", 80, 23, "Dark Green", true, false, 3.2);
            Vegetable arugula = new LeafyVegetable("Arugula", 50, 25, "Green", false, true, 2.8);
            Vegetable carrot = new RootVegetable("Carrot", 120, 41, "Orange", true, 5.2, true);
            Vegetable radish = new RootVegetable("Radish", 60, 16, "Red", true, 2.1, true);
            Vegetable beetroot = new RootVegetable("Beetroot", 150, 43, "Purple", true, 8.7, false);
            Vegetable tomato2 = new FruitVegetable("Tomato", 200, 18, "Red", true, 50, true);
            Vegetable cucumber = new FruitVegetable("Cucumber", 180, 15, "Green", true, 100, true);
            Vegetable bellPepper = new FruitVegetable("Bell Pepper", 150, 31, "Yellow", true, 120, true);
            Vegetable broccoli = new CruciferousVegetable("Broccoli", 200, 34, "Green", true, true, 89.2);
            Vegetable cauliflower = new CruciferousVegetable("Cauliflower", 180, 25, "White", true, true, 48.2);
            
            vegetableSet.add(lettuce);
            vegetableSet.add(spinach);
            vegetableSet.add(arugula);
            vegetableSet.add(carrot);
            vegetableSet.add(radish);
            vegetableSet.add(beetroot);
            vegetableSet.add(tomato2);
            vegetableSet.add(cucumber);
            vegetableSet.add(bellPepper);
            vegetableSet.add(broccoli);
            vegetableSet.add(cauliflower);
            
            System.out.println("Total vegetables added: " + vegetableSet.size());
            
            System.out.println("\n3. TESTING UNIQUENESS (SET PROPERTY):");
            System.out.println("=====================================");
            Vegetable duplicateTomato = new FruitVegetable("Tomato", 200, 18, "Red", true, 50, true);
            System.out.println("Trying to add duplicate tomato...");
            boolean added = vegetableSet.add(duplicateTomato);
            System.out.println("Duplicate added: " + added + " (should be false)");
            System.out.println("Set size after trying to add duplicate: " + vegetableSet.size());
            
            System.out.println("\n4. ALL VEGETABLES IN SET:");
            System.out.println("=========================");
            System.out.println(vegetableSet);
            
            System.out.println("\n5. TESTING SET METHODS:");
            System.out.println("=======================");
            
            System.out.println("Contains broccoli: " + vegetableSet.contains(broccoli) + " (should be true)");
            
            System.out.println("\nRemoving radish...");
            boolean removed = vegetableSet.remove(radish);
            System.out.println("Radish removed: " + removed + " (should be true)");
            System.out.println("Set size after removal: " + vegetableSet.size());
            
            List<Vegetable> testList = new ArrayList<>();
            testList.add(lettuce);
            testList.add(cucumber);
            System.out.println("\nContains all test vegetables: " + vegetableSet.containsAll(testList) + " (should be true)");
            
            System.out.println("\nClearing test set...");
            VegetableArraySet<Vegetable> testSet = new VegetableArraySet<>(vegetableList);
            System.out.println("Test set size before clear: " + testSet.size());
            testSet.clear();
            System.out.println("Test set size after clear: " + testSet.size());
            
            System.out.println("\n6. TESTING VEGETABLE-SPECIFIC METHODS:");
            System.out.println("======================================");
            
            System.out.printf("Total weight of all vegetables: %.0f grams\n", vegetableSet.getTotalWeight());
            System.out.printf("Total calories of all vegetables: %.1f cal\n", vegetableSet.getTotalCalories());
            
            System.out.println("\nVegetables by type 'Leafy Vegetable':");
            List<Vegetable> leafyVegetables = vegetableSet.getVegetablesByType("Leafy Vegetable");
            for (Vegetable veg : leafyVegetables) {
                System.out.println("  - " + veg.getName());
            }
            
            System.out.println("\nVegetables with calories 20-40 cal/100g:");
            List<Vegetable> mediumCalorieVeg = vegetableSet.getVegetablesByCalorieRange(20, 40);
            for (Vegetable veg : mediumCalorieVeg) {
                System.out.println("  - " + veg.getName() + " (" + veg.getCalories() + " cal/100g)");
            }
            
            System.out.println("\n7. SORTING VEGETABLES:");
            System.out.println("=====================");
            
            System.out.println("Sorting by calories...");
            vegetableSet.sortByCalories();
            System.out.println("After sorting by calories:");
            System.out.println(vegetableSet);
            
            System.out.println("Sorting by weight...");
            vegetableSet.sortByWeight();
            System.out.println("After sorting by weight:");
            System.out.println(vegetableSet);
            
            System.out.println("\n8. TESTING ITERATOR:");
            System.out.println("====================");
            
            System.out.println("Iterating through set:");
            int count = 1;
            for (Vegetable veg : vegetableSet) {
                System.out.println(count++ + ". " + veg.getName() + " - " + veg.getType());
            }
            
            System.out.println("\n9. TESTING TOARRAY METHODS:");
            System.out.println("==========================");
            
            Object[] array1 = vegetableSet.toArray();
            System.out.println("toArray() returned array of length: " + array1.length);
            
            Vegetable[] array2 = vegetableSet.toArray(new Vegetable[0]);
            System.out.println("toArray(T[]) returned array of length: " + array2.length);
            
            System.out.println("\n10. TESTING ARRAY EXPANSION:");
            System.out.println("============================");
            
            VegetableArraySet<Vegetable> smallSet = new VegetableArraySet<>();
            System.out.println("Initial capacity: " + INITIAL_CAPACITY);
            System.out.println("Adding more than initial capacity vegetables...");
            
            for (int i = 1; i <= 20; i++) {
                smallSet.add(new FruitVegetable("Test Veg " + i, 100, i, "Green", true, 10, true));
            }
            
            System.out.println("Final set size: " + smallSet.size());
            
            System.out.println("\n11. TESTING SET OPERATIONS:");
            System.out.println("===========================");
            
            VegetableArraySet<Vegetable> setA = new VegetableArraySet<>();
            setA.add(lettuce);
            setA.add(carrot);
            setA.add(tomato2);
            
            VegetableArraySet<Vegetable> setB = new VegetableArraySet<>();
            setB.add(carrot);
            setB.add(tomato2);
            setB.add(broccoli);
            
            VegetableArraySet<Vegetable> union = new VegetableArraySet<>(setA);
            union.addAll(setB);
            System.out.println("Union of two sets size: " + union.size() + " (should be 4)");
            
            VegetableArraySet<Vegetable> intersection = new VegetableArraySet<>(setA);
            intersection.retainAll(setB);
            System.out.println("Intersection of two sets size: " + intersection.size() + " (should be 2)");
            
            VegetableArraySet<Vegetable> difference = new VegetableArraySet<>(setA);
            difference.removeAll(setB);
            System.out.println("Difference A-B size: " + difference.size() + " (should be 1)");
            
            System.out.println("\n=== PROGRAM COMPLETED SUCCESSFULLY ===");
            
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}