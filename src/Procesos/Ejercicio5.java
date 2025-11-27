package Procesos;

import java.util.Random;
import java.util.Scanner;
import java.io.IOException;


public class Ejercicio5{


        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            Random random=new Random();
            System.out.println("🎮 === JUEGO: ADIVINA EL NÚMERO ===");
            System.out.println("Voy a pensar un número entre 1 y 100.");
            System.out.println("¡tines 5 intentos para adivinarlo!");
            int numeroSecreto=random.nextInt(100)+1;
            int intentos=0;
            int maximoIntentos=5;
            boolean adivinado=false;
            System.out.println("\n💡 ¡Número secreto generado! Empieza a adivinar...");
            while (intentos<maximoIntentos && !adivinado){
                System.out.print("\nIntento " + (intentos + 1) + "/" + maximoIntentos + " - Tu número: ");
                try {
                    int numeroUsuario=sc.nextInt();
                    intentos++;
                    if (numeroUsuario == numeroSecreto) {
                        adivinado = true;
                        System.out.println("🎉 ¡FELICIDADES! ¡HAS GANADO!");
                        System.out.println("Adivinaste en " + intentos + " intentos.");
                    } else if (numeroUsuario < numeroSecreto) {
                        System.out.println("📈 El número secreto es MAYOR que " + numeroUsuario);
                    } else {
                        System.out.println("📉 El número secreto es MENOR que " + numeroUsuario);
                    }
                    if (intentos == 3 && !adivinado) {
                        System.out.println("💡 PISTA: El número está entre " +
                                (numeroSecreto - 10) + " y " + (numeroSecreto + 10));
                    }

                }catch (Exception e){
                    System.out.println("Eroor debes introducir un numero valido");
                    sc.next();
                }
            }
            if (!adivinado) {
                System.out.println("\n💀 ¡GAME OVER! Se te acabaron los intentos.");
                System.out.println("El número secreto era: " + numeroSecreto);
            }
            System.out.println("\n👋 ¡Gracias por jugar!");
        }
    }


