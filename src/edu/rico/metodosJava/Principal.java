package edu.rico.metodosJava;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int a = 10;
        int b = 20;
        //un método que sume dos números
        System.out.println(Principal.sumar(2, 6));
        int resultado = Principal.sumar(8,9);
        System.out.println(resultado);
        //suma es variable local de main
        int suma = Principal.sumar(a,b);
        System.out.println(suma);
        System.out.println("Resultado de la resta: " + Restar.restar(4, 9));
        System.out.println("Introduce texto");
        String stringRecogido = LeerDatos.leerTexto(teclado);
        System.out.println("Introduce un primer entero");
        int enteroRecogido = LeerDatos.leerEnteros(teclado);
        System.out.println("Introduce un segundo entero");
        int enteroRecogido2 = LeerDatos.leerEnteros(teclado);
        System.out.println(stringRecogido);
        System.out.println(enteroRecogido);
        int resultadoResta = Restar.restar(enteroRecogido, enteroRecogido2);
        System.out.println(resultadoResta);
    }

    private static int sumar(int num1, int num2){
        //suma es variable local de sumar
        int suma = num1 + num2;
        return suma;
    }
}
