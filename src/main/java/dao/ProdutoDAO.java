package dao;

import dao.generic.GenericDAO;
import model.Cliente;
import model.Produto;

public class ProdutoDAO extends GenericDAO<Produto> {
    public ProdutoDAO() {
        super(Produto.class);
    }

    @Override
    public Cliente buscarPorEmail(String email) {
        return null;
    }
}
