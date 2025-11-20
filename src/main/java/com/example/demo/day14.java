package com.example.demo;

import java.util.Arrays;

//给定一个整数数组 nums，将数组中的元素向右轮转 k 个位置，其中 k 是非负数。
//
//
//
//示例 1:
//
//输入: nums = [1,2,3,4,5,6,7], k = 3
//输出: [5,6,7,1,2,3,4]
//解释:
//向右轮转 1 步: [7,1,2,3,4,5,6]
//向右轮转 2 步: [6,7,1,2,3,4,5]
//向右轮转 3 步: [5,6,7,1,2,3,4]
//示例 2:
//
//输入：nums = [-1,-100,3,99], k = 2
//输出：[3,99,-1,-100]
//解释:
//向右轮转 1 步: [99,-1,-100,3]
//向右轮转 2 步: [3,99,-1,-100]
public class day14 {
    public void rotate(int[] nums, int k) {
        k=k% nums.length;
        int[] head = Arrays.copyOfRange(nums, nums.length- k, nums.length);
        int[] end = Arrays.copyOfRange(nums, 0, nums.length- k);
        for (int i = 0; i < head.length; i++) {
            nums[i]=head[i];
        }
        for (int i=k; i < nums.length; i++) {
            nums[i]=end[i-k];
        }
        System.out.println("d");
    }

    public static void main(String[] args) {
        day14 d = new day14();
        int[] nums=new int[]{1,2,3,4,5,6,7};
        int[] nums1=new int[]{-1,-100,3,99};
        d.rotate(nums1,2);
        d.rotate(nums,3);
    }
}
