// PRIORITY SCHEDULING (NON-PREEMPTIVE)
import java.util.*;

class Process {
    int pid;    // Process ID
    int at;     // Arrival Time
    int bt;     // Burst Time
    int priority;   // Priority (lower value = higher priority)
    int ct;     // Completion Time
    int tat;    // Turnaround Time
    int wt;     // Waiting Time

    Process(int pid, int at, int bt, int priority) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
        this.priority = priority;
    }
}

class Exp4a {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3;

        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter Arrival Time, Burst Time, Priority for P" + (i + 1) + " : ");
            int at = sc.nextInt();
            int bt = sc.nextInt();
            int priority = sc.nextInt();
            p[i] = new Process(i + 1, at, bt, priority);
        }

        Arrays.sort(p, Comparator.comparingInt(a -> a.at));

        int time = 0;
        boolean[] done = new boolean[n];
        int completed = 0;

        while (completed < n) {
            int idx = -1;
            int bestPriority = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!done[i] && p[i].at <= time) {
                    if (p[i].priority < bestPriority) {
                        bestPriority = p[i].priority;
                        idx = i;
                    }
                }
            }

            if (idx == -1) {
                time++;
            } else {
                time += p[idx].bt;
                p[idx].ct = time;
                p[idx].tat = p[idx].ct - p[idx].at;
                p[idx].wt = p[idx].tat - p[idx].bt;
                done[idx] = true;
                completed++;
            }
        }

        double avgTAT = 0, avgWT = 0;
        System.out.println("\nPID\tAT\tBT\tPR\tCT\tTAT\tWT");
        for (Process pr : p) {
            System.out.println("P" + pr.pid + "\t" + pr.at + "\t" + pr.bt + "\t" + pr.priority + "\t" + pr.ct + "\t" + pr.tat + "\t" + pr.wt);
            avgTAT += pr.tat;
            avgWT += pr.wt;
        }

        System.out.println("\nAverage TAT = " + (avgTAT / n));
        System.out.println("Average WT = " + (avgWT / n));
        sc.close();
    }
}
