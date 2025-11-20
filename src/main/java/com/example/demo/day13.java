package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//以数组 intervals 表示若干个区间的集合，其中单个区间为 intervals[i] = [starti, endi] 。请你合并所有重叠的区间，并返回 一个不重叠的区间数组，该数组需恰好覆盖输入中的所有区间 。
//
//
//
//示例 1：
//
//输入：intervals = [[1,3],[2,6],[8,10],[15,18]]
//输出：[[1,6],[8,10],[15,18]]
//解释：区间 [1,3] 和 [2,6] 重叠, 将它们合并为 [1,6].
//示例 2：
//
//输入：intervals = [[1,4],[4,5]]
//输出：[[1,5]]
//解释：区间 [1,4] 和 [4,5] 可被视为重叠区间。
//示例 3：
//
//输入：intervals = [[4,7],[1,4]]
//输出：[[1,7]]
//解释：区间 [1,4] 和 [4,7] 可被视为重叠区间。
public class day13 {
    public int[][] merge(int[][] intervals) {
        List<int[]> list = new ArrayList<>();
        if(intervals.length==0){
            return list.toArray(new int[0][]);
        }
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        int st=intervals[0][0];
        int ed=intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if(ed<intervals[i][0]){
                int [] temp=new int[2];
                temp[0]=st;
                temp[1]=ed;
                list.add(temp);
                st=intervals[i][0];
                ed=intervals[i][1];
            }else {
                ed=Math.max(ed,intervals[i][1]);
            }
        }
        int [] temp=new int[2];
        temp[0]=st;
        temp[1]=ed;
        list.add(temp);
        return list.toArray(new int[0][]);
    }


    public static void main(String[] args) {
        day13 d=new day13();
        d.merge(new int[][] {{1,3}, {2,6}, {8,10}, {15,18}});
    }
}
