package org.example.modelos;

public class Vendedor {
    private Integer id;
    private String nombre;
    private String telefono;
    private String correo;
    private  Double salarioMensual;
    private  Integer numeroVentasAlMes;

    public Vendedor() {
    }

    public Vendedor(Integer id, String correo, String telefono, String correo1, Double salarioMensual, Integer numeroVentasAlMes) {
        this.id = id;
        this.nombre = correo;
        this.telefono = telefono;
        this.correo = correo1;
        this.salarioMensual = salarioMensual;
        this.numeroVentasAlMes = numeroVentasAlMes;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(Double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public Integer getNumeroVentasAlMes() {
        return numeroVentasAlMes;
    }

    public void setNumeroVentasAlMes(Integer numeroVentasAlMes) {
        this.numeroVentasAlMes = numeroVentasAlMes;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
