package learn.threads_affecting_eachother;

public class CounterTask implements Runnable {
    private int counter;

    @Override
    public void run() {
        synchronized (this) { //semáforo ou mutex - tudo que está dentro desse bloco deverá ser executado por apenas uma thread por vez
            counter++;
            System.out.println(Thread.currentThread().getName() + ": " + counter);
        } // o numero fica em sequência, mas a thread não
    }
}
