package GRUPO.Reglas.Canales;

import GRUPO.Reglas.Formato.FormatoEmail;
import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Formato.FormatoMensaje;
import GRUPO.Reglas.Formato.FormatoSMS;
import GRUPO.Reglas.Validar.ValidarEmail;
import GRUPO.Reglas.Validar.ValidarMensaje;
import GRUPO.Reglas.Validar.ValidarSMS;


public class SMS implements Notificacion {

    private final ValidarMensaje validador = new ValidarSMS();
    private final FormatoMensaje formato = new FormatoSMS();

    @Override
    public void enviar(Mensaje mensaje) {
        validador.Validar(mensaje);
        formato.Formato(mensaje);
        System.out.println("Mensaje enviado con éxito a "+ mensaje.getDestinatario());

    }
}
