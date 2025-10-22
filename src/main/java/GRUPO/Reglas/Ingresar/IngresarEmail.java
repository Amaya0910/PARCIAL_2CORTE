package GRUPO.Reglas.Ingresar;

import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Canales.Email;
import GRUPO.Reglas.Canales.Notificacion;

import java.util.Scanner;

public class IngresarEmail implements IngresarMensaje {
    Notificacion email = new Email();
    String correo;
    String descripcion;
    String destinatario;
    Scanner sc = new Scanner(System.in);

    @Override
    public void enviarMensaje() {
        System.out.println("INGRESE SU CORREO: ");
        correo = sc.nextLine();
        System.out.println("INGRESE SU DESTINATARIO: ");
        destinatario = sc.nextLine();
        System.out.println("INGRESE EL MENSAJE");
        descripcion = sc.nextLine();

        Mensaje mensaje = new Mensaje(correo, descripcion, destinatario );

        email.enviar(mensaje);


    }




}
