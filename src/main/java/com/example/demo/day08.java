package com.example.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class day08 {
//    示例 1:
//
//    输入: s = "cbaebabacd", p = "abc"
//    输出: [0,6]
//    解释:
//    起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
//    起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
//    示例 2:
//
//    输入: s = "abab", p = "ab"
//    输出: [0,1,2]
//    解释:
//    起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
//    起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
//    起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        char[] nums_p = new char[26];
        char[] nums_s = new char[26];
        //计算p每个字母的数量
        for (int i = 0; i < p.length(); i++) {
            nums_p[p.charAt(i) - 'a']++;
        }
        int l=0;
        int r=0;
        while (r<s.length()) {
            if(r-l+1==p.length()) {
                //判断是否相同
                if(Arrays.equals(nums_p, nums_s)) {
                    list.add(l);
                }
                //移除不满足的
                nums_s[s.charAt(l)-'a']--;
                l++;
            }
            r++;
            nums_p[s.charAt(r)-'a']++;
        }
        return list;
    }
}
