package service;

import dao.VendaDAO;
import exception.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import model.Venda;

import java.util.List;

@ApplicationScoped
public class VendaService {
    @Inject
    private VendaDAO vendaDAO;

    public void salvar(Venda venda) throws SalvarException {
        if(venda == null) {
            throw new SalvarException("Erro ao salvar a venda!");
        }

        vendaDAO.salvar(venda);
    }

    public void atualizar(Venda venda) throws AtualizarException {
        if(venda == null) {
            throw new AtualizarException("Erro ao atualizar a venda!");
        }
        vendaDAO.atualizar(venda);
    }

    public void excluir(Integer id) throws ExcluirException {
        if(id == null) {
            throw new ExcluirException("Erro ao excluir a venda!");
        }

        vendaDAO.excluir(id);
    }

    public void buscarPorId(Integer id) throws BuscarPorIdException {
        if(id == null) {
            throw new BuscarPorIdException("Erro ao buscar a venda!");
        }

        vendaDAO.buscarPorId(id);
    }

    public List<Venda> buscarTodos() throws BuscarTodosEsception {
        List<Venda> vendas = vendaDAO.buscarTodos();
        return vendas;
    }
}
