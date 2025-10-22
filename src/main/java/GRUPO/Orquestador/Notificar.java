package GRUPO.Orquestador;

import GRUPO.Modelado.Mensaje;
import GRUPO.Reglas.Canales.Notificacion;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class Notificar {
    private Notificacion notificacion;

    public void enviar(Mensaje mensaje){
        notificacion.enviar(mensaje);
    }

}
