package Procesos;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce la operación (suma/resta/multiplica/divide):");
        String operacion = sc.nextLine().toLowerCase().strip();

        System.out.println("Introduce el primer número:");
        String n1 = sc.nextLine();

        System.out.println("Introduce el segundo número:");
        String n2 = sc.nextLine();

        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio1",operacion,n1,n2);
        Process proceso=null;
        File archivo=new File("./out/production/serviciosyprocesos1");
        pb.directory(archivo);
        try{
            proceso=pb.start();
            BufferedReader lector=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea;
            while ((linea=lector.readLine())!=null){
                System.out.println(linea);
            }
            lector.close();
        }catch (IOException e){
            e.printStackTrace();
        }
        sc.close();
    }
}
