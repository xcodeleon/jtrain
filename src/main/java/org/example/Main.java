package org.example;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите строку с буквами, цифрами и символами: ");

        String input = scanner.nextLine();

        String result = StringUtil.reverseLetter(input);

        System.out.println("Результат: " + result);

        scanner.close();
    }
}
