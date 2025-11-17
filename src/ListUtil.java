import java.util.*;

public class ListUtil {
    public static <T extends Number & Comparable<T>> List<T> sort(List<T> list) {
        List<T> sortedList = new ArrayList<>(list);
        sortedList.sort(Comparator.naturalOrder());
        return sortedList;
    }
}
