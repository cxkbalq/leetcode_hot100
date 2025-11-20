package com.example.demo;

public class day06_br {
    public int trap(int[] height) {
         int len=height.length;
         int [] l_max=new int[len];
         int [] r_max=new int[len];
         l_max[0]=height[0];
         r_max[len-1]=height[len-1];
        for (int i = 1; i < len; i++) {
            int flag=Math.max(l_max[i-1],height[i]);
            l_max[i]=flag;
        }
        for (int i = len-2; i >=0; i--) {
            int flag=Math.max(r_max[i+1],height[i]);
            r_max[i]=flag;
        }
        // 计算积水量
        int sum = 0;
        for (int i = 0; i < len; i++) {
            sum += Math.min(l_max[i], r_max[i]) - height[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        day06_br d = new day06_br();
        System.out.println(d.trap(new int[]{4, 2, 0, 3, 2, 5}));
        System.out.println(d.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        System.out.println(d.trap(new int[]{6,4,2,0,3,2,0,3,1,4,5,3,2,7,5,3,0,1,2,1,3,4,6,8,1,3}));
    }
}
