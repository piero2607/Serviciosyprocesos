package Procesos;

public class Ejercicio6 {
    public static void main(String[] args) {
        if (args.length==0){
            System.out.println("no hay numero");
            System.exit(1);
        }
        try{
           int edad=Integer.parseInt(args[0]);
           if (edad<0){
               System.out.println("Edad no valoida negativa");
               System.exit(2);
           } else if (edad<18) {
               System.out.println("Menor de edad");
               System.exit(3);
           } else if (edad>=67) {
               System.out.println("jubilado");
               System.exit(4);
           }else{
               System.out.println("adulto");
               System.exit(0);
           }

        }catch (NumberFormatException e){
            System.out.println("Error la edad debe ser un numero");
            System.exit(5);
        }
    }
}
