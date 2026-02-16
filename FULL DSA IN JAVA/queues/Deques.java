import java.util.*;
public class Deques {
    public static void main(String[] args) {
        Deque<Integer> de = new LinkedList<>();
        de.addFirst(1);
        de.addFirst(2);
        de.addFirst(3);
        de.addLast(4);
        de.addLast(5);
        de.addLast(6);
        System.out.println(de);
        de.removeFirst();
        de.removeFirst();
        System.out.println(de);
        de.removeLast();
        System.out.println(de);

        System.out.println("first element " + de.getFirst());
        System.out.println("last element " + de.getLast());

    }
}
