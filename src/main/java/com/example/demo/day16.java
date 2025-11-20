package com.example.demo;
//41. 缺失的第一个正数
//        困难
//相关标签
//premium lock icon
//        相关企业
//提示
//给你一个未排序的整数数组 nums ，请你找出其中没有出现的最小的正整数。
//
//请你实现时间复杂度为 O(n) 并且只使用常数级别额外空间的解决方案。
//
//
//示例 1：
//
//输入：nums = [1,2,0]
//输出：3
//解释：范围 [1,2] 中的数字都在数组中。
//示例 2：
//
//输入：nums = [3,4,-1,1]
//输出：2
//解释：1 在数组中，但 2 没有。
//示例 3：
//
//输入：nums = [7,8,9,11,12]
//输出：1
//解释：最小的正数 1 没有出现。
public class day16 {
    public int firstMissingPositive(int[] nums) {
        int len=nums.length;
        int flag=0;
        int temp =0;
        while (flag<len){
            //判断是否在区间内
            if(nums[flag]<1 || nums[flag]>len){
                flag++;
                continue;
            }
            //判断是否在应在的位置上
            if(nums[flag]==nums[nums[flag]-1]){
                flag++;
            }else {
                //交换
                temp=nums[flag];
                nums[flag]=nums[nums[flag]-1];
                nums[temp-1]=temp;
            }

        }
        flag=-1;
        for(int i=0;i<len;i++){
            if(nums[i]!=i+1){
                flag= i+1;
                break;
            }
        }
        if(flag==-1){
            return len+1;
        }
        return flag;
    }

    public static void main(String[] args) {
        day16 d=new day16();
        System.out.println(d.firstMissingPositive(new int[]{3,4,-1,1}));
        System.out.println(d.firstMissingPositive(new int[]{1,2,0}));

    }
}
