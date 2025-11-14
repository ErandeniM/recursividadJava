/**
 * Programar un algoritmo recursivo que permita saber si un numero es par o impar.
 * Programar un algoritmo recursivo que permita invertir un número.
 * Escribir un método recursivo vocales para calcular el numero de vocales de una cadena (String).
 * Programar un algoritmo recursivo que permita hacer una multiplicación, utilizando el método Ruso.
 */
package com.erandeni.recursividad;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

//son pares
        System.out.println("Ingresa un numero para saber si es par o impar:");
        int numero = input.nextInt();
        input.nextLine();

        boolean resultadoPares = VerificadorPares.esPar(numero);
        System.out.println("El numero " + numero + " es: " + (resultadoPares ? "par" : "impar"));
        System.out.println();
//voltear un numero
        System.out.println("Ingresa un numero para invertirlo:");
        int numeroInvertir = input.nextInt();
        input.nextLine();


        System.out.println("El numero " + numeroInvertir + " queda invertido así: " );
        InvertirNumero.invertirNumero(numeroInvertir);
        System.out.println();
//contar las vocales
        System.out.println("\nIngresa una palabra para contar las vocales:");
        String palabra = input.nextLine();

        ContarVocales totalVocales = new ContarVocales();
        totalVocales.contarVocales(palabra);

            System.out.println("Vocales en la palabra:" + palabra);
            System.out.println("A: " + totalVocales.getA());
            System.out.println("E: " + totalVocales.getE());
            System.out.println("I: " + totalVocales.getI());
            System.out.println("O: " + totalVocales.getO());
            System.out.println("U: " + totalVocales.getU());
            System.out.println("Total de vocales: " + totalVocales.getTotalVocales());
        System.out.println();
//multiplicacion metodo ruso
        System.out.println("Ingresa el primer numero a multiplicar a través del método de la multiplicación rusa:");
int numeroMult1 = input.nextInt();
input.nextLine();
        System.out.println("Ingresa el segundo numero a multiplicar:");
    int numeroMult2 = input.nextInt();
    input.nextLine();
    int resultado = MultiplicacionRusa.multiplicacionRusa(numeroMult1, numeroMult2);
        System.out.println("El resultado de la multiplicacion de " + numeroMult1 + " y " + numeroMult2 + " es: " + resultado +".");

    }
}
