package toko;

import toko.ds.MyQueue;
import toko.ds.MyStack;

import java.util.NoSuchElementException;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertThrows;

public class StackQueueTest {
    public static void testStackLifo() {
        MyStack<Integer> s = new MyStack<>();
        for (int i = 0; i < 10; i++) s.push(i);
        assertEquals(9, s.pop());
        assertEquals(8, s.peek());
        assertEquals(9, s.size());
    }

    public static void testStackKosong() {
        assertThrows(NoSuchElementException.class, () -> new MyStack<Integer>().pop());
    }

    public static void testQueueFifo() {
        MyQueue<String> q = new MyQueue<>();
        q.enqueue("a");
        q.enqueue("b");
        assertEquals("a", q.dequeue());
        assertEquals("b", q.dequeue());
    }

    public static void testQueueSetelahPernahKosong() {
    MyQueue<Integer> q = new MyQueue<>();
    q.enqueue(1);
    assertEquals(1, q.dequeue());
    q.enqueue(2);
    assertEquals(2, q.dequeue());
    }
}
