package com.example.demo;

import java.util.*;

public class test {
    public int[] twoSum(int[] nums, int target) {
        int [] ans=new int [2];
        Map<Integer,Integer> map=new HashMap<>(nums.length);
        for(int i=0;i<nums.length;i++){
            int t=target-nums[i];
            if(map.containsKey(t)){
                ans[0]=map.get(t);
                ans[1]=i;
            }else{
                map.put(nums[i],i);
            }
        }
        return ans;
    }
    public int subarraySum(int[] nums, int k) {
        int ans = 0;
        int sums[] = new int[nums.length + 1];
        sums[0] = 0;
        for (int i = 0; i < nums.length; i++) {
            sums[i + 1] = sums[i] + nums[i];
        }
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(sums[i + 1] - k)) {
                ans += map.get(sums[i + 1] - k);
            }
            map.put(sums[i + 1], map.getOrDefault(sums[i + 1], 0) + 1);
        }

        return ans;
    }

    public int[] maxSlidingWindow(int[] nums, int k) {
        int [] ints= Arrays.copyOfRange(nums,0,k+1);
        int [] ans=new int[nums.length-k+1];
        Arrays.sort(ints);
        int max=ints[ints.length-1];
        ans[0]=max;
        List<Integer> list=new ArrayList<>();
        list.add(max);
        int flag=1;
        for(int i=k;i<nums.length;i++){
            if(nums[i]>max || k>=1){
                ans[flag]=nums[i];
                max=nums[i];
            }else{
                ans[flag]=max;
            }
            flag++;
        }
        return ans;
    }

    public static void main(String[] args) {
        test test = new test();
        System.out.println(test.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3));
        //System.out.println(test.maxSlidingWindow(new int[]{1,-1},1));
        //System.out.println(test.subarraySum(new int[]{1,2,3}, 3));
    }
}
