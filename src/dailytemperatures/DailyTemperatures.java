package dailytemperatures;

import utility.Debug;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class DailyTemperatures {

    /**
     * Given an array of daily temperatures temperatures, return an array answer such that answer[i] is
     * the number of days you would have to wait after day i to get a warmer temperature.
     *
     * If there is no future day for which this is possible, set answer[i] to 0.
     *
     * @param temperatures
     * @return
     */
    public int[] dailyTemperatures(int[] temperatures) {
        Debug.ENABLED = false;
        Debug.log("daily temperatures array: %s%n", Arrays.toString(temperatures));
        int[] warmer = new int[temperatures.length];

        Deque<Integer> stack = new ArrayDeque<>(warmer.length);

        for (int i = 0; i < temperatures.length; i++) {
            int today = temperatures[i];
            Debug.log("index: %d, temperature: %d%n", i, temperatures[i]);
            while (!stack.isEmpty() && temperatures[stack.peek()] < today) {
                // first remove indexes from stack where the temperature is less than current temp
                // and figure there days before warmer answer
                int colderIndex =  stack.pop();
                int daysPassed = i - colderIndex;
                warmer[colderIndex] = daysPassed;
                Debug.log("colder index: %d, temperature: %d, days passed: %d%n", colderIndex, temperatures[colderIndex], daysPassed);
                Debug.log("warmer array: %s%n", Arrays.toString(warmer));
            }
            // then put current temperature on the stack
            stack.push(i);
            Debug.log("putting on stack index: %d, temperature: %d, stack top:%d%n", i, temperatures[i], stack.peek());
        }

        Debug.log("warmer array: %s%n", Arrays.toString(warmer));

        return warmer;

    }
}
