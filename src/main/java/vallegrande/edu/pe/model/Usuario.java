package vallegrande.edu.pe.model;

public class Usuario {

    private int    id;
    private String nombre;
    private String correo;
    private String telefono;
    private String asunto;

    public Usuario(int id, String nombre, String correo, String telefono, String asunto) {
        this.id       = id;
        this.nombre   = nombre;
        this.correo   = correo;
        this.telefono = telefono;
        this.asunto   = asunto;
    }

    public int    getId()       { return id; }
    public String getNombre()   { return nombre; }
    public String getCorreo()   { return correo; }
    public String getTelefono() { return telefono; }
    public String getAsunto()   { return asunto; }

    public void setNombre(String nombre)     { this.nombre   = nombre; }
    public void setCorreo(String correo)     { this.correo   = correo; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setAsunto(String asunto)     { this.asunto   = asunto; }
}