package cpuschedulingsimulator;

public class Process {

    int id;
    int burstTime;
    int remainingTime;
    int priority;
    int memory;

    int waitingTime;
    int turnaroundTime;
    int startTime;
    int endTime;

    String state;

    public Process(int id, int burstTime, int priority, int memory) {
        this.id = id;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.priority = priority;
        this.memory = memory;

        this.waitingTime = 0;
        this.turnaroundTime = 0;
        this.startTime = -1;
        this.endTime = -1;
        this.state = "NEW";
    }

    @Override
    public String toString() {
        return "P" + id + " (Burst=" + burstTime + ", Priority=" + priority + ", Memory=" + memory + ")";
    }
}