package GRUPO.Modelado;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class Mensaje {
    private String remitente;
    private String descripcion;
    private String destinatario;

    public Mensaje(String remitente, String descripcion, String destinatario) {
        if (remitente.isEmpty() || destinatario.isEmpty()) {
            throw new IllegalArgumentException("EL REMITENTE O DESTINATARIO NO PUEDE ESTAR VACÍO");
        }else {
            this.remitente = remitente;
            this.descripcion = descripcion;
            this.destinatario = destinatario;
        }
    }

}
