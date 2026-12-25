package org.example.TextProcessingExercise;

import java.util.Scanner;

public class E04_CaesarCipher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String decryptedText = scanner.nextLine();
        String encryptedText = "";

        for (char symbol : decryptedText.toCharArray()) {
            char encryptedSymbol = (char)(symbol + 3);
            encryptedText += encryptedSymbol;
        }

        System.out.println(encryptedText);
    }
}
