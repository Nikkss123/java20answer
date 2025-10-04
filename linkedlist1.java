package java20marks;


import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;
public class linkedlist1 {



    public static void main(String[] args) {
        // Step 1: Create initial LinkedList with colors
        LinkedList<String> colorList = new LinkedList<>();
        colorList.add("red");
        colorList.add("blue");
        colorList.add("yellow");
        colorList.add("orange");

        // Step 2: Display list using Iterator
        System.out.println("List using Iterator:");
        Iterator<String> iterator = colorList.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Step 3: Display list in reverse using ListIterator
        System.out.println("\nList in reverse using ListIterator:");
        ListIterator<String> listIterator = colorList.listIterator(colorList.size());
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // Step 4: Create another list with "pink" and "green"
        LinkedList<String> extraColors = new LinkedList<>();
        extraColors.add("pink");
        extraColors.add("green");

        // Step 5: Insert "pink" and "green" between "blue" and "yellow"
        int index = colorList.indexOf("yellow");
        colorList.addAll(index, extraColors);

        // Step 6: Display final list
        System.out.println("\nFinal list after insertion:");
        for (String color : colorList) {
            System.out.println(color);
        }
    }
}
