import java.util.*;

class Process {
    int pid, bt, priority, wt, tat;
}

public class PriorityNonPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process[] p = new Process[n];
        for (int i = 0; i < n; i++) {
            p[i] = new Process();
            p[i].pid = i + 1;
            System.out.print("Enter Burst Time & Priority for P" + (i + 1) + ": ");
            p[i].bt = sc.nextInt();
            p[i].priority = sc.nextInt();
        }
        Arrays.sort(p, Comparator.comparingInt(a -> a.priority));

        p[0].wt = 0;
        for (int i = 1; i < n; i++)
            p[i].wt = p[i - 1].wt + p[i - 1].bt;

        float totalWT = 0, totalTAT = 0;
        System.out.println("\nPID\tBT\tPR\tWT\tTAT");
        for (Process pr : p) {
            pr.tat = pr.wt + pr.bt;
            totalWT += pr.wt;
            totalTAT += pr.tat;
            System.out.println("P" + pr.pid + "\t" + pr.bt + "\t" + pr.priority + "\t" + pr.wt + "\t" + pr.tat);
        }

        System.out.printf("\nAverage Waiting Time: %.2f", totalWT / n);
        System.out.printf("\nAverage Turnaround Time: %.2f", totalTAT / n);
    }
}
