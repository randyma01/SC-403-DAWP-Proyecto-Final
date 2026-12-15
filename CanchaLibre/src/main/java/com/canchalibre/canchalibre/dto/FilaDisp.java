package com.canchalibre.canchalibre.dto;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FilaDisp {

    private static final DateTimeFormatter HORA = DateTimeFormatter.ofPattern("HH:mm");

    private final LocalTime horaInicio;
    private final LocalTime horaFin;
    private final List<CeldaDisp> celdas;

    // ---- generado: constructor y getters ----
    public FilaDisp(LocalTime horaInicio, LocalTime horaFin, List<CeldaDisp> celdas) {
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.celdas = celdas;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public String getHoraTexto() {
        return horaInicio == null ? "" : horaInicio.format(HORA);
    }

    public String getRangoTexto() {
        String fin = horaFin == null ? "" : horaFin.format(HORA);
        return getHoraTexto() + " - " + fin;
    }

    public List<CeldaDisp> getCeldas() {
        return celdas;
    }

}
