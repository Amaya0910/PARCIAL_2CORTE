package GRUPO.Reglas.Ingresar;

import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Canales.Notificacion;
import GRUPO.Reglas.Canales.WhatsApp;
import GRUPO.Reglas.Formato.FormatoEmail;
import GRUPO.Reglas.Formato.FormatoMensaje;
import GRUPO.Reglas.Formato.FormatoWhatsApp;
import GRUPO.Reglas.Validar.ValidarEmail;
import GRUPO.Reglas.Validar.ValidarMensaje;
import GRUPO.Reglas.Validar.ValidarWhatsApp;

import java.util.Scanner;

public class IngresarWhatsApp implements IngresarMensaje {
    Notificacion whatsapp = new WhatsApp();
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

        whatsapp.enviar(mensaje);
    }
}