package com.sena.downloadmedia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "clientes_finales")
public class ClienteFinal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String codigo;

    @Column(nullable = false)
    private String nombre;

    private String apellido;
    private String direccion;
    private String telefono;
    private String correo;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    // Muchos ClientesFinales pertenecen a un ClienteDirecto
    @ManyToOne
    @JoinColumn(name = "clienteDirecto_id", nullable = false)
    private ClienteDirecto clienteDirecto;

    // Un ClienteFinal puede obtener muchos Archivos (N:M)
    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name = "archivo_cliente_final",
        joinColumns        = @JoinColumn(name = "clienteFinal_id"),
        inverseJoinColumns = @JoinColumn(name = "archivo_id")
    )
    private List<Archivo> archivos;

    // ── Constructores ──────────────────────────────────────────────
    public ClienteFinal() {}

    public ClienteFinal(String codigo, String nombre, String apellido, String direccion,
                        String telefono, String correo, String username, String password,
                        ClienteDirecto clienteDirecto) {
        this.codigo          = codigo;
        this.nombre          = nombre;
        this.apellido        = apellido;
        this.direccion       = direccion;
        this.telefono        = telefono;
        this.correo          = correo;
        this.username        = username;
        this.password        = password;
        this.clienteDirecto  = clienteDirecto;
    }

    // ── Getters y Setters ──────────────────────────────────────────
    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }

    public String getCodigo()                    { return codigo; }
    public void setCodigo(String v)              { this.codigo = v; }

    public String getNombre()                    { return nombre; }
    public void setNombre(String v)              { this.nombre = v; }

    public String getApellido()                  { return apellido; }
    public void setApellido(String v)            { this.apellido = v; }

    public String getDireccion()                 { return direccion; }
    public void setDireccion(String v)           { this.direccion = v; }

    public String getTelefono()                  { return telefono; }
    public void setTelefono(String v)            { this.telefono = v; }

    public String getCorreo()                    { return correo; }
    public void setCorreo(String v)              { this.correo = v; }

    public String getUsername()                  { return username; }
    public void setUsername(String v)            { this.username = v; }

    public String getPassword()                  { return password; }
    public void setPassword(String v)            { this.password = v; }

    public ClienteDirecto getClienteDirecto()           { return clienteDirecto; }
    public void setClienteDirecto(ClienteDirecto v)     { this.clienteDirecto = v; }

    public List<Archivo> getArchivos()           { return archivos; }
    public void setArchivos(List<Archivo> v)     { this.archivos = v; }
}
