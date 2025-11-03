package learn.thread_order;

public class ReadDataThread implements Runnable {
    private final Data data;

    public ReadDataThread(Data data) {
        this.data = data;
    }

    @Override
    public void run() {
        data.read();
    }
}