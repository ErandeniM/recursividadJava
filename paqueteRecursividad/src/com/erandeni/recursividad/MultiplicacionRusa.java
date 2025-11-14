package com.erandeni.recursividad;

public class MultiplicacionRusa {

    public static int multiplicacionRusa(int a, int b) {
        // Caso base: cuando a llega a 0
        if (a == 0) return 0;

        // Si a es impar, sumar b y continuar
        if (a % 2 != 0) {
            return b + multiplicacionRusa(a / 2, b * 2);
        }
        // Si a es par, solo continuar
        else {
            return multiplicacionRusa(a / 2, b * 2);
        }
    }
}
