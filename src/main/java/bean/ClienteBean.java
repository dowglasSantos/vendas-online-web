package bean;

import exception.*;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import model.Cliente;
import service.ClienteService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ClienteBean implements Serializable {

    @Inject
    private transient ClienteService clienteService;

    private Cliente cliente;
    private List<Cliente> clientes;
    private Integer idBusca;
    private Cliente clienteSelecionado;

    @PostConstruct
    public void init() {
        try {
            clientes = clienteService.buscarTodos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void salvar() {
        try {
            clienteService.salvar(cliente);
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage("Cliente salvo!"));
            cliente = new Cliente(); // limpa formulário
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage("Erro ao salvar"));
        }
    }

    public void atualizar() {
        try {
            clienteService.atualizar(clienteSelecionado);
            clientes = clienteService.buscarTodos(); // atualiza tabela
            clienteSelecionado = null; // esconde form
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void excluir(Cliente cliente) {
        try {
            clienteService.excluir(cliente.getId());
            clientes = clienteService.buscarTodos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buscarPorId() throws BuscarPorIdException {
        cliente = clienteService.buscarPorId(idBusca);
    }

    public void buscarTodos() throws BuscarTodosEsception {
        clientes = clienteService.buscarTodos();
    }

    public void selecionarParaEditar(Cliente clienteSelecionado) {
        this.clienteSelecionado = clienteSelecionado;
    }

    // Getters and Setters

    public ClienteService getClienteService() {
        return clienteService;
    }

    public void setClienteService(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public Integer getIdBusca() {
        return idBusca;
    }

    public void setIdBusca(Integer idBusca) {
        this.idBusca = idBusca;
    }

    public Cliente getClienteSelecionado() {
        return clienteSelecionado;
    }

    public void setClienteSelecionado(Cliente clienteSelecionado) {
        this.clienteSelecionado = clienteSelecionado;
    }
}
