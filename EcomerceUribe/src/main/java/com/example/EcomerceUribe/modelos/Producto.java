package com.example.EcomerceUribe.modelos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
 WBERESCOBAR
import jakarta.persistence.criteria.CriteriaBuilder;
@Entity
@Table(name = "producto")


@Entity
@Table(name="productos")
 main
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    //String nombre
    //String fotografia
    //String descripcion
    //ENUM categoria(Camiseta, Pantalon, vestido, Interior, Zapato, Chaqueta,Polo,Bermuda, Accesorio)
    //Integer precioUnitario
    //String marca
    //boolean aplicaDescuento
    @ManyToOne
    @JoinColumn(name = "fk_pedido", referencedColumnName = "id")
    @JsonBackReference(value = "relacionpedidoproducto")
    private Pedido pedido;

    public Producto() {
    }

    public Producto(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

WBERESCOBAR
    @ManyToOne
    @JoinColumn(name = "fk_pedido", referencedColumnName = "id")
    @JsonBackReference(value = "relacionpedidoproducto")
    private Pedido pedido;

    public Producto() {
    }

    public Producto(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

 main
    public void setId(Integer id) {
        this.id = id;
    }
}
