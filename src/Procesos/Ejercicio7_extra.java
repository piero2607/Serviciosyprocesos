package Procesos;

import java.io.*;
import java.util.Scanner;

public class Ejercicio7_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String email=sc.nextLine();
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio7",email);
        Process proceso=null;
        File archivo=new File("./out/production/serviciosyprocesos1");

        try {
            proceso=pb.start();
            BufferedReader lector=new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea= lector.readLine();
            if (linea==null){
                System.out.println("no hay email para salida");
            }else{
                BufferedWriter escritor=new BufferedWriter(new FileWriter("archivo.txt"));
                while (linea!=null){
                    escritor.write(linea);
                    escritor.newLine();
                    linea=lector.readLine();
                }
                escritor.close();
                System.out.println("escribimos en archivo email.txt");
            }
            lector.close();

        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
