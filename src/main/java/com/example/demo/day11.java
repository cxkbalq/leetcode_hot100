package com.example.demo;
//给你一个字符串 s 、一个字符串 t 。返回 s 中涵盖 t 所有字符的最小子串。如果 s 中不存在涵盖 t 所有字符的子串，则返回空字符串 "" 。
//
//
//
//注意：
//
//对于 t 中重复字符，我们寻找的子字符串中该字符数量必须不少于 t 中该字符数量。
//如果 s 中存在这样的子串，我们保证它是唯一的答案。
//
//
//示例 1：
//·
//输入：s = "ADOBECODEBANC", t = "ABC"
//输出："BANC"
//解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
//示例 2：
//
//输入：s = "a", t = "a"
//输出："a"
//解释：整个字符串 s 是最小覆盖子串。
//示例 3:
//
//输入: s = "a", t = "aa"
//输出: ""
//解释: t 中两个字符 'a' 均应包含在 s 的子串中，
//因此没有符合条件的子字符串，返回空字符串。
//
//
//提示：
//"wegdtzwabazduwwdysdetrrctotpcepalxdewzezbfewbabbseinxbqqplitpxtcwwhuyntbtzxwzyaufihclztckdwccpeyonumbpnuonsnnsjscrvpsqsftohvfnvtbphcgxyumqjzltspmphefzjypsvugqqjhzlnylhkdqmolggxvneaopadivzqnpzurmhpxqcaiqruwztroxtcnvhxqgndyozpcigzykbiaucyvwrjvknifufxducbkbsmlanllpunlyohwfsssiazeixhebipfcdqdrcqiwftutcrbxjthlulvttcvdtaiwqlnsdvqkrngvghupcbcwnaqiclnvnvtfihylcqwvderjllannflchdklqxidvbjdijrnbpkftbqgpttcagghkqucpcgmfrqqajdbynitrbzgwukyaqhmibpzfxmkoeaqnftnvegohfudbgbbyiqglhhqevcszdkokdbhjjvqqrvrxyvvgldtuljygmsircydhalrlgjeyfvxdstmfyhzjrxsfpcytabdcmwqvhuvmpssingpmnpvgmpletjzunewbamwiirwymqizwxlmojsbaehupiocnmenbcxjwujimthjtvvhenkettylcoppdveeycpuybekulvpgqzmgjrbdrmficwlxarxegrejvrejmvrfuenexojqdqyfmjeoacvjvzsrqycfuvmozzuypfpsvnzjxeazgvibubunzyuvugmvhguyojrlysvxwxxesfioiebidxdzfpumyon"
//m == s.length
//n == t.length
//1 <= m, n <= 105
//s 和 t 由英文字母组成
public class day11 {
    public String minWindow(String s, String t) {
        char [] t_arr=new char[128];
        char [] s_arr=new char[128];
        for (char c:t.toCharArray()){
            t_arr[c]++;
        }
        int l=0;
        int ans_l=0;
        int ans_r=s.length();
        for (int r = 0; r < s.length(); r++) {
            s_arr[s.charAt(r)]++;
            //如果满足
            if(is_Cz(t_arr,s_arr)){
                //收缩左边
                while (is_Cz(t_arr,s_arr)){
                    if(r-l<ans_r-ans_l){
                        //更新记录
                        ans_l=l;
                        ans_r=r;
                    }
                    s_arr[s.charAt(l)]--;
                    l++;
                }
            }
        }
        return  ans_r == 9999 ? "" : s.substring(ans_l,ans_r+1);
    }

    public Boolean is_Cz(char [] t_arr,char [] s_arr){
        for (int i = 'a'; i < 'z'; i++) {
            if(s_arr[i]<t_arr[i]){
                return false;
            }
        }
        for (int i = 'A'; i < 'Z'; i++) {
            if(s_arr[i]<t_arr[i]){
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        day11 d=new day11();
        System.out.println(d.minWindow("a","b"));
    }
}
