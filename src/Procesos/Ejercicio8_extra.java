package Procesos;

import java.io.*;
import java.nio.Buffer;
import java.util.Scanner;

public class Ejercicio8_extra {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("introduce una operacion:\n");
        String operacion=sc.nextLine()+"\n";
        ProcessBuilder pb=new ProcessBuilder("java","Procesos.Ejercicio8");
        File directorio=new File("./out/production/serviciosyprocesos1");
        Process proceso=null;
        pb.directory(directorio);
        try {
            proceso=pb.start();
            //enviar operacion al hijo
            OutputStream enviador=proceso.getOutputStream();
            enviador.write(operacion.getBytes());
            enviador.flush();
            enviador.close();

            //leer salida del proceso hijo
            InputStream salidahijo=proceso.getInputStream();
            BufferedReader lector=new BufferedReader(new InputStreamReader(salidahijo));

            String linea=lector.readLine();
            if (linea!=null){
                //guardar en archivo
                BufferedWriter escritor=new BufferedWriter(new FileWriter("salida.txt"));
                while (linea!=null){
                    System.out.println("leyendo: " +linea);
                    escritor.write(linea);
                    escritor.newLine();
                    linea= lector.readLine();
                }
                escritor.close();
                System.out.println("datos guardados correctamente en salida.txt");
            }else{
                System.out.println("el proceso no genero salida");
            }
            lector.close();
            salidahijo.close();
            System.out.println("datos guardados corectamente en salida.txt");

        }catch (IOException e){
            e.printStackTrace();
        }
        sc.close();
    }
}
