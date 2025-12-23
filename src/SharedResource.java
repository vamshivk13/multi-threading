public class SharedResource {
    private boolean isItemPresent = false;
    public synchronized  void produceItem(){
        System.out.println("ENTERED PRODUCE ITEM");
        isItemPresent = true;
//        notifyAll();
        System.out.println("PRODUCE ITEM SUCCESS");
    }
    public synchronized void consumeItem(){
        while(!isItemPresent){
            try {
                System.out.println("Item not Present, waiting for item to be produced");
                wait(); // Waits until notified by other thread that monitor lock is removed.
//              wait(10000);  waits until 10 seconds.
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        isItemPresent = false;
        System.out.println("Item Consumed");
    }
}
