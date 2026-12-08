# Day 12 – Daily Temperatures

**Difficulty:** Medium  
**Pattern:** Monotonic Stack

## Problem

Given an array of daily temperatures `temperatures`, return an array `answer` such that `answer[i]` is the number of days you would have to wait after day `i` to get a warmer temperature.

If there is no future day for which this is possible, set `answer[i]` to `0`.

## Examples

**Example 1**
```java
temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
// Output: [1, 1, 4, 2, 1, 1, 0, 0]
```

**Example 2**
```java
temperatures = [30, 40, 50, 60]
// Output: [1, 1, 1, 0]
```

**Example 3**
```java
temperatures = [30, 60, 90]
// Output: [1, 1, 0]
```

## Constraints

- `1 <= temperatures.length <= 100,000`
- `30 <= temperatures[i] <= 100`

## Requirements

Implement:

```java
public int[] dailyTemperatures(int[] temperatures)
```

- Target O(n) time complexity.
- You may use an additional data structure.
- Aim for O(n) auxiliary space or better.

## Suggested Tests

- All three examples.
- A single day.
- Temperatures that never increase.
- Temperatures that increase every day.
- Repeated temperatures.
- A warmer day separated by several cooler days.
- A long array with repeated values.