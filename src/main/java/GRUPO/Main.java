package GRUPO;


import GRUPO.Reglas.Ingresar.IngresarEmail;
import GRUPO.Reglas.Ingresar.IngresarMensaje;
import GRUPO.Reglas.Ingresar.IngresarSMS;
import GRUPO.Reglas.Ingresar.IngresarWhatsApp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        IngresarMensaje ingresarEmail = new IngresarEmail();
        IngresarMensaje ingresarWhatsapp = new IngresarWhatsApp();
        IngresarMensaje ingresarSMS = new IngresarSMS();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do{
            System.out.println("BIENVENIDO");
            System.out.println("¿Que tipo de mensaje quiere enviar?");
            System.out.println("1. EMAIL");
            System.out.println("2. WHATSAPP");
            System.out.println("3. SMS");
            System.out.println("4. SALIR");
            opcion = sc.nextInt();
            if(opcion == 4){
                break;
            }else{
                switch(opcion){
                    case 1: ingresarEmail.enviarMensaje();
                    break;
                    case 2: ingresarWhatsapp.enviarMensaje();
                    break;
                    case 3: ingresarSMS.enviarMensaje();
                    break;
                }
            }
        }while(opcion != 4);
    }
}