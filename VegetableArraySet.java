import java.util.*;

public class VegetableArraySet<T extends Vegetable> implements Set<T> {
    private static final int INITIAL_CAPACITY = 15;
    private static final double GROWTH_FACTOR = 1.3;
    
    private T[] elements;
    private int size;
    
    @SuppressWarnings("unchecked")
    public VegetableArraySet() {
        elements = (T[]) new Vegetable[INITIAL_CAPACITY];
        size = 0;
    }
    
    @SuppressWarnings("unchecked")
    public VegetableArraySet(T element) {
        elements = (T[]) new Vegetable[INITIAL_CAPACITY];
        size = 0;
        if (element != null) {
            elements[size++] = element;
        }
    }
    
    @SuppressWarnings("unchecked")
    public VegetableArraySet(Collection<? extends T> collection) {
        elements = (T[]) new Vegetable[Math.max(INITIAL_CAPACITY, collection.size())];
        size = 0;
        addAll(collection);
    }
    
    private void ensureCapacity(int minCapacity) {
        if (minCapacity > elements.length) {
            int newCapacity = (int) Math.ceil(elements.length * GROWTH_FACTOR);
            newCapacity = Math.max(newCapacity, minCapacity);
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    @Override
    public boolean contains(Object o) {
        if (o == null) return false;
        for (int i = 0; i < size; i++) {
            if (o.equals(elements[i])) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Iterator<T> iterator() {
        return new VegetableIterator();
    }
    
    private class VegetableIterator implements Iterator<T> {
        private int currentIndex = 0;
        private int lastReturned = -1;
        
        @Override
        public boolean hasNext() {
            return currentIndex < size;
        }
        
        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = currentIndex;
            return elements[currentIndex++];
        }
        
        @Override
        public void remove() {
            if (lastReturned == -1) {
                throw new IllegalStateException();
            }
            VegetableArraySet.this.remove(elements[lastReturned]);
            currentIndex = lastReturned;
            lastReturned = -1;
        }
    }
    
    @Override
    public Object[] toArray() {
        return Arrays.copyOf(elements, size);
    }
    
    @Override
    @SuppressWarnings("unchecked")
    public <E> E[] toArray(E[] a) {
        if (a.length < size) {
            return (E[]) Arrays.copyOf(elements, size, a.getClass());
        }
        System.arraycopy(elements, 0, a, 0, size);
        if (a.length > size) {
            a[size] = null;
        }
        return a;
    }
    
    @Override
    public boolean add(T element) {
        if (element == null) {
            throw new NullPointerException("Cannot add null to VegetableSet");
        }
        
        for (int i = 0; i < size; i++) {
            if (element.equals(elements[i])) {
                return false;
            }
        }
        
        ensureCapacity(size + 1);
        elements[size++] = element;
        return true;
    }
    
    @Override
    public boolean remove(Object o) {
        if (o == null) return false;
        
        for (int i = 0; i < size; i++) {
            if (o.equals(elements[i])) {
                System.arraycopy(elements, i + 1, elements, i, size - i - 1);
                elements[--size] = null;
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object element : c) {
            if (!contains(element)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean addAll(Collection<? extends T> c) {
        boolean modified = false;
        for (T element : c) {
            if (add(element)) {
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        Iterator<T> iterator = iterator();
        while (iterator.hasNext()) {
            T element = iterator.next();
            if (!c.contains(element)) {
                iterator.remove();
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object element : c) {
            if (remove(element)) {
                modified = true;
            }
        }
        return modified;
    }
    
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        size = 0;
    }
    
    public double getTotalCalories() {
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += elements[i].getTotalCalories();
        }
        return total;
    }
    
    public double getTotalWeight() {
        double total = 0;
        for (int i = 0; i < size; i++) {
            total += elements[i].getWeight();
        }
        return total;
    }
    
    public List<T> getVegetablesByType(String type) {
        List<T> result = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            if (elements[i].getType().equals(type)) {
                result.add(elements[i]);
            }
        }
        return result;
    }
    
    public List<T> getVegetablesByCalorieRange(double min, double max) {
        List<T> result = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            double calories = elements[i].getCalories();
            if (calories >= min && calories <= max) {
                result.add(elements[i]);
            }
        }
        return result;
    }
    
    public void sortByCalories() {
        Arrays.sort(elements, 0, size, Comparator.comparingDouble(Vegetable::getCalories));
    }
    
    public void sortByWeight() {
        Arrays.sort(elements, 0, size, Comparator.comparingDouble(Vegetable::getWeight));
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VegetableSet [size=").append(size).append(", capacity=").append(elements.length).append("]\n");
        for (int i = 0; i < size; i++) {
            sb.append(i + 1).append(". ").append(elements[i]).append("\n");
        }
        return sb.toString();
    }
}