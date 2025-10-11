// ROUND ROBIN SCHEDULING
import java.util.*;

class Process {
    int pid;   // Process ID
    int at;    // Arrival Time
    int bt;    // Burst Time
    int rt;    // Remaining Time
    int ct;    // Completion Time
    int tat;   // Turnaround Time
    int wt;    // Waiting Time

    Process(int pid, int at, int bt) {
        this.pid = pid;
        this.at = at;
        this.bt = bt;
        this.rt = bt; // initially remaining = burst
    }
}

public class Exp4b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();

        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter Arrival Time and Burst Time for P" + (i + 1) + " :");
            int at = sc.nextInt();
            int bt = sc.nextInt();
            p[i] = new Process(i + 1, at, bt);
        }

        Arrays.sort(p, Comparator.comparingInt(a -> a.at));

        Queue<Integer> q = new LinkedList<>();
        boolean[] inQueue = new boolean[n];
        int time = 0, completed = 0;

        // Add the first process that arrives at time 0
        for (int i = 0; i < n; i++) {
            if (p[i].at <= time && !inQueue[i]) {
                q.add(i);
                inQueue[i] = true;
            }
        }

        while (!q.isEmpty()) {
            int idx = q.poll();

            if (p[idx].rt > tq) {
                time += tq;
                p[idx].rt -= tq;
            } else {
                time += p[idx].rt;
                p[idx].rt = 0;
                p[idx].ct = time;
                p[idx].tat = p[idx].ct - p[idx].at;
                p[idx].wt = p[idx].tat - p[idx].bt;
                completed++;
            }

            // add newly arrived processes
            for (int i = 0; i < n; i++) {
                if (p[i].at <= time && !inQueue[i] && p[i].rt > 0) {
                    q.add(i);
                    inQueue[i] = true;
                }
            }

            // if process not finished, push it back
            if (p[idx].rt > 0) {
                q.add(idx);
            }

            // If queue is empty but some processes are still left
            if (q.isEmpty() && completed < n) {
                for (int i = 0; i < n; i++) {
                    if (!inQueue[i] && p[i].rt > 0) {
                        q.add(i);
                        inQueue[i] = true;
                        break;
                    }
                }
            }
        }

        double avgTAT = 0, avgWT = 0;
        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (Process pr : p) {
            System.out.println("P" + pr.pid + "\t" + pr.at + "\t" + pr.bt + "\t" +
                    pr.ct + "\t" + pr.tat + "\t" + pr.wt);
            avgTAT += pr.tat;
            avgWT += pr.wt;
        }

        System.out.println("\nAverage TAT = " + (avgTAT / n));
        System.out.println("Average WT = " + (avgWT / n));

        sc.close();
    }
}
