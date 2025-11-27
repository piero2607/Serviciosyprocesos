package Procesos;

import java.io.*;
import java.util.Scanner;

public class Ejercicio4_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Introduce un texto para contar palabras:\n");
        String cadena=sc.nextLine()+"\n";
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio4");
        File directorio=new File("./out/production/serviciosyprocesos1");
        pb.directory(directorio);
        try {
            Process proceso=pb.start();
            OutputStream enviador=proceso.getOutputStream();
            enviador.write(cadena.getBytes());
            enviador.flush();

            FileWriter guardarsalida=new FileWriter("resultado-palabra.txt");
            BufferedWriter escritor=new BufferedWriter(guardarsalida);

            InputStream salidahijo=proceso.getInputStream();
            BufferedReader lector=new BufferedReader(new InputStreamReader(salidahijo));

            String linea=lector.readLine();
            while (linea!=null){
                escritor.write(linea);
                escritor.newLine();
                linea= lector.readLine();
            }
            escritor.close();
            lector.close();
            salidahijo.close();
            enviador.close();
            System.out.println("guardado exitoso en resultado-palabra.txt");

        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
