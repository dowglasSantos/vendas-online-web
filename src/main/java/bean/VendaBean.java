package bean;

import dao.ClienteDAO;
import exception.BuscarTodosEsception;
import exception.SalvarException;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import model.Cliente;
import model.Produto;
import model.Venda;
import service.VendaService;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Named
@ViewScoped
public class VendaBean implements Serializable {
    @Inject
    private transient VendaService vendaService;

    private Venda venda = new Venda();
    private Cliente cliente = new Cliente();
    private List<Venda> vendas;
    private Integer idProduto;
    private Integer valorVendido;
    private LocalDateTime dataVenda;

    @PostConstruct
    public void init() throws BuscarTodosEsception {
        try{
            this.vendas = vendaService.buscarTodos();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void salvar() {
        try {

            ClienteDAO clienteDAO = new ClienteDAO();

            clienteDAO.salvar(cliente);

            System.out.println("ID CLIENTE: " + cliente.getId());

            Venda novaVenda = new Venda();

            novaVenda.setClienteId(cliente.getId());
            novaVenda.setProdutoId(idProduto);
            novaVenda.setValorVendido(valorVendido);
            novaVenda.setDataVenda(LocalDateTime.now());

            vendaService.salvar(novaVenda);

            vendas = vendaService.buscarTodos();
            venda = new Venda();
            cliente = new Cliente();
            idProduto = null;
            valorVendido = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buscarTodos() {
        try{
           vendas = vendaService.buscarTodos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Integer getValorVendido() {
        return valorVendido;
    }

    public void setValorVendido(Integer valorVendido) {
        this.valorVendido = valorVendido;
    }

    public Integer getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Integer idProduto) {
        this.idProduto = idProduto;
    }

    public List<Venda> getVendas() {
        return vendas;
    }

    public void setVendas(List<Venda> vendas) {
        this.vendas = vendas;
    }
}
