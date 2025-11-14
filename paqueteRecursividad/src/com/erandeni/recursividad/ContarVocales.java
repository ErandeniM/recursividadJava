package com.erandeni.recursividad;

public class ContarVocales {
    int a;
    int e;
    int o;
    int u;
    int i;

    public ContarVocales() {
        this.a = 0;
        this.e = 0;
        this.i = 0;
        this.o = 0;
        this.u = 0;
    }

    public void cantidadVocalesRecursividad(String palabra) {
        if (palabra.isEmpty()) {
            return;
        }
        char letra = Character.toLowerCase(palabra.charAt(0));

        switch (letra) {
            case 'a':
                this.a++;
                break;
            case 'e':
                this.e++;
                break;
            case 'i':
                this.i++;
                break;
            case 'o':
                this.o++;
                break;
            case 'u':
                this.u++;
                break;
        }
        cantidadVocalesRecursividad(palabra.substring(1));
    }

    public void contarVocales(String palabra) {
        this.a = 0;
        this.e = 0;
        this.i = 0;
        this.o = 0;
        this.u = 0;

        cantidadVocalesRecursividad(palabra);
    }

    public int getA() {
        return a;
    }

    public int getE() {
        return e;
    }

    public int getI() {
        return i;
    }

    public int getO() {
        return o;
    }

    public int getU() {
        return u;
    }

    public int getTotalVocales() {
        return a + e + i + o + u;
    }


}
