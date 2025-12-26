package br.com.sipriano.dao;

import br.com.sipriano.model.Cliente;
import br.com.sipriano.util.JPAUtil;
import javax.persistence.EntityManager;

import java.util.List;

public class ClienteDAO {

    public void salvar(Cliente cliente) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(cliente);
        em.getTransaction().commit();
        em.close();
    }

    public List<Cliente> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Cliente> lista = em
                .createQuery("select c from Cliente c", Cliente.class)
                .getResultList();
        em.close();
        return lista;
    }
}