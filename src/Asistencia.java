import java.time.LocalDateTime;

public class Asistencia {
    private int id;
    private String nombres;
    private String apellidos;
    private LocalDateTime ingreso;
    private LocalDateTime egreso;
    private String estado;

    public Asistencia(int id, String nombres, String apellidos, LocalDateTime ingreso, LocalDateTime egreso, String estado) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.ingreso = ingreso;
        this.egreso = egreso;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDateTime getIngreso() {
        return ingreso;
    }

    public void setIngreso(LocalDateTime ingreso) {
        this.ingreso = ingreso;
    }

    public LocalDateTime getEgreso() {
        return egreso;
    }

    public void setEgreso(LocalDateTime egreso) {
        this.egreso = egreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
