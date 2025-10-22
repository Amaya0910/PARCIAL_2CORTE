package GRUPO.Reglas.Validar;

import GRUPO.Modelado.Mensaje;

public class ValidarSMS implements ValidarMensaje{

    @Override
    public void Validar(Mensaje mensaje) {
        if (mensaje.getDestinatario() == null || mensaje.getDestinatario().length() >= 10) {
            throw new IllegalArgumentException("El número de teléfono del SMS no es válido");
        }

        if (mensaje.getDescripcion().length() > 160) {
            throw new IllegalArgumentException("El mensaje de SMS no puede superar los 160 caracteres");
        }
    }

}
