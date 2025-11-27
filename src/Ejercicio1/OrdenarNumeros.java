package Ejercicio1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrdenarNumeros {
    public static void main(String[] args) {
        try {
            InputStreamReader isr = new InputStreamReader(System.in);
            BufferedReader br = new BufferedReader(isr);
            String lineateclado = null;
            while ((lineateclado = br.readLine()) != null) {
                String datos[]=lineateclado.split(" ");
                int numeros[]=new int[datos.length];
                for (int i = 0; i < numeros.length ; i++) {
                    numeros[i]=Integer.parseInt(datos[i]);
                }
                Arrays.sort(numeros);
                for (int i = 0; i < numeros.length ; i++) {
                    System.out.print(numeros[i] +" ");
                }
                System.out.println(" ");
            }
        }catch(IOException ex){
            Logger.getLogger(OrdenarNumeros.class.getName()).log(Level.SEVERE,null,ex);
        }
    }
}
