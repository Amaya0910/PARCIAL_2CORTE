package GRUPO.Reglas.Canales;

import GRUPO.Reglas.Formato.FormatoEmail;
import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Validar.ValidarEmail;

public class Email implements Notificacion {


    private final ValidarEmail validador = new ValidarEmail();
    private final FormatoEmail formato = new FormatoEmail();

    @Override
    public void enviar(Mensaje mensaje) {
        validador.Validar(mensaje);
        formato.Formato(mensaje);
        System.out.println("Correo enviado con éxito a "+ mensaje.getDestinatario());
    }
}
