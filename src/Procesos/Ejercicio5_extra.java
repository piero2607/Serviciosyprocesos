package Procesos;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ejercicio5_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Este programa ejecuta el juego de adivinar el número");
        System.out.println("Presiona Enter para comenzar...");
        sc.nextLine();
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio5");
        File directorio=new File("./out/production/serviciosyprocesos1");
        pb.directory(directorio);
        try {
            Process proceso=pb.start();
            

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
