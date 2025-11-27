package Procesos;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce un texto:\n");
        String texto=sc.nextLine();
        texto=texto.trim();
        if (texto.isEmpty()){
            System.out.println("No hay palabra texto vacio");
        }else{
            String[] palabras=texto.split("\\s+");
            System.out.println("Encontre " +palabras.length+ " palabras" );
            for (String palabra:palabras){
                System.out.println("_" +palabra);
            }
        }
    }
}
