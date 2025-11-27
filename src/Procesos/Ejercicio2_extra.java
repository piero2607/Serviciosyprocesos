package Procesos;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ejercicio2_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce un numero para darte su tabla de multiplicar:f" +"\n");
        String numero=sc.nextLine();
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio2",numero);
        Process proceso=null;
        File archivo=new File("./out/production/serviciosyprocesos1");
        pb.directory(archivo);
        try {
            proceso=pb.start();
            BufferedReader lector=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea;
            while ((linea=lector.readLine())!=null){
                System.out.println(linea);
            }
            lector.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
