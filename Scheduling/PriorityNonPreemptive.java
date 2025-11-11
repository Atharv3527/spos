import java.util.*; 

public class PriorityNonPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] pid = new int[n];
        int[] at = new int[n];
        int[] bt = new int[n];
        int[] ct = new int[n];
        int[] tat = new int[n];
        int[] wt = new int[n];
        int[] priority = new int[n];
        boolean[] completed = new boolean[n];
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
        }
        System.out.println("Enter Arrival Times:");
        for (int i = 0; i < n; i++) {
            System.out.print("P" + pid[i] + ": ");
            at[i] = sc.nextInt();
        }
        System.out.println("Enter Burst Times:");
        for (int i = 0; i < n; i++) {
            System.out.print("P" + pid[i] + ": ");
            bt[i] = sc.nextInt();
        }
        System.out.println("Enter Priorities (lower number = higher priority):");
        for (int i = 0; i < n; i++) {
            System.out.print("P" + pid[i] + ": ");
            priority[i] = sc.nextInt();
        }
        int time = 0, total = 0;
        float avgWT = 0, avgTAT = 0;
        while (total < n) {
            int idx = -1;
            int highest = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (at[i] <= time && !completed[i] && priority[i] < highest) {
                    highest = priority[i];
                    idx = i;
                }
            }
            if (idx != -1) {
                time += bt[idx];
                ct[idx] = time;
                tat[idx] = ct[idx] - at[idx];
                wt[idx] = tat[idx] - bt[idx];
                completed[idx] = true;
                total++;
                avgTAT += tat[idx];
                avgWT += wt[idx];
            } else {
                time++;
            }
        }
        System.out.println("\nPID\tAT\tBT\tP\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println(pid[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + priority[i] + "\t" +
                    ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }
        System.out.printf("\nAverage Waiting Time: %.2f", avgWT / n);
        System.out.printf("\nAverage Turnaround Time: %.2f\n", avgTAT / n);
        sc.close();
    }
}
