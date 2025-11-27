package Procesos;

public class Ejercicio2 {
    public static void main(String[] args) {
        if (args.length!=1){
            System.out.println("Debe haber un argumento para dar su tabla de multiplicar");
            return;
        }
        try {
            int numero=Integer.parseInt(args[0]);
            System.out.println("tabla de multiplicar de " +numero+ ":");
            for (int i = 0; i <10 ; i++) {
                System.out.println(numero + "x" + i +"=" +(numero*i));
            }

        }catch (NumberFormatException e){
            System.out.println("el argumento debe ser un numero entero");
        }
    }
}
