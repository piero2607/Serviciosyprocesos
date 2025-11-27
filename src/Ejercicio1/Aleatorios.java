package Ejercicio1;

public class Aleatorios {
    public static void main(String[] args) {
        int cantidadGTenerados=40;
        for (int i = 0; i <cantidadGTenerados ; i++) {
            System.out.print(GenerarAleatorios(0,100)+ " ");
        }

    }
    public  static int GenerarAleatorios(int minimo,int maximo){
        int num=(int)(Math.random()*(maximo-minimo+1)+minimo);
        return num;
    }
}
