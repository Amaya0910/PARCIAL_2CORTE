package GRUPO.Reglas.Formato;

import GRUPO.Modelado.Mensaje;

public class FormatoEmail implements FormatoMensaje {
    @Override
    public void Formato(Mensaje mensaje) {
        System.out.println("=====================================");
        System.out.println(" Correo ELectronico del remitente: " + mensaje.getRemitente());
        System.out.println("Correo \n" + mensaje.getDestinatario());
        System.out.println("=====================================");
    }
}
