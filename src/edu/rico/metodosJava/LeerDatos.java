package edu.rico.metodosJava;

import java.util.Scanner;

public class LeerDatos {


    public static String leerTexto(Scanner teclado){

        return teclado.nextLine();
    }

    public static int leerEnteros(Scanner teclado){
        return teclado.nextInt();
    }
}
