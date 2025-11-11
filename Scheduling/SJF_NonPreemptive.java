import java.util.*; 
public class SJF_NonPreemptive { 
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
boolean[] completed = new boolean[n]; 
for (int i = 0; i < n; i++) { 
pid[i] = i + 1; 
} 
System.out.println("Enter Arrival Time:"); 
for (int i = 0; i < n; i++) { 
System.out.print("P" + pid[i] + ": "); 
at[i] = sc.nextInt(); 
} 
System.out.println("Enter Burst Time:"); 
for (int i = 0; i < n; i++) { 
System.out.print("P" + pid[i] + ": "); 
bt[i] = sc.nextInt(); 
} 
int time = 0, total = 0; 
float avgTAT = 0, avgWT = 0; 
while (total < n) { 
int idx = -1; 
int minBT = Integer.MAX_VALUE; 
for (int i = 0; i < n; i++) { 
if (at[i] <= time && !completed[i] && bt[i] < minBT) { 
minBT = bt[i]; 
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
} else { 
time++; 
} 
} 
// Display results 
System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT"); 
for (int i = 0; i < n; i++) { 
avgTAT += tat[i]; 
avgWT += wt[i]; 
System.out.println(pid[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + 
ct[i] + "\t" + tat[i] + "\t" + wt[i]); 
} 
System.out.printf("\nAverage Turnaround Time: %.2f", avgTAT / n); 
System.out.printf("\nAverage Waiting Time: %.2f\n", avgWT / n); 
sc.close(); 
} 
} 