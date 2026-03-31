import java.util.Arrays;
import java.util.Comparator;

public class SchedulingAssignment {

    static class Process {
        final String id;
        final int burstTime;
        final int priority;
        final int originalOrder;
        int waitingTime;
        int turnaroundTime;

        Process(String id, int burstTime, int priority, int originalOrder) {
            this.id = id;
            this.burstTime = burstTime;
            this.priority = priority;
            this.originalOrder = originalOrder;
        }
    }

    public static void main(String[] args) {
        Process[] q2Processes = {
                new Process("P1", 2, 2, 0),
                new Process("P2", 1, 1, 1),
                new Process("P3", 8, 4, 2),
                new Process("P4", 4, 2, 3),
                new Process("P5", 5, 3, 4)
        };

        Process[] fcfsProcesses = copyProcesses(q2Processes);
        Process[] sjfProcesses = copyProcesses(q2Processes);

        calculateFCFS(fcfsProcesses);
        calculateSJF(sjfProcesses);

        printResults("FCFS", fcfsProcesses);
        System.out.println();
        printResults("SJF", sjfProcesses);
    }

    static Process[] copyProcesses(Process[] processes) {
        Process[] copy = new Process[processes.length];
        for (int i = 0; i < processes.length; i++) {
            copy[i] = new Process(
                    processes[i].id,
                    processes[i].burstTime,
                    processes[i].priority,
                    processes[i].originalOrder
            );
        }
        return copy;
    }

    static void calculateFCFS(Process[] processes) {
        int currentTime = 0;
        for (Process process : processes) {
            process.waitingTime = currentTime;
            process.turnaroundTime = process.waitingTime + process.burstTime;
            currentTime += process.burstTime;
        }
    }

    static void calculateSJF(Process[] processes) {
        Arrays.sort(processes,
                Comparator.comparingInt((Process p) -> p.burstTime)
                        .thenComparingInt(p -> p.originalOrder));

        int currentTime = 0;
        for (Process process : processes) {
            process.waitingTime = currentTime;
            process.turnaroundTime = process.waitingTime + process.burstTime;
            currentTime += process.burstTime;
        }
    }

    static void printResults(String algorithmName, Process[] processes) {
        double totalWaitingTime = 0;
        double totalTurnaroundTime = 0;

        System.out.println("----------------- " + algorithmName + " -----------------");
        System.out.println("Process ID | Waiting Time | Turnaround Time");

        for (Process process : processes) {
            System.out.printf("%10s | %12d | %15d%n", process.id, process.waitingTime, process.turnaroundTime);
            totalWaitingTime += process.waitingTime;
            totalTurnaroundTime += process.turnaroundTime;
        }

        System.out.printf("%nAverage Waiting Time: %.2f%n", totalWaitingTime / processes.length);
        System.out.printf("Average Turnaround Time: %.2f%n", totalTurnaroundTime / processes.length);
    }
}
