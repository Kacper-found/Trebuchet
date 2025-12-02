package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

    public static void main(String[] args) {
        String sciezkaPliku = "C:\\Users\\Egzamin\\Documents\\KacperZ\\zadanie\\untitled\\src\\main\\resources\\2023_1_input.txt";
        try {
            String wejscie = new String(Files.readAllBytes(Paths.get(sciezkaPliku)));

            int suma = obliczSumeWartosciKalibracyjnych(wejscie);
            System.out.println("Suma wszystkich wartości kalibracyjnych wynosi: " + suma);
        } catch (IOException e) {
            System.err.println("Błąd przy odczycie pliku: " + e.getMessage());
        }
    }

    public static String[] podzielNaLinie(String wejscie) {
        return wejscie.split("\r?\n");
    }

    public static int obliczWartoscKalibracyjna(String linia) {
        int pierwszaCyfra = 0;
        int ostatniaCyfra = 0;

        for (int i = 0; i < linia.length(); i++) {
            char c = linia.charAt(i);
            if (Character.isDigit(c)) {
                if (pierwszaCyfra == 0) {
                    pierwszaCyfra = Character.getNumericValue(c);
                }
                ostatniaCyfra = Character.getNumericValue(c);
            }
        }

        return pierwszaCyfra * 10 + ostatniaCyfra;
    }

    public static int obliczSumeWartosciKalibracyjnych(String wejscie) {
        String[] linie = podzielNaLinie(wejscie);
        int calkowitaSuma = 0;

        for (String linia : linie) {
            int wartoscKalibracyjna = obliczWartoscKalibracyjna(linia);
            calkowitaSuma += wartoscKalibracyjna;
        }
        return calkowitaSuma;
    }
}
