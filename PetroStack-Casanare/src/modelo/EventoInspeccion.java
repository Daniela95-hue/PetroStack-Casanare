package modelo;

import java.time.LocalDateTime;

public class EventoInspeccion {

    private int id;
    private String codigo;
    private String municipio;
    private TipoEvento tipo;
    private String descripcion;
    private LocalDateTime fecha;

    public EventoInspeccion(int id, String codigo, String municipio,
                           TipoEvento tipo, String descripcion,
                           LocalDateTime fecha) {
        this.id = id;
        this.codigo = codigo;
        this.municipio = municipio;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Pozo: " + codigo +
                " | Municipio: " + municipio +
                " | Tipo: " + tipo +
                " | Desc: " + descripcion +
                " | Fecha: " + fecha;
    }
}