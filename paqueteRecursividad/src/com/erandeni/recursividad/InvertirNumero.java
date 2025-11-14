package com.erandeni.recursividad;

public class InvertirNumero {


    public static void invertirNumero(int n) {
        if (n < 10) {
            System.out.print(n);
        } else {
            System.out.print(n % 10);
            invertirNumero(n / 10);
        }
    }

}
