package implementaciones;

import excepciones.QueueException;
import org.junit.Test;
import static org.junit.Assert.*;

public class ArrayListQueueTest {

    @Test
    public void testEnqueueAndFront_Integer() throws QueueException {
        ArrayListQueue<Integer> queue = new ArrayListQueue<>(10);
        queue.enqueue(5);
        queue.enqueue(10);
        assertEquals((Integer) 5, queue.front());
    }

    @Test
    public void testEnqueueAndFront_String() throws QueueException {
        ArrayListQueue<String> queue = new ArrayListQueue<>(10);
        queue.enqueue("A");
        queue.enqueue("B");
        assertEquals("A", queue.front());
    }

    @Test
    public void testDequeue() throws QueueException {
        ArrayListQueue<String> queue = new ArrayListQueue<>(10);
        queue.enqueue("X");
        queue.enqueue("Y");
        assertEquals("X", queue.dequeue());
        assertEquals("Y", queue.front());
    }

    @Test
    public void testIsEmptyAndSize() {
        ArrayListQueue<Integer> queue = new ArrayListQueue<>(10);
        assertTrue(queue.isEmpty());
        queue.enqueue(1);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
    }

    @Test(expected = QueueException.class)
    public void testDequeue_EmptyQueue() throws QueueException {
        ArrayListQueue<String> queue = new ArrayListQueue<>(10);
        queue.dequeue();
    }

    @Test(expected = QueueException.class)
    public void testFront_EmptyQueue() throws QueueException {
        ArrayListQueue<String> queue = new ArrayListQueue<>(10);
        queue.front();
    }
}