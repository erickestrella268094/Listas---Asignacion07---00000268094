package implementaciones;

import excepciones.ListException;
import org.junit.Test;
import static org.junit.Assert.*;

public class DoubleLinkedListTest {

    @Test
    public void testAddAndGet_Integer() throws ListException {
        DoubleLinkedList<Integer> list = new DoubleLinkedList<>();
        list.add(10);
        list.add(20);
        assertEquals((Integer) 10, list.get(0));
        assertEquals((Integer) 20, list.get(1));
    }

    @Test
    public void testAddAndGet_String() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.add("A");
        list.add("B");
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
    }

    @Test
    public void testSet() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.add("X");
        list.set("Y", 0);
        assertEquals("Y", list.get(0));
    }

    @Test
    public void testRemove_ElementExists() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.add("A");
        list.add("B");
        assertTrue(list.remove("A"));
        assertEquals(1, list.size());
    }

    @Test
    public void testRemove_ElementNotExists() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.add("A");
        assertFalse(list.remove("Z"));
    }

    @Test
    public void testIndexOfAndLastIndexOf() {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.add("A");
        list.add("B");
        list.add("A");
        assertEquals(0, list.indexOf("A"));
        assertEquals(2, list.lastIndexOf("A"));
    }

    @Test
    public void testRemoveLast() throws ListException {
        DoubleLinkedList<Integer> list = new DoubleLinkedList<>();
        list.add(1);
        list.add(2);
        assertEquals((Integer) 2, list.removeLast());
        assertEquals(1, list.size());
    }

    @Test
    public void testClear() {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.add("A");
        list.add("B");
        list.clear();
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void testIsEmptyAndSize() {
        DoubleLinkedList<Integer> list = new DoubleLinkedList<>();
        assertTrue(list.isEmpty());
        list.add(5);
        assertFalse(list.isEmpty());
        assertEquals(1, list.size());
    }

    @Test(expected = ListException.class)
    public void testGet_InvalidIndex() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.get(0);
    }

    @Test(expected = ListException.class)
    public void testSet_InvalidIndex() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.set("X", 1);
    }

    @Test(expected = ListException.class)
    public void testRemoveLast_EmptyList() throws ListException {
        DoubleLinkedList<Integer> list = new DoubleLinkedList<>();
        list.removeLast();
    }

    @Test(expected = ListException.class)
    public void testRemove_EmptyList() throws ListException {
        DoubleLinkedList<String> list = new DoubleLinkedList<>();
        list.remove("A");
    }
}





