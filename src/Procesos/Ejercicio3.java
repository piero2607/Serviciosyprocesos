package Procesos;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        if (args.length==0){
            System.out.println("No hay cadena para contar vocales");
            System.exit(1);
        }
        String texto=args[0];
        int contador=0;
        for (char c:texto.toLowerCase().toCharArray()) {
            if ("aeiouáéíóú".indexOf(c)!=-1){
                contador++;
            }
        }
        System.out.println("numero de vocales en el texto: " + contador);
    }
}
