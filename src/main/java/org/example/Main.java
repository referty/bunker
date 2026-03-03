package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int size;
        int cordsY;
        int cordsX;
        Scanner inputHandler = new Scanner(System.in);

        System.out.println("Симулятор аварии в бункере. Укажите сначала размер бункера");
        size = inputHandler.nextInt();
        if(size <= 0){
            return;
        }
        System.out.println("Теперь укажите X координату авариии.");
        cordsX = inputHandler.nextInt();
        if(cordsX <0 || cordsX >= size ){
            return;
        }
        System.out.println("Теперь Y координату аварии.");
        cordsY = inputHandler.nextInt();
        if(cordsY <0 || cordsY >= size ){
            return;
        }



        char[][] bunker = new char[size][size];
        bunker[cordsX][cordsY] = 100;

        double distance;
        double temperature;
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                distance = Math.sqrt(Math.pow(cordsY - i, 2) + Math.pow(cordsX - j, 2));
                temperature = 100 / (distance + 1);
                if (temperature >= 90) {
                    bunker[i][j] = '@';
                }
                if (temperature >= 50 && temperature < 90) {
                    bunker[i][j] = '#';
                }
                if (temperature >= 25 && temperature < 50) {
                    bunker[i][j] = '*';
                }
                if (temperature >= 10 && temperature < 25) {
                    bunker[i][j] = '.';
                }
                if (temperature < 10) {
                    bunker[i][j] = ' ';
                }
            }
        }

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(bunker[i][j]);
            }
            System.out.println();
        }
    }
}