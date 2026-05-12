import dao.ClienteDAO;
import exception.*;
import model.Cliente;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class TestCliente {
    @Test
    public void salvar() throws SalvarException, BuscarPorIdException, ClearDataBase {
        Cliente cliente = new Cliente("teste", "teste@test");

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente);

        Cliente result = clienteDAO.buscarPorId(cliente.getId());

        Assert.assertNotNull(result);

        //clienteDAO.clearDataBase();
    }

    @Test
    public void atualizar() throws SalvarException, BuscarPorIdException, AtualizarException, ClearDataBase {
        Cliente cliente = new Cliente("atualizar cliente", "atualizarcliente@test");

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente);

        Cliente result = clienteDAO.buscarPorId(cliente.getId());

        Assert.assertNotNull(result);

        Cliente atualizacao = new Cliente("cliente atualizado", "clienteatualizado@test");
        atualizacao.setId(cliente.getId());

        clienteDAO.atualizar(atualizacao);

        Cliente resultadodaatualizacao = clienteDAO.buscarPorId(atualizacao.getId());

        Assert.assertEquals(resultadodaatualizacao.getNome(), atualizacao.getNome());
        Assert.assertEquals(resultadodaatualizacao.getEmail(), atualizacao.getEmail());


        clienteDAO.clearDataBase();
    }

    @Test
    public void exluir() throws ExcluirException, SalvarException, BuscarPorIdException, ClearDataBase {
        Cliente cliente = new Cliente("excluir cliente", "exluircliente@test");

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente);

        Cliente resultsave = clienteDAO.buscarPorId(cliente.getId());

        Assert.assertNotNull(resultsave);

        clienteDAO.excluir(cliente.getId());

        Cliente chekingdatabase = clienteDAO.buscarPorId(cliente.getId());

        Assert.assertNull(chekingdatabase);

        clienteDAO.clearDataBase();
    }

    @Test
    public void buscarPorId() throws SalvarException, BuscarPorIdException, ClearDataBase {
        Cliente cliente = new Cliente("buscarPorId", "buscarPorId@test");

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente);

        Cliente resultsave = clienteDAO.buscarPorId(cliente.getId());

        Assert.assertNotNull(resultsave);

        clienteDAO.clearDataBase();
    }

    @Test
    public void buscarTodos() throws SalvarException, BuscarTodosEsception, ClearDataBase {
        Cliente cliente = new Cliente("buscarTodos", "buscarTodos@test");
        Cliente cliente1 = new Cliente("buscarTodos", "buscarTodos1@test");
        Cliente cliente2 = new Cliente("buscarTodos", "buscarTodos2@test");

        ClienteDAO clienteDAO = new ClienteDAO();
        clienteDAO.salvar(cliente);
        clienteDAO.salvar(cliente1);
        clienteDAO.salvar(cliente2);

        List<Cliente> listaDeClientes = clienteDAO.buscarTodos();

        Assert.assertNotNull(listaDeClientes);

        clienteDAO.clearDataBase();
    }
}
