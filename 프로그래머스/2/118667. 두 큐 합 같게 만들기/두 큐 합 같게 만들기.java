import java.util.*;

class Solution {
    public int solution(int[] queue1, int[] queue2) {
        Deque<Integer> dq1 = new ArrayDeque<>();
        Deque<Integer> dq2 = new ArrayDeque<>();

        long sum1 = 0;
        long sum2 = 0;
        for (int value : queue1) {
            dq1.offer(value);
            sum1 += value;
        }
        for (int value : queue2) {
            dq2.offer(value);
            sum2 += value;
        }

        if ((sum1 + sum2) % 2 != 0) {
            return -1;
        }

        int limit = queue1.length * 3;
        for (int count = 0; count < limit; count++) {
            if (sum1 == sum2) {
                return count;
            }

            if (sum1 > sum2) {
                int value = dq1.poll();
                dq2.offer(value);

                sum1 -= value;
                sum2 += value;
            } else {
                int value = dq2.poll();
                dq1.offer(value);

                sum2 -= value;
                sum1 += value;
            }
        }

        return -1;
    }
}