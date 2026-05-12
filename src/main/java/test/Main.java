package test;

import java.util.HashMap;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Integer[] numbers = new Integer[]{1, 2, 3, 2, 5, 6, 7, 8, 9, 10};
        System.out.println(getMap(numbers));
    }

    public static <T> Map<T, Integer> getMap(T[] array) {
        Map<T, Integer> map = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            map.put(array[i], countOfElements(array, array[i]));
        }
        return map;
    }

    public static <T> Integer countOfElements(T[] array, T element) {
        Integer count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(element)) {
                count++;
            }
        }
        return count - 1;
    }
}