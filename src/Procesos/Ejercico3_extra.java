package Procesos;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ejercico3_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ingresa una cadena de texto:\n");
        String cadena=sc.nextLine();
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio3",cadena);
        File file=new File("./out/production/serviciosyprocesos1");
        pb.directory(file);
        try {
            Process proceso=pb.start();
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
