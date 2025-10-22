package GRUPO.Reglas.Validar;

import GRUPO.Modelado.Mensaje;

public class ValidarEmail implements ValidarMensaje{

    @Override
    public void Validar(Mensaje mensaje) {
        if (mensaje.getDestinatario() == null || !mensaje.getDestinatario().contains("@")) {
            throw new IllegalArgumentException("El correo del destinatario no es válido");
        }
        if (mensaje.getRemitente() == null || !mensaje.getRemitente().contains("@")) {
            throw new IllegalArgumentException("El correo del remitente no es válido");
        }
        if (mensaje.getDescripcion().isEmpty() || mensaje.getDescripcion() == null) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }
    }
}
