// SHORTEST JOB FIRST (SJF) SCHEDULING (NON-PREEMPTIVE)
import java.util.*;
class Process {
    int pid, at, bt, ct, tat, wt;
    boolean done = false;
Process(int pid, int at, int bt) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
    }
}
public class Exp3a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");        // Input number of processes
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
            // Pick process with min burst time among available ones
            int idx = -1;
            int minBT = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!p[i].done && p[i].at <= time && p[i].bt < minBT) {
                    minBT = p[i].bt;
                    idx = i;
                }
            }
            if (idx == -1) {
                time++; // No process available, CPU idle
            } else {
                time += p[idx].bt;
                p[idx].ct = time;
                p[idx].tat = p[idx].ct - p[idx].at;
                p[idx].wt = p[idx].tat - p[idx].bt;
                p[idx].done = true;
                totalTAT += p[idx].tat;
                totalWT += p[idx].wt;
                completed++;
            }
        }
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
