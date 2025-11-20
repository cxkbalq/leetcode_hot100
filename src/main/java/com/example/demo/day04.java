package com.example.demo;



//给定一个数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
//
//请注意 ，必须在不复制数组的情况下原地对数组进行操作。
//
//
//
//示例 1:
//
//输入: nums = [0,1,0,3,12]
//输出: [1,3,12,0,0]
//示例 2:
//
//输入: nums = [0]
//输出: [0]
//
//
//提示:
//
//        1 <= nums.length <= 104
//        -231 <= nums[i] <= 231 - 1
//
//
//进阶：你能尽量减少完成的操作次数吗？


import java.util.Arrays;

public class day04 {
    public void moveZeroes(int[] nums) {
        int tail=nums.length-1;
        for(int i=0;i<nums.length;i++){
            if(i>=tail){
                break;
            }
            if(nums[i]==0){
                //整体向前平移
                for(int j=i;j<tail;j++){
                    nums[j]=nums[j+1];
                }
                nums[tail]=0;
                tail--;
                i--;
            }
        }
    }

    public static void main(String[] args) {
        int[]arr=new int[1];
        day04 obj=new day04();
        obj.moveZeroes(new int[]{0,1,0,3,12});
    }
}
class Solution {
    public void moveZeroes(int[] nums) {
        //左指针一次增加，右指针指非0，交换
        int left = 0, right = 0;
        int n = nums.length;
        while(right<n){
            if(nums[right]!=0){
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
            }
            right++;
        }
    }
}