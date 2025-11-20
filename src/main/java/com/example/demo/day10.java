package com.example.demo;

import java.util.*;

//2 4 7  //2

public class day10 {
    public int[] maxSlidingWindow(int[] nums, int k) {
        List<Integer> list = new ArrayList<>();
        //Deque<Integer> stack = new ArrayDeque<>();
        int[] ints = new int[nums.length - k + 1];
        int flag=0;
        int head=0;
        for (int i = 0; i < nums.length; i++) {
            //右出
            while (!list.isEmpty() && nums[list.get(list.size()-1)] < nums[i]) {
                list.remove(list.size()-1);
            }
            //添加下标
            list.add(i);
            //左出
            int left= i-k+1;
            if(left>list.get(0)){
                head++;
                //list.remove(0);
            }
            //left>=0记录
            if(left>=0){
                ints[flag]=nums[list.get(head)];
                flag++;
            }

        }
        return ints;
    }

    public static void main(String[] args) {
        day10 d = new day10();
        //System.out.println(d.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3));
        //System.out.println(d.maxSlidingWindow(new int[]{2,4,7},2));
        System.out.println(d.maxSlidingWindow(new int[]{7,2,4},2));
    }
}
