// SHORTEST REMAINING TIME FIRST (SRTF) SCHEDULING (PREEMPTIVE)
import java.util.*;


class Process {
    int pid, at, bt, ct, tat, wt, remaining;
    boolean completed = false;

    Process(int pid, int at, int bt) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
        this.remaining = bt;
    }
}

public class Exp3b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input number of processes
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process[] p = new Process[n];

        // Input process details
        for (int i = 0; i < n; i++) {
            System.out.print("Enter Arrival Time and Burst Time for P" + (i + 1) + ": ");
            int at = sc.nextInt();
            int bt = sc.nextInt();
            p[i] = new Process(i + 1, at, bt);
        }

        int time = 0, completed = 0;
        double totalTAT = 0, totalWT = 0;

        while (completed < n) {
            int idx = -1;
            int minBT = Integer.MAX_VALUE;

            // Find process with minimum remaining time
            for (int i = 0; i < n; i++) {
                if (!p[i].completed && p[i].at <= time && p[i].remaining < minBT) {
                    minBT = p[i].remaining;
                    idx = i;
                }
            }

            if (idx == -1) {
                time++; // CPU idle
            } else {
                // Execute 1 unit of selected process
                p[idx].remaining--;
                time++;

                // If finished
                if (p[idx].remaining == 0) {
                    p[idx].completed = true;
                    p[idx].ct = time;
                    p[idx].tat = p[idx].ct - p[idx].at;
                    p[idx].wt = p[idx].tat - p[idx].bt;

                    totalTAT += p[idx].tat;
                    totalWT += p[idx].wt;
                    completed++;
                }
            }
        }

        // Print Table
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (Process pr : p) {
            System.out.println("P" + pr.pid + "\t" + pr.at + "\t" + pr.bt + "\t" +
                    pr.ct + "\t" + pr.tat + "\t" + pr.wt);
        }

        // Print Averages
        System.out.printf("\nAverage Turn Around Time: %.2f\n", totalTAT / n);
        System.out.printf("Average Waiting Time: %.2f\n", totalWT / n);

        sc.close();
    }
}