package edu.fscj.cen3024c;

import java.util.Scanner;


public class Main {
    public static void main(String []args) {


        Scanner scanner = new Scanner(System.in);

        int [][] board1 = new int [9][9];
        int [][] board2 = new int [9][9];

        int row ;
        int col ;
        boolean gameOver = false;
        int attack ;

        //THIS FIRST LOOP CHECKS IF THE GAME IS OVER. STILL NEEDS CLASS
        do{
            // THIS SECOND LOOP ENSURES PLAYER ONE DOES NOT GO OUT OF BOUNDS OR CHOOSE A SPOT ALREADY CHOSEN
            do{

                System.out.println("Player 1 enter a enter 2 numbers from 1-9");
                attack = scanner.nextInt();
                row = (attack/10)-1;
                col = (attack%10)-1;

                // CHECKS IF POSITION IS ALREADY PICKED
                if (inUse1(board1, row, col)){
                    System.out.println("Position picked already");

                }


                // CHECKS IF PLAYER IS OUT OF BOUND
                else if (outOfBounds(board1, row, col)){
                    System.out.println("You are out of bounds");

                }
            }

            // RESTARTS THE LOOP IF THE CONDITIONS ARE NOT MET
            while (inUse1(board1, row, col) || outOfBounds(board1, row, col));

            // PLAYS THE POSITION ON BOARD ONE
            play1(board1, row, col);
            System.out.println("hit");

            do{

                System.out.println("Player 2 enter a enter 2 numbers from 1-9");
                attack = scanner.nextInt();
                row = (attack/10)-1;
                col = (attack%10)-1;


                if (inUse2(board2, row, col)){
                    System.out.println("Position picked already");}

                else if (outOfBounds2(board2, row, col)){
                    System.out.println("You are out of bounds");}


            } while (inUse2(board2, row, col) || outOfBounds(board2, row, col));


            play2(board2, row, col);
            System.out.println("hit");

        }

        while(!gameOver);
    }


    //WHEN WE USE CLASSES, WE CAN OVERLOAD THESE METHODS
    static void play1 (int [][] board1, int row, int col){
        board1 [row][col] =1;
    }

    static boolean inUse1(int [][] board1, int row, int col) {
        return board1 [row][col] ==1;
    }
    static boolean outOfBounds(int [][] board1, int row, int col){
        return row <0 || row >= board1.length || col <0 || col >= board1.length;

    }
    static boolean outOfBounds2(int [][] board2, int row, int col){
        return row <0 || row >= board2.length || col <0 || col >= board2.length;

    }
    static void play2 (int [][] board2, int row, int col){
        board2 [row][col] =1;
    }
    static boolean inUse2(int [][] board2, int row, int col) {
        return board2 [row][col] ==1;

    }




}



