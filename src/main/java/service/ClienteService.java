package service;

import dao.ClienteDAO;
import exception.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import model.Cliente;

import java.util.List;

@ApplicationScoped
public class ClienteService {

    @Inject
    private ClienteDAO clienteDAO;

    public void salvar(Cliente cliente) throws SalvarException {
        if (cliente == null) {
            throw new SalvarException("Dados do cliente não foram encontrados!!");
        }
        clienteDAO.salvar(cliente);
    }

    public void atualizar(Cliente cliente) throws AtualizarException {
        if (cliente == null) {
            throw new AtualizarException("Erro ao atualizar os dados do cliente!!");
        }

        clienteDAO.atualizar(cliente);
    }

    public void excluir(Integer id) throws ExcluirException {
        if (id == null) {
            throw new ExcluirException("Erro ao excluir o cliente!!");
        }

        clienteDAO.excluir(id);
    }

    public Cliente buscarPorId(Integer id) throws BuscarPorIdException {
        if (id == null) {
            throw new BuscarPorIdException("Erro ao buscar o cliente!!");
        }

        return clienteDAO.buscarPorId(id);
    }

    public List<Cliente> buscarTodos() throws BuscarTodosEsception {
        List<Cliente> clientes = clienteDAO.buscarTodos();
        if(clientes == null) {
            throw new BuscarTodosEsception("Nenhum cliente encontrado!");
        }

        return clienteDAO.buscarTodos();
    }
}
