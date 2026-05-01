package cpuschedulingsimulator;

import java.util.LinkedList;
import java.util.Queue;

public class Main {

    public static void main(String[] args) {

        Queue<Process> jobQueue = new LinkedList<>();
        Queue<Process> readyQueue = new LinkedList<>();

        FileReaderThread readerThread = new FileReaderThread(jobQueue);
        LoaderThread loaderThread = new LoaderThread(jobQueue, readyQueue);

        readerThread.start();

        try {
            readerThread.join();
        } catch (InterruptedException e) {
            System.out.println("Reader thread interrupted.");
        }

        loaderThread.start();

        try {
            loaderThread.join();
        } catch (InterruptedException e) {
            System.out.println("Loader thread interrupted.");
        }

        Scheduler scheduler = new Scheduler(readyQueue);
        scheduler.runSJF();
    }
}