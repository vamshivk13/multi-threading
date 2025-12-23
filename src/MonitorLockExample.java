
public class MonitorLockExample {
    public synchronized void task1(){
        System.out.println("Thread1 Entered Synchronized method Task1");
        try {
            System.out.println("Thread1 Sleeps for 10 seconds");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Thread1 Completes Synchronized method Task1");
    }

    public void task2(){
        System.out.println("Thread 2 Entered Task2, before sync block");
        synchronized (this){
            System.out.println("Thread 2 inside Synchronized Block");
        }
        System.out.println("Thread 2 completes task2");
    }

    public void task3(){
        System.out.println("Thread 3 executes task3");
    }
}
