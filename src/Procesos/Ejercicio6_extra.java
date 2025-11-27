package Procesos;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ejercicio6_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introiduce una edad:\n");
        String edad=sc.nextLine();
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio6",edad);
        Process proceso=null;
        File archivo=new File("./out/production/serviciosyprocesos1");

        try{
            proceso=pb.start();
            BufferedReader lector=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea= lector.readLine();
            if (linea==null){
                System.out.println("no hay salida del proceso");
            }else{
               while (linea!=null){
                   System.out.println(linea);
                   linea=lector.readLine();
               }
            }
            lector.close();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
