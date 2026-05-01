package cpuschedulingsimulator;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Queue;

public class FileReaderThread extends Thread {

    private Queue<Process> jobQueue;

    public FileReaderThread(Queue<Process> jobQueue) {
        this.jobQueue = jobQueue;
    }

    @Override
    public void run() {
        try {
            InputStream input = getClass().getClassLoader().getResourceAsStream("job.txt");

            if (input == null) {
                System.out.println("Could not find job.txt");
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                // format: 1:25:4;500
                String[] firstPart = line.split(";");
                String[] secondPart = firstPart[0].split(":");

                int id = Integer.parseInt(secondPart[0]);
                int burstTime = Integer.parseInt(secondPart[1]);
                int priority = Integer.parseInt(secondPart[2]);
                int memory = Integer.parseInt(firstPart[1]);

                Process p = new Process(id, burstTime, priority, memory);

                synchronized (jobQueue) {
                    jobQueue.add(p);
                }

                System.out.println("Added to Job Queue: " + p);
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}