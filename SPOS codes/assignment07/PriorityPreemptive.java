import java.util.*;

class Process2 {
    int pid, bt, remaining, priority, wt, tat;
}

public class PriorityPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process2[] p = new Process2[n];
        for (int i = 0; i < n; i++) {
            p[i] = new Process2();
            p[i].pid = i + 1;
            System.out.print("Enter Burst Time & Priority for P" + (i + 1) + ": ");
            p[i].bt = sc.nextInt();
            p[i].priority = sc.nextInt();
            p[i].remaining = p[i].bt;
        }

        int complete = 0, time = 0, minPriority, shortest = -1;
        boolean found;
        while (complete != n) {
            found = false;
            minPriority = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (p[i].remaining > 0 && p[i].priority < minPriority) {
                    minPriority = p[i].priority;
                    shortest = i;
                    found = true;
                }
            }

            if (!found) { time++; continue; }

            p[shortest].remaining--;
            time++;

            if (p[shortest].remaining == 0) {
                complete++;
                p[shortest].tat = time;
                p[shortest].wt = p[shortest].tat - p[shortest].bt;
            }
        }

        float totalWT = 0, totalTAT = 0;
        System.out.println("\nPID\tBT\tPR\tWT\tTAT");
        for (Process2 pr : p) {
            totalWT += pr.wt;
            totalTAT += pr.tat;
            System.out.println("P" + pr.pid + "\t" + pr.bt + "\t" + pr.priority + "\t" + pr.wt + "\t" + pr.tat);
        }

        System.out.printf("\nAverage Waiting Time: %.2f", totalWT / n);
        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / n);
    }
}
