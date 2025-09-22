package Modelo;

import java.sql.Timestamp;

public class Bitacora {

    private int idBitacora;
    private int idUsuario;
    private String accion;
    private String modulo;
    private Timestamp fechaAccion;

    public Bitacora() {
    }

    public Bitacora(int idBitacora, int idUsuario, String accion, String modulo, Timestamp fechaAccion) {
        this.idBitacora = idBitacora;
        this.idUsuario = idUsuario;
        this.accion = accion;
        this.modulo = modulo;
        this.fechaAccion = fechaAccion;
    }

    public int getIdBitacora() {
        return idBitacora;
    }

    public void setIdBitacora(int idBitacora) {
        this.idBitacora = idBitacora;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public Timestamp getFechaAccion() {
        return fechaAccion;
    }

    public void setFechaAccion(Timestamp fechaAccion) {
        this.fechaAccion = fechaAccion;
    }
}
