package com.sena.downloadmedia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "archivos")
public class Archivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    // foto / video
    @Column(nullable = false)
    private String tipo;

    // HD / 4K / UHD
    private String calidad;

    private LocalDate fecha;

    // URL o ruta del archivo en el servidor
    private String url;

    // Muchos Archivos son generados por un ClienteDirecto
    @ManyToOne
    @JoinColumn(name = "clienteDirecto_id", nullable = false)
    private ClienteDirecto clienteDirecto;

    // Muchos Archivos pueden ser obtenidos por muchos ClientesFinales (N:M)
    @JsonIgnore
    @ManyToMany(mappedBy = "archivos")
    private List<ClienteFinal> clientesFinales;

    // ── Constructores ──────────────────────────────────────────────
    public Archivo() {}

    public Archivo(String nombre, String tipo, String calidad,
                   LocalDate fecha, String url, ClienteDirecto clienteDirecto) {
        this.nombre          = nombre;
        this.tipo            = tipo;
        this.calidad         = calidad;
        this.fecha           = fecha;
        this.url             = url;
        this.clienteDirecto  = clienteDirecto;
    }

    // ── Getters y Setters ──────────────────────────────────────────
    public Long getId()                              { return id; }
    public void setId(Long id)                       { this.id = id; }

    public String getNombre()                        { return nombre; }
    public void setNombre(String v)                  { this.nombre = v; }

    public String getTipo()                          { return tipo; }
    public void setTipo(String v)                    { this.tipo = v; }

    public String getCalidad()                       { return calidad; }
    public void setCalidad(String v)                 { this.calidad = v; }

    public LocalDate getFecha()                      { return fecha; }
    public void setFecha(LocalDate v)                { this.fecha = v; }

    public String getUrl()                           { return url; }
    public void setUrl(String v)                     { this.url = v; }

    public ClienteDirecto getClienteDirecto()        { return clienteDirecto; }
    public void setClienteDirecto(ClienteDirecto v)  { this.clienteDirecto = v; }

    public List<ClienteFinal> getClientesFinales()         { return clientesFinales; }
    public void setClientesFinales(List<ClienteFinal> v)   { this.clientesFinales = v; }
}
