package com.ssl.note.leetcode.labuladong.核心50.C01_子数组.m03_二维前缀和;

import java.util.Arrays;

public class Solution {

  private int[][] preSum;

  /**
   * 二维前缀和
   */
  public int[] prefixSum2D(int[][] matrix, int[][] query) {
    int m = matrix.length;
    int n = matrix[0].length;

    preSum = new int[m + 1][n + 1];
    // 构建二维前缀和数组
    for (int i = 1; i < m + 1; i++) {
      for (int j = 1; j < n + 1; j++) {
        // 难点1
        preSum[i][j] = preSum[i - 1][j] + preSum[i][j - 1] - preSum[i - 1][j - 1] + matrix[i - 1][j - 1];
      }
    }
    int rN = query.length;
    int[] res = new int[rN];

    for (int i = 0; i < rN; i++) {
      int a = query[i][0], b = query[i][1];
      int c = query[i][2], d = query[i][3];
      // 难点2：容斥原理
      res[i] = preSum[c + 1][d + 1] - preSum[a][d + 1] - preSum[c + 1][b] + preSum[a][b];
    }

    return res;
  }

  public static void main(String[] args) {
    Solution solution = new Solution();

    int[][] m = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
    int[][] q = {{0, 0, 1, 1}, {1, 1, 2, 3}};

    int[] res = solution.prefixSum2D(m, q);
    // [14, 54]
    System.out.println(Arrays.toString(res));
  }
}
