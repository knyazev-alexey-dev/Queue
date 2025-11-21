import java.util.LinkedList;


public class QueueDemo {
    /**
     * Вспомогательный класс — реализация очереди FIFO.
     */
    static class FifoQueue<T> {
        private final LinkedList<T> storage = new LinkedList<>();

        public void enqueue(T item) {
            storage.addLast(item);
        }

        public T dequeue() {
            if (storage.isEmpty()) {
                throw new IllegalStateException("Очередь пуста — операция dequeue невозможна");
            }
            return storage.removeFirst();
        }

        public T peek() {
            if (storage.isEmpty()) {
                throw new IllegalStateException("Очередь пуста — операция peek невозможна");
            }
            return storage.getFirst();
        }

        public boolean isEmpty() {
            return storage.isEmpty();
        }

        public int size() {
            return storage.size();
        }

        public void clear() {
            storage.clear();
        }

        @Override
        public String toString() {
            return "FifoQueue" + storage;
        }
    }

    /**
     * Точка входа в программу.
     */
    public static void main(String[] args) {
        FifoQueue<String> queue = new FifoQueue<>();

        queue.enqueue("Первый");
        queue.enqueue("Второй");
        queue.enqueue("Третий");

        System.out.println("Очередь: " + queue);
        System.out.println("Размер: " + queue.size());
        System.out.println("Первый элемент: " + queue.peek());

        while (!queue.isEmpty()) {
            String item = queue.dequeue();
            System.out.println("Обработан: " + item);
        }

        System.out.println("Очередь пуста: " + queue.isEmpty());
    }
}
