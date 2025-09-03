package clases;

import clases.Algoritmos;

public class Aplicacion {
    public static void main(String[] args) {


        System.out.println("¿4 es par? " + Algoritmos.esPar(4));
        System.out.println("¿7 es par? " + Algoritmos.esPar(7));

        System.out.println("¿2 es primo? " + Algoritmos.esPrimo(2));
        System.out.println("¿4 es primo? " + Algoritmos.esPrimo(4));
        System.out.println("¿13 es primo? " + Algoritmos.esPrimo(13));

        String original = "Hola Mundo";
        System.out.println("Original:" + original);
        System.out.println("Reverso:" + Algoritmos.stringEnReversa(original));

        System.out.println("¿'Anita lava la tina' es palíndromo? " + Algoritmos.esPalindromo("Anita lava la tina"));
        System.out.println("¿'Hola mundo' es palíndromo? " + Algoritmos.esPalindromo("Hola mundo"));


        System.out.println("secuencia FizzBuzz hasta 15:");
        Algoritmos.secuenciarFizzBuzz(15);
    }
}