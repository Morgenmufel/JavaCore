import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import renatius.customLinkedList.CustomLinkedList;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class CustomLinkedListTest {

    private CustomLinkedList<Integer> list;

    @BeforeEach
    void setUp() {
        list = new CustomLinkedList<>();
    }

    @Test
    void testAddFirstAndGetFirst() {
        list.addFirst(10);
        list.addFirst(5);
        assertEquals(5, list.getFirst());
        assertEquals(10, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void testAddLastAndGetLast() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        assertEquals(1, list.getFirst());
        assertEquals(3, list.getLast());
        assertEquals(3, list.size());
    }

    @Test
    void testAddAtIndex() {
        list.addLast(1);
        list.addLast(3);
        list.add(2, 1);
        assertEquals(3, list.size());
        assertEquals(2, list.get(1));
        assertEquals(3, list.get(2));

        list.add(0, 0);
        assertEquals(0, list.getFirst());
        assertEquals(4, list.size());

        list.add(5, list.size());
        assertEquals(5, list.getLast());
        assertEquals(5, list.size());
    }

    @Test
    void testRemoveFirst() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        int removed = list.removeFirst();
        assertEquals(1, removed);
        assertEquals(2, list.getFirst());
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveLast() {
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        int removed = list.removeLast();
        assertEquals(30, removed);
        assertEquals(20, list.getLast());
        assertEquals(2, list.size());
    }

    @Test
    void testRemoveByIndex() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);

        int removed = list.remove(2); // удаляем 3
        assertEquals(3, removed);
        assertEquals(3, list.size());
        assertEquals(4, list.get(2));

        removed = list.remove(0); // удаляем первый
        assertEquals(1, removed);
        assertEquals(2, list.size());
        assertEquals(2, list.getFirst());

        removed = list.remove(list.size() - 1); // удаляем последний
        assertEquals(4, removed);
        assertEquals(1, list.size());
        assertEquals(2, list.getLast());
    }

    @Test
    void testContainsAndGet() {
        list.addLast(5);
        list.addLast(10);
        list.addLast(15);

        assertEquals(5, list.get(0));
        assertEquals(10, list.get(1));
        assertEquals(15, list.get(2));
    }

    @Test
    void testRemoveFromEmptyListThrows() {
        assertThrows(NoSuchElementException.class, () -> list.removeFirst());
        assertThrows(NoSuchElementException.class, () -> list.removeLast());
        assertThrows(NoSuchElementException.class, () -> list.remove(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
    }
}
