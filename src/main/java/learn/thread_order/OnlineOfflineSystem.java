package learn.thread_order;

public class OnlineOfflineSystem {
    public static void main(String[] args) {
        Data data = new Data();

        // Comentar para simular loop eterno no Sync
//        data.setOutOfSync(true);

        Thread readData = new Thread(new ReadDataThread(data), "ReadDataThread");
        Thread syncData = new Thread(new SyncDataThread(data), "SyncDataThread");

        readData.start();

        // Corrigir loop eterno tornando a thread daemon
        // syncData.setDaemon(true);

        syncData.start();
    }
}
