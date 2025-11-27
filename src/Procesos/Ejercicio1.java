package Procesos;

public class Ejercicio1 {
    public static void main(String[] args) {
        if (args.length!=3){
            System.out.println("Error se necesitan 3 argumentos (opercacion n1 n2");
            return;
        }
        String operacion=args[0];
        double n1,n2;
        try{
            n1=Double.parseDouble(args[1]);
            n2=Double.parseDouble(args[2]);
            switch (operacion){
                case "suma":
                    System.out.println("Resultado: " + (n1+n2));
                    break;
                case "resta":
                    System.out.println("Resultado: " +(n1-n2));
                    break;
                case "multiplicacion":
                    System.out.println("Resultado: " +(n1*n2));
                    break;
                case "division":
                    if (n2==0){
                        System.out.println("no se puede divisir entre cero");
                    }else{
                        System.out.println("Resultado: " +(n1/n2));
                    }
                    break;
                default:
                    System.out.println("Operacion no valida use(suma,resta,multiplicacion,division");
            }

        }catch (NumberFormatException e){
            System.out.println("Error los argumentois 2 y 3 deben ser numeros");
        }
    }

}
