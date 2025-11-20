package com.example.demo;
//个人傻鸟思路
public class day06 {
    public int trap(int[] height) {
        int [] l_max = new int[height.length];
        int [] r_max= new int[height.length];
        int max=0;
        int sum=0;
        int temp=0;
        //计算数组左边边最大值
        for (int i = 0; i < height.length; i++) {
            l_max[i]=max;
            max=Math.max(max,height[i]);
        }
        //计算数组右边最大值
        max=0;
        for (int i = height.length-1; i >0; i--) {
            r_max[i]=max;
            max=Math.max(max,height[i]);
        }
        //计算积水量
        for(int i=0;i<height.length;i++){
            temp=Math.min(l_max[i],r_max[i]);
            if(temp-height[i]>0){
                sum=sum+(temp-height[i]);
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        day06 d = new day06();
        System.out.println(d.trap(new int[]{4, 2, 0, 3, 2, 5}));
        System.out.println(d.trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));
        System.out.println(d.trap(new int[]{6,4,2,0,3,2,0,3,1,4,5,3,2,7,5,3,0,1,2,1,3,4,6,8,1,3}));
    }
}
