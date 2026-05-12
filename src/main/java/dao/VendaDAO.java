package dao;

import dao.generic.GenericDAO;
import exception.SalvarException;
import jakarta.persistence.EntityManager;
import model.Cliente;
import model.Produto;
import model.Venda;
import server.PostgresSQL;

public class VendaDAO extends GenericDAO<Venda> {
    public VendaDAO() {
        super(Venda.class);
    }

    public void salvar(Cliente cliente, Produto produto) throws SalvarException {
        try{
            EntityManager entityManager = new PostgresSQL().getEntityManager();

            Venda venda = new Venda();
            venda.setClienteId(cliente.getId());
            venda.setProdutoId(produto.getId());
            venda.setValorVendido(produto.getPreco());

            entityManager.getTransaction().begin();
            entityManager.persist(venda);
            entityManager.getTransaction().commit();

            super.salvar(venda);
        } catch (Exception e) {
            throw new SalvarException("Erro ao salvar Venda");
        }
    }

    @Override
    public Cliente buscarPorEmail(String email) {
        return null;
    }
}
