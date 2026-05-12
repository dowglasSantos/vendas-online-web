package bean;

import exception.*;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import model.Produto;
import service.ProdutoService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ProdutoBean implements Serializable {
    @Inject
    private transient ProdutoService produtoService;

    private Produto produto = new Produto();
    private Produto produtoSelecionado;
    private List<Produto> produtos;
    private Integer idBuscar;

    @PostConstruct
    public void init(){
        try{
            this.produtos = produtoService.buscarTodos();
        } catch (Exception e) {
            e.printStackTrace();}
    }

    public void salvar() throws SalvarException {
        System.out.println("SALVAR FOI CHAMADO");

        try {
            produtoService.salvarProduto(produto);
            produtos = produtoService.buscarTodos(); // atualiza tabela
            produto = new Produto(); // limpa form
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void atualizar() throws AtualizarException {
        try {
            produtoService.atualizarProduto(produtoSelecionado);
            produtos = produtoService.buscarTodos(); // atualiza tabela
            produtoSelecionado = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deletar(Produto produto) {
        try {
            produtoService.excluir(produto.getId());
            produtos = produtoService.buscarTodos();
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public void buscarPorId(Integer id) throws BuscarPorIdException {
        try {
            produto = produtoService.buscarPorId(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void buscarTodos() throws BuscarTodosEsception {
        try {
            produtos = produtoService.buscarTodos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void selecionarParaEditar(Produto produtoEdit) {
        this.produtoSelecionado = produtoEdit;
    }

    // Getters e Setters

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public ProdutoService getProdutoService() {
        return produtoService;
    }

    public void setProdutoService(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    public Produto getProdutoSelecionado() {
        return produtoSelecionado;
    }

    public void setProdutoSelecionado(Produto produtoSelecionado) {
        this.produtoSelecionado = produtoSelecionado;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

    public Integer getIdBuscar() {
        return idBuscar;
    }

    public void setIdBuscar(Integer idBuscar) {
        this.idBuscar = idBuscar;
    }


}
