/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author Profesor
 */
@Entity
@Table(name = "RESTAURANTE")
@NamedQueries({
    @NamedQuery(name = "Restaurante.findAll", query = "SELECT r FROM Restaurante r"),
    @NamedQuery(name = "Restaurante.findById", query = "SELECT r FROM Restaurante r WHERE r.id = :id"),
    @NamedQuery(name = "Restaurante.findByEstrellas", query = "SELECT r FROM Restaurante r WHERE r.estrellas = :estrellas"),
    @NamedQuery(name = "Restaurante.findByImagen", query = "SELECT r FROM Restaurante r WHERE r.imagen = :imagen"),
    @NamedQuery(name = "Restaurante.findByLink", query = "SELECT r FROM Restaurante r WHERE r.link = :link"),
    @NamedQuery(name = "Restaurante.findByNombre", query = "SELECT r FROM Restaurante r WHERE r.nombre = :nombre"),
    @NamedQuery(name = "Restaurante.findByUbicacion", query = "SELECT r FROM Restaurante r WHERE r.ubicacion = :ubicacion"),
    @NamedQuery(name = "Restaurante.findByPrecio", query = "SELECT r FROM Restaurante r WHERE r.precio = :precio"),
    @NamedQuery(name = "Restaurante.findByTipo", query = "SELECT r FROM Restaurante r WHERE r.tipo = :tipo")})
public class Restaurante implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "ID")
    private Short id;
    @Column(name = "ESTRELLAS")
    private Short estrellas;
    @Column(name = "IMAGEN")
    private String imagen;
    @Column(name = "LINK")
    private String link;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "UBICACION")
    private String ubicacion;
    @Column(name = "PRECIO")
    private String precio;
    @Column(name = "TIPO")
    private String tipo;
    @JoinColumn(name = "PAIS", referencedColumnName = "ID")
    @ManyToOne
    private Pais pais;

    public Restaurante() {
    }

    public Restaurante(Short id) {
        this.id = id;
    }

    public Short getId() {
        return id;
    }

    public void setId(Short id) {
        this.id = id;
    }

    public Short getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(Short estrellas) {
        this.estrellas = estrellas;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Restaurante)) {
            return false;
        }
        Restaurante other = (Restaurante) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Restaurante[ id=" + id + " ]";
    }
    
}
