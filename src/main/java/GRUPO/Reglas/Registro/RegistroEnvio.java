package GRUPO.Reglas.Registro;

import GRUPO.Modelado.Mensaje;

public class RegistroEnvio {

    public void registrar(Mensaje mensaje) {
        System.out.println("=========================================");
        System.out.println("Registro del mensaje");
        System.out.println("Remitente: " + mensaje.getRemitente());
        System.out.println("Destinatario: " + mensaje.getDestinatario());
        System.out.println("Descripción: " + mensaje.getDescripcion());
        System.out.println("=========================================");
    }
}
