//question 12:
class SharedResource {
    private int counter = 0;

    
    public synchronized void increment() {
        int temp = counter;
        System.out.println(Thread.currentThread().getName() + " reads counter: " + temp);
        try {
            Thread.sleep(50); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        counter = temp + 1;
        System.out.println(Thread.currentThread().getName() + " updates counter to: " + counter);
    }

    public int getCounter() {
        return counter;
    }
}

class WorkerThread extends Thread {
    private SharedResource resource;

    public WorkerThread(SharedResource resource) {
        this.resource = resource;
    }

   
    public void run() {
        for (int i = 0; i < 5; i++) {
            resource.increment();
        }
    }
}

public class SynchronizedExample {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

       
        Thread t1 = new WorkerThread(resource);
        Thread t2 = new WorkerThread(resource);

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        
        t1.start();
        t2.start();

        
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final counter value: " + resource.getCounter());
    }
}