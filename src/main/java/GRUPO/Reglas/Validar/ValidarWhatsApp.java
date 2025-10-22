package GRUPO.Reglas.Validar;

import GRUPO.Modelado.Mensaje;

public class ValidarWhatsApp implements ValidarMensaje{

    @Override
    public void Validar(Mensaje mensaje) {
        if (mensaje.getDestinatario() == null || mensaje.getDestinatario().length() >= 10) {
            throw new IllegalArgumentException("El número de teléfono del WhatsApp no es válido");
        }

        if(mensaje.getDescripcion().isEmpty() || mensaje.getDescripcion().equals("")){
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }
    }
}
