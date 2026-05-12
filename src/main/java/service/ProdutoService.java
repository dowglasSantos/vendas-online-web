package service;

import dao.ProdutoDAO;
import exception.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import model.Produto;

import java.util.List;

@ApplicationScoped
public class ProdutoService {
    @Inject
    ProdutoDAO produtoDAO;

    public void salvarProduto(Produto produto) throws SalvarException {
        if(produto == null) {
            throw new SalvarException("Não foi possivel salvar o produto");
        }

        produtoDAO.salvar(produto);
    }

    public void atualizarProduto(Produto produto) throws AtualizarException {
        if(produto == null) {
            throw new AtualizarException("Erro ao atualizar o produto");
        }

        produtoDAO.atualizar(produto);
    }

    public void excluir(Integer id) throws ExcluirException {
        if(id == null) {
            throw new ExcluirException("Erro ao excluir o produto");
        }

        produtoDAO.excluir(id);
    }

    public Produto buscarPorId(Integer id) throws BuscarPorIdException {
        if(id == null) {
            throw new BuscarPorIdException("Erro ao buscar o produto");
        }

        return produtoDAO.buscarPorId(id);
    }

    public List<Produto> buscarTodos() throws BuscarTodosEsception {
        List<Produto> produtos = produtoDAO.buscarTodos();
        if(produtos == null) {
            throw new BuscarTodosEsception("Nenhum produto encontrado");
        }

        return produtoDAO.buscarTodos();
    }
}
