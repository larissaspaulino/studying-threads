package learn.terminate_thread;

public class Runner implements Runnable {
    public Runner(Race race, String runner) {
        this.race = race;
        this.runner = runner;
    }

    public Race race;
    public String runner;

    @Override
    public void run() {
        System.out.println(runner + " running...");
//        System.out.println("Winner: " + runner);

        // Checar se algum corredor encerrou
        while (!race.isFinished()) { // a task que passar aqui primeiro, seta finished = true
            race.setFinished(true);
            System.out.println("Winner: " + runner);
            return;
        }
        System.out.println(runner + " lost :(");
    }
}