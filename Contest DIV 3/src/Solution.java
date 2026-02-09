import java.util.*;

public class Solution {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();
            int k = sc.nextInt();

            int left = k - 1;
            int right = n - k;
            int max = Math.max(left, right);
            int min = Math.min(left, right);
            int safe = 1;

            long full = (2L * max - 1) + (min > 0 ? 2L * min - 1 : 0);
            if (full <= m) {
                System.out.println(n);
                continue;
            }

            if (2L * max - 1 > m) {
                long temp = m;
                if (temp % 2 == 0) temp--;
                long days = temp / 2 + 1;
                if(min > 0 && m % 2 == 0) days += 1;
                System.out.println(days + safe);
                continue;
            }

            long remaining = m - (2L * max - 1);
            int usedInMin = Math.min(min, max - 1);
            int remainingMin = min - usedInMin;

            long days = max;

            if (remaining > 0 && remainingMin > 0) {
                long need = 2L * remainingMin - 1;
                if (need > remaining) {
                    long temp = remaining;
                    if (temp % 2 == 0) temp--;
                    long extra = temp / 2 + 1;
                    System.out.println(days + extra + safe);
                } else {
                    System.out.println(days + remainingMin + safe);
                }
            } else {
                System.out.println(days + safe);
            }
        }
    }
}
