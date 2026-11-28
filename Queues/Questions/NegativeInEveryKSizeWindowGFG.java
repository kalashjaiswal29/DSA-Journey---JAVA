/***
 * First Negative in Windows of Size K
 * Solved
 * Difficulty: MediumAccuracy: 48.61%Submissions: 258K+Points: 4Average Time:
 * 15m
 * Given an array arr[] and a positive integer k, find the first negative
 * integer for each and every window(contiguous subarray) of size k.
 * 
 * Note: If a window does not contain a negative integer, then return 0 for that
 * window.
 */

class Solution {
  static List<Integer> firstNegInt(int arr[], int k) {
    // code here
    Queue<Integer> q = new LinkedList<>();
    ArrayList<Integer> arr1 = new ArrayList<>();

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] < 0) {
        q.add(i);
      }
    }

    for (int i = 0; i < (arr.length - k + 1); i++) {

      while (q.size() > 0 && i > q.peek())
        q.remove();
      if (q.size() == 0) {
        arr1.add(0);
        continue;
      }

      if (q.peek() <= (i + k - 1)) {
        arr1.add(arr[q.peek()]);

      } else if (q.peek() > (i + k - 1)) {
        arr1.add(0);
      }
    }
    return arr1;
  }
}