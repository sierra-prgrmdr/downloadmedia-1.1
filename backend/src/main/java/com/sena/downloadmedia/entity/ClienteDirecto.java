package com.sena.downloadmedia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "clientes_directos")
public class ClienteDirecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String identificacion;

    @Column(nullable = false)
    private String nombre;

    private String telefono;

    @Column(nullable = false)
    private String correo;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    // Un ClienteDirecto tiene muchos ClientesFinales
    @JsonIgnore
    @OneToMany(mappedBy = "clienteDirecto", cascade = CascadeType.ALL)
    private List<ClienteFinal> clientesFinales;

    // Un ClienteDirecto genera muchos Archivos
    @JsonIgnore
    @OneToMany(mappedBy = "clienteDirecto", cascade = CascadeType.ALL)
    private List<Archivo> archivos;

    // ── Constructores ──────────────────────────────────────────────
    public ClienteDirecto() {}

    public ClienteDirecto(String identificacion, String nombre, String telefono,
                          String correo, String username, String password) {
        this.identificacion = identificacion;
        this.nombre         = nombre;
        this.telefono       = telefono;
        this.correo         = correo;
        this.username       = username;
        this.password       = password;
    }

    // ── Getters y Setters ──────────────────────────────────────────
    public Long getId()                          { return id; }
    public void setId(Long id)                   { this.id = id; }

    public String getIdentificacion()            { return identificacion; }
    public void setIdentificacion(String v)      { this.identificacion = v; }

    public String getNombre()                    { return nombre; }
    public void setNombre(String v)              { this.nombre = v; }

    public String getTelefono()                  { return telefono; }
    public void setTelefono(String v)            { this.telefono = v; }

    public String getCorreo()                    { return correo; }
    public void setCorreo(String v)              { this.correo = v; }

    public String getUsername()                  { return username; }
    public void setUsername(String v)            { this.username = v; }

    public String getPassword()                  { return password; }
    public void setPassword(String v)            { this.password = v; }

    public List<ClienteFinal> getClientesFinales()         { return clientesFinales; }
    public void setClientesFinales(List<ClienteFinal> v)   { this.clientesFinales = v; }

    public List<Archivo> getArchivos()           { return archivos; }
    public void setArchivos(List<Archivo> v)     { this.archivos = v; }
}
