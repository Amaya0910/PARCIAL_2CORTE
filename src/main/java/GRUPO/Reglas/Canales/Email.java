package GRUPO.Reglas.Canales;

import GRUPO.Reglas.Formato.FormatoEmail;
import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Formato.FormatoMensaje;
import GRUPO.Reglas.Validar.ValidarEmail;
import GRUPO.Reglas.Validar.ValidarMensaje;

public class Email implements Notificacion {


    private final ValidarMensaje validador = new ValidarEmail();
    private final FormatoMensaje formato = new FormatoEmail();

    @Override
    public void enviar(Mensaje mensaje) {
        validador.Validar(mensaje);
        formato.Formato(mensaje);
        System.out.println("Correo enviado con éxito a "+ mensaje.getDestinatario());
    }
}
