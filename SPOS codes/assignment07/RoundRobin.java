import java.util.*;

class Process3 {
    int pid, bt, remaining, wt, tat;
}

public class RoundRobin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process3[] p = new Process3[n];
        for (int i = 0; i < n; i++) {
            p[i] = new Process3();
            p[i].pid = i + 1;
            System.out.print("Enter Burst Time for P" + (i + 1) + ": ");
            p[i].bt = sc.nextInt();
            p[i].remaining = p[i].bt;
        }

        System.out.print("Enter Time Quantum: ");
        int tq = sc.nextInt();

        int time = 0;
        boolean done;

        do {
            done = true;
            for (int i = 0; i < n; i++) {
                if (p[i].remaining > 0) {
                    done = false;
                    if (p[i].remaining > tq) {
                        time += tq;
                        p[i].remaining -= tq;
                    } else {
                        time += p[i].remaining;
                        p[i].wt = time - p[i].bt;
                        p[i].remaining = 0;
                    }
                }
            }
        } while (!done);

        for (int i = 0; i < n; i++)
            p[i].tat = p[i].bt + p[i].wt;

        float totalWT = 0, totalTAT = 0;
        System.out.println("\nPID\tBT\tWT\tTAT");
        for (Process3 pr : p) {
            totalWT += pr.wt;
            totalTAT += pr.tat;
            System.out.println("P" + pr.pid + "\t" + pr.bt + "\t" + pr.wt + "\t" + pr.tat);
        }

        System.out.printf("\nAverage Waiting Time: %.2f", totalWT / n);
        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / n);
    }
}
