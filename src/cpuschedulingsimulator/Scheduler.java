package cpuschedulingsimulator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Queue;

public class Scheduler {

    private Queue<Process> readyQueue;
    private List<Process> finishedProcesses;

    public Scheduler(Queue<Process> readyQueue) {
        this.readyQueue = readyQueue;
        this.finishedProcesses = new ArrayList<>();
    }

    public void runSJF() {
        List<Process> tempList = new ArrayList<>();

        synchronized (readyQueue) {
            while (!readyQueue.isEmpty()) {
                tempList.add(readyQueue.poll());
            }
        }

        tempList.sort(Comparator.comparingInt(p -> p.burstTime));

        int currentTime = 0;

        System.out.println("\n===== Gantt Chart (SJF) =====");

        for (Process p : tempList) {
            p.state = "RUNNING";
            p.startTime = currentTime;
            p.waitingTime = currentTime;
            currentTime += p.burstTime;
            p.endTime = currentTime;
            p.turnaroundTime = p.endTime;
            p.state = "TERMINATED";

            LoaderThread.usedMemory -= p.memory;

            finishedProcesses.add(p);

            System.out.println("P" + p.id + " runs from " + p.startTime + " to " + p.endTime);
        }

        printTable();
        printAverages();
    }

    public void printTable() {
        System.out.println("\n===== Process Table =====");
        System.out.println("PID\tBurst\tStart\tEnd\tWaiting\tTurnaround");

        for (Process p : finishedProcesses) {
            System.out.println(
                p.id + "\t" +
                p.burstTime + "\t" +
                p.startTime + "\t" +
                p.endTime + "\t" +
                p.waitingTime + "\t" +
                p.turnaroundTime
            );
        }
    }

    public void printAverages() {
        double totalWaiting = 0;
        double totalTurnaround = 0;

        for (Process p : finishedProcesses) {
            totalWaiting += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
        }

        if (!finishedProcesses.isEmpty()) {
            System.out.println("\nAverage Waiting Time = " + (totalWaiting / finishedProcesses.size()));
            System.out.println("Average Turnaround Time = " + (totalTurnaround / finishedProcesses.size()));
        }
    }
}