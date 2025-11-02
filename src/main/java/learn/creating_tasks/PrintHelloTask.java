package learn.creating_tasks;

public class PrintHelloTask implements Runnable {
    private String name;

    public PrintHelloTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        // Sleep para monitorar no JConsole
        try {
            Thread.sleep(60000);
        } catch (InterruptedException e) {
            System.out.println(name + " was interrupted!");
            e.printStackTrace();
        }

        System.out.println("Hello, " + name + "!");
    }
}