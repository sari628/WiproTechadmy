package wiproTechademy;
import java.util.*;

public class ListExample {
    public static void main(String[] args) {
    	List<String> names=new ArrayList<>();

        // 1. Create ArrayList
        ArrayList<String> list = new ArrayList<>();

        // 2. add(E e)
        list.add("Ram");

        // 3. add(int index, E element)
        list.add(0, "Sari");

        // 4. addAll(Collection<? extends E> c)
        list.addAll(Arrays.asList("Ramu", "Amit"));

        // 5. addAll(int index, Collection<? extends E> c)
        list.addAll(1, Arrays.asList("Kiran", "Raj"));

        // 6. clear()
        ArrayList<String> tempList = new ArrayList<>(list);
        tempList.clear();

        // 7. clone()
        ArrayList<String> clonedList = (ArrayList<String>) list.clone();

        // 8. contains(Object o)
        boolean hasRenu = list.contains("Raju");

        // 9. containsAll(Collection<?> c)
        boolean hasAll = list.containsAll(Arrays.asList("Sari", "akhi"));

        // 10. ensureCapacity(int minCapacity)
        list.ensureCapacity(100);

        // 11. equals(Object o)
        boolean isEqual = list.equals(clonedList);

        // 12. get(int index)
        String first = list.get(0);

        // 13. indexOf(Object o)
        int indexOfRenu = list.indexOf("Ravi");

        // 14. isEmpty()
        boolean isEmpty = list.isEmpty();

        // 15. iterator()
        Iterator<String> iterator = list.iterator();

        // 16. lastIndexOf(Object o)
        int lastIndexOfRenu = list.lastIndexOf("Ramu");

        // 17. listIterator()
        ListIterator<String> listIterator = list.listIterator();

        // 18. listIterator(int index)
        ListIterator<String> listIterator2 = list.listIterator(2);

        // 19. remove(Object o)
        list.remove("Amit");

        // 20. remove(int index)
        list.remove(1);

        // 21. removeAll(Collection<?> c)
        list.removeAll(Arrays.asList("Raju"));

        // 22. removeIf(Predicate<? super E> filter)
        list.removeIf(s -> s.startsWith("S"));

        // 23. replaceAll(UnaryOperator<E> operator)
        list.replaceAll(s -> s.toUpperCase());

        // 24. retainAll(Collection<?> c)
        list.retainAll(Arrays.asList("SARITHA"));

        // 25. size()
        int size = list.size();

        // 26. sort(Comparator<? super E> c)
        list.sort(String::compareTo);

        // 27. spliterator()
        Spliterator<String> spliterator = list.spliterator();

        // 28. subList(int fromIndex, int toIndex)
        List<String> subList = list.subList(0, list.size());

        // 29. toArray()
        Object[] array = list.toArray();

        // 30. toArray(T[] a)
        String[] strArray = list.toArray(new String[0]);

        // 31. trimToSize()
        list.trimToSize();

        list.stream();

        // 37. parallelStream()
        list.parallelStream();

        // 38. forEach(Consumer<? super E> action)
        list.forEach(System.out::println);

        int hash = list.hashCode();

        // 43. toString()
        System.out.println(list.toString());

        // 44. getClass()
        System.out.println(list.getClass());

        
        System.out.println("Final List: " + list);
    }
}


