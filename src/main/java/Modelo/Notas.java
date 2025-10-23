package Modelo;

public class Notas {

    private int id;
    private int usuarioId;
    private String titulo;
    private String contenido;
    private String prioridad;

    public Notas() {
    }

    public Notas(int id, int usuarioId, String titulo, String contenido, String prioridad) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.titulo = titulo;
        this.contenido = contenido;
        this.prioridad = prioridad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
}
