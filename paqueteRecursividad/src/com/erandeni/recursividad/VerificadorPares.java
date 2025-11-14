package com.erandeni.recursividad;

public class VerificadorPares {

    public static boolean esPar(int n) {
        if (n == 0) return true;
        if (n == 1) return false;
        return esPar(n - 2); // llamo a la funcion de nuevo
    }

}
