package Procesos;

public class Ejercicio7 {
    public static void main(String[] args) {
        if (args.length==0){
            System.out.println("error no se proporciono email");
            System.exit(1);
        }
        String email=args[0];
        if (email.contains("@") && email.contains(".")){
            System.out.println("email valido: " +email);
            System.exit(0);
        }else{
            System.out.println("Email no valido" +email);
            System.exit(2);
        }
    }
}
