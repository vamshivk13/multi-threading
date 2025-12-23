import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class BufferExample {
    private ArrayDeque<Integer> items = new ArrayDeque(5);
    private final int capacity = 5;

    public synchronized void produceItem(Integer value){
        while(items.size() >= capacity){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        items.addLast(value);
        notifyAll();
        System.out.println("ITEM PRODUCED - " + value);
    }

    public synchronized void consumeItem(){
        while(items.isEmpty()){
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        Integer value = items.removeFirst();
        notifyAll();
        System.out.println("ITEM CONSUMED - " + value);
    }
}
