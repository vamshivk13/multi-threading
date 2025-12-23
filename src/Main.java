//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println(Thread.currentThread().getName());
//        MonitorLockExample monitorLockExample = new MonitorLockExample();
//        Thread thread1 = new Thread(monitorLockExample::task1);
//        Thread thread2 = new Thread(monitorLockExample::task2);
//        Thread thread3 = new Thread(monitorLockExample::task3);
//        thread1.start();
//        thread2.start();
//        thread3.start();
//        SharedResource sharedResource = new SharedResource();
//        Thread thread1 = new Thread(() -> {
//            System.out.println("THREAD IN SLEEP FOR 5sec");
//            try {
//                Thread.sleep(5000);
//                sharedResource.produceItem();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        });
//        Thread thread2 = new Thread(sharedResource::consumeItem);
//        thread1.start();
//        thread2.start();
//        thread1.join();
//        thread2.join();
//        System.out.println("DONE ");

        BufferExample bufferExample = new BufferExample();
        Thread threadProducer = new Thread(() -> {
            for (var i = 0; i < 5; i++) {
                bufferExample.produceItem(i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread threadConsumer = new Thread(() -> {
            for (var i = 0; i < 5; i++) {
                bufferExample.consumeItem();
                try {
                    Thread.sleep(800);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        threadProducer.start();
        threadConsumer.start();


    }
}