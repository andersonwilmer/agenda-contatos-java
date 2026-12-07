package dao;

import connection.ConnectionFactory;
import model.Contato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {
    public void adicionar(Contato contato) throws SQLException {
        String sql = "insert into contato (nome, fone) values (?, ?)";
        ConnectionFactory fabrica = new ConnectionFactory();
        try (Connection con = fabrica.conectar();
             PreparedStatement comando = con.prepareStatement(sql)
        ) {
            comando.setString(1, contato.getNome());
            comando.setString(2, contato.getFone());

            comando.executeUpdate();
        }
    }

    public List<Contato> listarTodos() throws SQLException {
        String sql = "select idContato, nome, fone from contato order by nome";

        List<Contato> contatos = new ArrayList<>();

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {
                Contato contato = new Contato();
                contato.setIdContato(resultado.getInt("idContato"));
                contato.setNome(resultado.getString("nome"));
                contato.setFone(resultado.getString("fone"));

                contatos.add(contato);
            }
        }
        return contatos;
    }

    public Contato buscarPorNome(String nome) throws SQLException {
        String sql = "select idContato, nome, fone from contato where nome like ? order by (nome = ?) desc, idContato limit 1";

        try (Connection con = new ConnectionFactory().conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, "%" + nome + "%");
            comando.setString(2, nome);

            try (ResultSet resultado = comando.executeQuery()) {
                if (resultado.next()) {
                    Contato contato = new Contato();
                    contato.setIdContato(resultado.getInt("idContato"));
                    contato.setNome(resultado.getString("nome"));
                    contato.setFone(resultado.getString("fone"));
                    return contato;
                }
            }
        }
        return null;
    }

    public boolean editar(Contato contato) throws SQLException {
        String sql = "update contato set nome = ?, fone = ? where idContato = ?";
        ConnectionFactory fabrica = new ConnectionFactory();

        try (Connection con = fabrica.conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setString(1, contato.getNome());
            comando.setString(2, contato.getFone());
            comando.setInt(3, contato.getIdContato());

            return comando.executeUpdate() > 0;
        }
    }

    public boolean excluir(int idContato) throws SQLException {
        String sql = "delete from contato where idContato = ?";

        ConnectionFactory fabrica = new ConnectionFactory();

        try (Connection con = fabrica.conectar();
             PreparedStatement comando = con.prepareStatement(sql)) {

            comando.setInt(1, idContato);

            return comando.executeUpdate() > 0;
        }
    }
}
