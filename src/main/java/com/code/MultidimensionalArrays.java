package com.code;

import java.util.Arrays;

public class MultidimensionalArrays{
    public static void main(String[] args) {
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        System.out.println("Current Rows Count:" + arr.length);
        System.out.println("Current Columns Count:" + arr[0].length);

        addingNewRowOrColumn(arr);
        removingRowOrColumn(arr);

    }

    private static void removingRowOrColumn(int[][] arr) {
        int row = arr.length;
        int column = arr[0].length;
        int[][] newArr = new int[row][column-1];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column -1; j++) {
                newArr[i][j] = arr[i][j];
            }
        }

        System.out.println( Arrays.deepToString( newArr ) );
    }

    private static void addingNewRowOrColumn(int[][] arr) {
        //adding a new Row or Column
        int[][] newArr = new int[arr.length +1 ][arr[0].length];
        for(int i = 0; i < arr.length; i++){
            newArr[i] = Arrays.copyOf(arr[i], arr[i].length);
        }
        newArr[3] = new int[]{10, 11, 12};


        System.out.println( Arrays.deepToString( newArr ) );
    }
}