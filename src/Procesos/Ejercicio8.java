package Procesos;

import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String entrada=sc.nextLine();
        String[] partes=entrada.split(" ");
        if (partes.length!=3){
            System.out.println("error debe ser numero operacion numero");
            return;
        }
        try {
            double n1=Double.parseDouble(partes[0]);
            String operando=partes[1];
            double n2=Double.parseDouble(partes[2]);
            double resultado;
            switch (operando){
                case "+":
                    resultado=n1+n2;
                    System.out.println("el resultado de la suma es: " +resultado);
                    break;
                case "-":
                    resultado=n1-n2;
                    System.out.println("el resultado de la resta es: " +resultado);
                    break;
                case "*":
                    resultado=n1*n2;
                    System.out.println("el resultado de la multiplicacion es: " +resultado);
                    break;
                case "/":
                    if (n2==0){
                        System.out.println("no se puede dividir entre cero");
                    }else{
                        System.out.println("El resultado de la division es :" +n1/n2);
                    }
                    break;
                default:
                    System.out.println("opcion invalida debe ser (+ - * /)");
            }

        } catch (NumberFormatException e) {
            System.out.println("roor los operandos deben ser numeros");
        }
    }
}
