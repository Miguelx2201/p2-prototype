package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FormularioContrato implements Prototipo {
    private String tipoContrato;
    private String empresa;
    private List<String> clausulas;
    private LocalDate fecha;

    public FormularioContrato(String tipoContrato, String empresa, List<String> clausulas) {
        this.tipoContrato = tipoContrato;
        this.empresa = empresa;
        this.clausulas = clausulas;
        this.fecha = LocalDate.now();
    }

    @Override
    public Prototipo clonar() {
        return new FormularioContrato(this.tipoContrato, this.empresa, new ArrayList<>(this.clausulas));
    }

    public String getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(String tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public List<String> getClausulas() {
        return clausulas;
    }

    public void setClausulas(List<String> clausulas) {
        this.clausulas = clausulas;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "FormularioContrato{" +
                "tipoContrato='" + tipoContrato + '\'' +
                ", empresa='" + empresa + '\'' +
                ", clausulas=" + clausulas +
                ", fecha=" + fecha +
                '}';
    }
}
