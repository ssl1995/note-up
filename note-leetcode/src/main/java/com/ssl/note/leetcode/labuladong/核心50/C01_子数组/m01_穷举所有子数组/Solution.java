package com.ssl.note.leetcode.labuladong.核心50.C01_子数组.m01_穷举所有子数组;

import java.util.ArrayList;
import java.util.List;

public class Solution {

  /**
   * 穷举所有子数组
   * 输入：nums = [1, 2, 3]
   * 输出：[[1], [1, 2], [1, 2, 3], [2], [2, 3], [3]]
   * 解释：数组 [1, 2, 3] 的所有非空子数组按字典序排列。
   * 思路：子数组是连续的一段，由左端点 i 和右端点 j 唯一确定，共 n*(n+1)/2 个。
   * 固定左端点 i，右端点 j 从 i 开始向右扩展，每扩展一步就收集一个子数组。
   * 注意：不能用子集的"选/不选"回溯，那会跳过元素产生不连续的结果；
   * 也不能排序，子数组必须保持原数组的相对顺序。
   */
  public List<List<Integer>> allSubarrays(int[] nums) {
    List<List<Integer>> res = new ArrayList<>();
    // 左端点 i
    for (int i = 0; i < nums.length; i++) {
      List<Integer> temp = new ArrayList<>();
      // 右端点 j 从 i 向右扩展，temp 始终是 nums[i..j] 这段连续区间
      for (int j = i; j < nums.length; j++) {
        temp.add(nums[j]);
        res.add(new ArrayList<>(temp));
      }
    }
    return res;
  }
}
