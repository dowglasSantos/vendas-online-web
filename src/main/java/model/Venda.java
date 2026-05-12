package model;

import jakarta.persistence.*;
import model.persistence.Persistence;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_venda")
public class Venda extends Persistence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "cliente_id")
    private Integer clienteId;

    @Column(name = "produto_id")
    private Integer produtoId;

    @Column(name = "valor_vendido")
    private Integer valorVendido;

    @Column(name = "data_venda")
    private LocalDateTime dataVenda;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getClienteId() {
        return clienteId;
    }

    public void setClienteId(Integer clienteId) {
        this.clienteId = clienteId;
    }

    public LocalDateTime getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        this.dataVenda = dataVenda;
    }

    public Integer getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Integer produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getValorVendido() {
        return valorVendido;
    }

    public void setValorVendido(Integer valorVendido) {
        this.valorVendido = valorVendido;
    }

    @Override
    public Integer getEntityId() {
        return this.id;
    }

    @Override
    public Class getClazz() {
        return Venda.class;
    }
}
