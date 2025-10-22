package GRUPO.Reglas.Ingresar;

import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Canales.Notificacion;
import GRUPO.Reglas.Canales.SMS;
import GRUPO.Reglas.Canales.WhatsApp;

import java.util.Scanner;

public class IngresarSMS implements IngresarMensaje {
    Notificacion SMS = new SMS();
    String chat;
    String descripcion;
    String destinatario;
    Scanner sc = new Scanner(System.in);

    @Override
    public void enviarMensaje() {
        System.out.println("INGRESE SU NUMERO: ");
        chat = sc.nextLine();
        System.out.println("INGRESE SU DESTINATARIO: ");
        destinatario = sc.nextLine();
        System.out.println("INGRESE EL MENSAJE");
        descripcion = sc.nextLine();

        Mensaje mensaje = new Mensaje(chat, descripcion, destinatario );

        SMS.enviar(mensaje);
    }
}