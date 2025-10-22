package GRUPO.Reglas.Canales;

import GRUPO.Reglas.Formato.FormatoEmail;
import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Formato.FormatoMensaje;
import GRUPO.Reglas.Formato.FormatoWhatsApp;
import GRUPO.Reglas.Validar.ValidarEmail;
import GRUPO.Reglas.Validar.ValidarMensaje;
import GRUPO.Reglas.Validar.ValidarWhatsApp;

public class WhatsApp implements Notificacion{


    private final ValidarMensaje validador = new ValidarWhatsApp();
    private final FormatoMensaje formato = new FormatoWhatsApp();

    @Override
    public void enviar(Mensaje mensaje) {
        validador.Validar(mensaje);
        formato.Formato(mensaje);
        System.out.println("Mensaje enviado con éxito a "+ mensaje.getDestinatario());
    }
}
