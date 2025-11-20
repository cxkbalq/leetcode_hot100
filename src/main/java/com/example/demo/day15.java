package com.example.demo;
//给你一个整数数组 nums，返回 数组 answer ，其中 answer[i] 等于 nums 中除 nums[i] 之外其余各元素的乘积 。
//
//题目数据 保证 数组 nums之中任意元素的全部前缀元素和后缀的乘积都在  32 位 整数范围内。
//
//请 不要使用除法，且在 O(n) 时间复杂度内完成此题。
//
//
//
//示例 1:
//
//输入: nums = [1,2,3,4]
//输出: [24,12,8,6]
//示例 2:
//
//输入: nums = [-1,1,0,-3,3]
//输出: [0,0,9,0,0]

public class day15 {
    public int[] productExceptSelf(int[] nums) {
        int []ans=new int[nums.length];
        int []s=new int[nums.length];
        int []x=new int[nums.length];
        s[0]=1;
        x[nums.length-1]=1;
        for (int i = 1; i < nums.length; i++) {
            s[i]=s[i-1]*nums[i-1];
        }
        for (int i = nums.length-2; i >=0 ; i--) {
            x[i]=x[i+1]*nums[i+1];
            ans[i]=s[i]*x[i];
        }
        ans[nums.length-1]=s[nums.length-1]*x[nums.length-1];
        return ans;
    }

    public static void main(String[] args) {
        day15 d=new day15();
        d.productExceptSelf(new int[]{1,2,3,4});
    }
}
