package com.example.demo;

public class day17 {
    public void setZeroes(int[][] matrix) {
        int flag=Integer.MAX_VALUE;
        int row_len=matrix.length,col_len=matrix[0].length;
        for(int row=0;row<row_len;row++){
            for(int col=0;col<col_len;col++){
                //如果当前为0更新其上下左右位置
                if(matrix[row][col]==0){
                    //上下
                    for (int i=0;i<col_len;i++){
                        if(matrix[row][i]==0){
                            continue;
                        }
                        matrix[row][i]=flag;
                    }
                    for (int i = 0; i < row_len; i++) {
                        if (matrix[i][col] == 0) {
                            continue;
                        }
                        matrix[i][col]=flag;
                    }
                }
            }
        }

        //将flag置0
        for(int row=0;row<row_len;row++){
            for(int col=0;col<col_len;col++){
                if(matrix[row][col]==flag){
                    matrix[row][col]=0;
                }
            }
        }
        //System.out.println();
    }


    public static void main(String[] args) {
        day17 d=new day17();
        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        d.setZeroes(matrix);
    }
}
