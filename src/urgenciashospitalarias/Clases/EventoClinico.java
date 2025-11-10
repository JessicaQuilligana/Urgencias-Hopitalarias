
package urgenciashospitalarias.Clases;

import java.time.LocalDateTime;

public class EventoClinico {
    private String descripcion;
    private String fechaHora;

    public EventoClinico(String descripcion) {
        this.descripcion = descripcion;
        this.fechaHora = "";
    }

    @Override
    public String toString() {
        return fechaHora + ": " + descripcion;
    }
}
