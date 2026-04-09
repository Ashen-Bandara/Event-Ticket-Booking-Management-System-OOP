package com.eventticket.util;

/**
 * ArrayQueue — Generic circular array implementation of a Queue.
 * Implements the FIFO (First In, First Out) principle.
 *
 * Used in: BookingService to queue bookings for processing.
 * Time Complexity: All operations O(1).
 */
@SuppressWarnings("unchecked")
public class ArrayQueue<T> {

    private static final int DEFAULT_CAPACITY = 100;
    private Object[] elements;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public ArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    /**
     * Inserts an element at the rear of the queue.
     * @param element The element to add.
     * @return true if successful, false if queue is full.
     * Time Complexity: O(1)
     */
    public boolean Insert(T element) {
        if (isFull()) {
            return false; // Queue is full
        }
        elements[rear] = element;
        rear = (rear + 1) % capacity;  // Circular array implementation
        size++;
        return true;
    }

    /**
     * Removes and returns the element from the front of the queue.
     * @return The front element, or null if queue is empty.
     * Time Complexity: O(1)
     */
    public T Remove() {
        if (isEmpty()) {
            return null;
        }
        T element = (T) elements[front];
        elements[front] = null;             // Help with garbage collection
        front = (front + 1) % capacity;     // Circular array implementation
        size--;
        return element;
    }

    /**
     * Returns the front element without removing it.
     * @return The front element, or null if queue is empty.
     * Time Complexity: O(1)
     */
    public T PeekFront() {
        if (isEmpty()) {
            return null;
        }
        return (T) elements[front];
    }

    /**
     * Checks if the queue is empty.
     * @return true if queue is empty, false otherwise.
     * Time Complexity: O(1)
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Checks if the queue is full.
     * @return true if queue is full, false otherwise.
     * Time Complexity: O(1)
     */
    public boolean isFull() {
        return size == capacity;
    }

    /**
     * Returns the current number of elements in the queue.
     */
    public int getSize() {
        return size;
    }

    /**
     * Returns the maximum capacity of the queue.
     */
    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        if (isEmpty()) return "Queue[]";
        StringBuilder sb = new StringBuilder("Queue[");
        int idx = front;
        for (int i = 0; i < size; i++) {
            sb.append(elements[idx]);
            if (i < size - 1) sb.append(", ");
            idx = (idx + 1) % capacity;
        }
        sb.append("]");
        return sb.toString();
    }
}
