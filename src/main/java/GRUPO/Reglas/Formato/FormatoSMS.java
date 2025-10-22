package GRUPO.Reglas.Formato;

import GRUPO.Modelado.Mensaje;

public class FormatoSMS implements  FormatoMensaje{
    @Override
    public void Formato(Mensaje mensaje) {
        System.out.println("==================SMS===================");
        System.out.println("Telefono remitente: " + mensaje.getRemitente());
        System.out.println("Mensaje \n" + mensaje.getDescripcion());
        System.out.println("Para: "+ mensaje.getDestinatario());
        System.out.println("=====================================");
    }
}
