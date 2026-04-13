public class Clientes {

    private String Nombre;
    private int ID;
    private String Tiposervicio;
    private String Hora;
    private boolean Estado;

    public Clientes() {
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getTiposervicio() {
        return Tiposervicio;
    }

    public void setTiposervicio(String Tiposervicio) {
        this.Tiposervicio = Tiposervicio;
    }

    public String getHora() {
        return Hora;
    }

    public void setHora(String Hora) {
        this.Hora = Hora;
    }    

    public boolean isEstado() {
        return Estado;
    }

    public void setEstado(boolean Estado) {
        this.Estado = Estado;
    }

}
