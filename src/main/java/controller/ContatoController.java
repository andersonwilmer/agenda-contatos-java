package controller;

import dao.ContatoDAO;
import model.Contato;

import java.sql.SQLException;

public class ContatoController {
    private final ContatoDAO contatoDAO = new ContatoDAO();

    private void validarContato(Contato contato) {
        if (contato.getNome() == null || contato.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do contato.");
        }
        if (contato.getFone() == null || !contato.getFone().matches("\\(\\d{2}\\) \\d{5}-\\d{4}")) {
            throw new IllegalArgumentException("Informe o telefone completo.");
        }

        contato.setNome(contato.getNome().trim());
    }

    public void adicionar(Contato contato) throws SQLException {
        validarContato(contato);
        contatoDAO.adicionar(contato);
    }

    public Contato buscarPorNome(String nome) throws SQLException {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome para a busca.");
        }
        return contatoDAO.buscarPorNome(nome.trim());
    }

    public boolean editar(Contato contato) throws SQLException {
        if(contato.getIdContato() <= 0) {
            throw new IllegalArgumentException("Busque um contato antes de editar.");
        }
        validarContato(contato);
        return contatoDAO.editar(contato);
    }

    public boolean excluir(int idContato) throws SQLException {
        if (idContato <= 0) {
            throw new IllegalArgumentException("Busque um contato antes de excluir.");
        }
        return contatoDAO.excluir(idContato);
    }
}
