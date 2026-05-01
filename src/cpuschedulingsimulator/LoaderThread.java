package cpuschedulingsimulator;

import java.util.Queue;

public class LoaderThread extends Thread {

    private Queue<Process> jobQueue;
    private Queue<Process> readyQueue;

    public static int totalMemory = 2048;
    public static int usedMemory = 0;

    public LoaderThread(Queue<Process> jobQueue, Queue<Process> readyQueue) {
        this.jobQueue = jobQueue;
        this.readyQueue = readyQueue;
    }

    @Override
    public void run() {
        while (true) {
            Process currentProcess = null;

            synchronized (jobQueue) {
                if (!jobQueue.isEmpty()) {
                    currentProcess = jobQueue.peek();
                }
            }

            if (currentProcess == null) {
                break;
            }

            if (usedMemory + currentProcess.memory <= totalMemory) {
                synchronized (jobQueue) {
                    currentProcess = jobQueue.poll();
                }

                if (currentProcess != null) {
                    synchronized (readyQueue) {
                        currentProcess.state = "READY";
                        readyQueue.add(currentProcess);
                        usedMemory += currentProcess.memory;
                    }

                    System.out.println("Loaded to Ready Queue: " + currentProcess);
                    System.out.println("Used Memory = " + usedMemory + " MB");
                }
            } else {
                System.out.println("Not enough memory for P" + currentProcess.id);
                break;
            }
        }
    }
}