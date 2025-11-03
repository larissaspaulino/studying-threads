package learn.terminate_thread;

public class Race {
     private volatile boolean finished; // consistence
//    private boolean finished;

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }
}
