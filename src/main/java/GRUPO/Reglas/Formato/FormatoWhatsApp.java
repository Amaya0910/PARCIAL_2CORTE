package GRUPO.Reglas.Formato;

import GRUPO.Modelado.Mensaje;


public class FormatoWhatsApp implements FormatoMensaje {
    @Override
    public void Formato(Mensaje mensaje) {
        System.out.println("================ CHAT =====================");
        System.out.println("Telefono: " + mensaje.getRemitente());
        System.out.println(mensaje.getDescripcion());
        System.out.println("=====================================");
    }
}
