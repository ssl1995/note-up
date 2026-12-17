package com.ssl.note.leetcode.labuladong.核心50.C01_子数组.m02_前缀和;

public class PrefixSum {

  private int[] preSum;

  // 前缀和
  public PrefixSum(int[] nums) {
    int n = nums.length;
    preSum = new int[n + 1];

    for (int i = 1; i < n + 1; i++) {
      preSum[i] = preSum[i - 1] + nums[i - 1];
    }
  }

  // pre[0]是哨兵的话，也防止越界
  public int query(int left, int right) {
    return preSum[right] - preSum[left - 1];
  }
}
