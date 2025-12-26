package br.com.sipriano.bean;

import br.com.sipriano.dao.ClienteDAO;
import br.com.sipriano.model.Cliente;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import java.io.Serializable;
import java.util.List;

@ManagedBean(name = "clienteBean")
@ViewScoped
public class ClienteBean implements Serializable {

    private ClienteDAO clienteDAO = new ClienteDAO();
    private Cliente cliente = new Cliente();

    public void salvar() {
        clienteDAO.salvar(cliente);
        cliente = new Cliente();
    }

    public List<Cliente> getClientes() {
        return clienteDAO.listarTodos();
    }

    public Cliente getCliente() {
        return cliente;
    }
}