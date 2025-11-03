package learn.thread_order;

public class SyncDataThread implements Runnable {
    private final Data data;

    public SyncDataThread(Data data) {
        this.data = data;
    }

    @Override
    public void run() {
        data.sync();
    }
}
