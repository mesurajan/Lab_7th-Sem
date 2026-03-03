class MyThread implements Runnable {
    public void run() {
        System.out.println("Thread running using Runnable");
    }
}

public class RunnableDemo {
    public static void main(String[] args) {
        Thread t = new Thread(new MyThread());
        t.start();
    }
}