import java.util.*;

public class StatisticList<T extends Number & Comparable<T>> {
    private List<T> list;
    
    public StatisticList() {
        this.list = new ArrayList<>();
    }
    
    public void add(T value) {
        list.add(value);
    }
    
    public double getAverage() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("List is empty");
        }
        
        double sum = 0.0;
        for (T value : list) {
            sum += value.doubleValue();
        }
        return sum / list.size();
    }
    
    public T getMax() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("List is empty");
        }
        
        T max = list.get(0);
        for (T value : list) {
            if (value.compareTo(max) > 0) {
                max = value;
            }
        }
        return max;
    }
    
    public T getMin() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("List is empty");
        }
        
        T min = list.get(0);
        for (T value : list) {
            if (value.compareTo(min) < 0) {
                min = value;
            }
        }
        return min;
    }
    
    public double getMedian() throws EmptyListException {
        if (list.isEmpty()) {
            throw new EmptyListException("List is empty");
        }
        
        List<T> sortedList = ListUtil.sort(list);
        int size = sortedList.size();
        
        if (size % 2 == 0) {
            T value1 = sortedList.get(size / 2 - 1);
            T value2 = sortedList.get(size / 2);
            return (value1.doubleValue() + value2.doubleValue()) / 2.0;
        } else {
            return sortedList.get(size / 2).doubleValue();
        }
    }
    
    public List<T> getSortedList() {
        return ListUtil.sort(list);
    }
}
