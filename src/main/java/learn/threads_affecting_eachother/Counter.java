package learn.threads_affecting_eachother;

public class Counter {
    public static void main(String[] args) {
        CounterTask task = new CounterTask();

        // Todas as threads compartilham a mesma instância de CounterTask.
        Thread counter1 = new Thread(task, "Thread-1");
        Thread counter2 = new Thread(task, "Thread-2");
        Thread counter3 = new Thread(task, "Thread-3");
        Thread counter4 = new Thread(task, "Thread-4");

        counter1.start();
        counter2.start();
        counter3.start();
        counter4.start();
    }
}