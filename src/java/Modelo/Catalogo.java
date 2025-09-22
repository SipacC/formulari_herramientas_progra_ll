package Modelo;

public class Catalogo {
    private int idCatalogo;
    private int codigo;
    private Integer codigoMarca;
    private Integer codigoLinea;
    private String marca;
    private String linea;
    private String modelo;
    private String serie;

    // Getters y Setters
    public int getIdCatalogo() {
        return idCatalogo;
    }
    public void setIdCatalogo(int idCatalogo) {
        this.idCatalogo = idCatalogo;
    }

    public int getCodigo() {
        return codigo;
    }
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Integer getCodigoMarca() {
        return codigoMarca;
    }
    public void setCodigoMarca(Integer codigoMarca) {
        this.codigoMarca = codigoMarca;
    }

    public Integer getCodigoLinea() {
        return codigoLinea;
    }
    public void setCodigoLinea(Integer codigoLinea) {
        this.codigoLinea = codigoLinea;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getLinea() {
        return linea;
    }
    public void setLinea(String linea) {
        this.linea = linea;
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
}
