package org.example;

import java.util.Arrays;

public class RotateImage {
    public static void main(String[] args) {
        int matrix[][] = {
                {5, 1, 9, 11},
                {2, 4, 8, 10},
                {13, 3, 6, 7},
                {15, 14, 12, 16}
        };
        int result[][] = rotate(matrix);
        for (int i = 0; i < result.length; i++) {           // rows
            for (int j = 0; j < result[i].length; j++) {    // columns
                System.out.print(result[i][j] + " ");
            }
            System.out.println(); // new line after each row
        }
//        System.out.println(Arrays.deepToString(matrix));
    }

    private static int[][] rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<(n+1)/2;i++){  //n+1 becoz if matrix 5*5 it needs 3 iteration outer-loop
            for(int j=0;j<n/2;j++){ //outer matrix
                int temp=matrix[i][j];
                matrix[i][j]=matrix[n-1-j][i];
                matrix[n-1-j][i]=matrix[n-1-i][n-1-j];
                matrix[n-1-i][n-1-j]=matrix[j][n-1-i];
                matrix[j][n-1-i]=temp;
            }
        }
        return matrix;
    }

}
