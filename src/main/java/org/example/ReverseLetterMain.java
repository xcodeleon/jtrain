package org.example;

import java.util.Scanner;

public class ReverseLetterMain {

    static void main() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите строку с буквами, цифрами и символами: ");

        String input = scanner.nextLine();

        String result = ReverseLetter.reversLetter(input);

        System.out.println("Результат: " + result);

        scanner.close();
    }
}
