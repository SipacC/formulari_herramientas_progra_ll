package Modelo;

import java.sql.Timestamp;

public class Vehiculo {
    private int idVehiculo;
    private String linea;
    private String marca;
    private String modelo;
    private String serie;
    private String propietario;
    private Timestamp fechaCreacion;

    public Vehiculo() {}

    public Vehiculo(int idVehiculo, String linea, String marca, String modelo, String serie, String propietario, Timestamp fechaCreacion) {
        this.idVehiculo = idVehiculo;
        this.linea = linea;
        this.marca = marca;
        this.modelo = modelo;
        this.serie = serie;
        this.propietario = propietario;
        this.fechaCreacion = fechaCreacion;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getPropietario() {
        return propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
