
package com.gamemanager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class JogoDAO {

    // Buscar ou cadastrar categoria
    private int obterCategoria(Connection conexao,
            Categoria categoria) throws SQLException {

        String consulta = 
                "SELECT id FROM categorias WHERE nome = ?";

        try (PreparedStatement stmt =
                conexao.prepareStatement(consulta)) {

            stmt.setString(1, categoria.getNome());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        String sql = "INSERT INTO categorias "
                + "(nome, descricao) VALUES (?, ?)";

        try (PreparedStatement stmt =
                conexao.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, categoria.getNome());
            stmt.setString(2, categoria.getDescricao());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Erro ao cadastrar categoria.");
    }

    // Buscar ou cadastrar plataforma
    private int obterPlataforma(Connection conexao,
            Plataforma plataforma) throws SQLException {

        String consulta = "SELECT id FROM plataformas "
                + "WHERE nome = ? AND fabricante = ?";

        try (PreparedStatement stmt =
                conexao.prepareStatement(consulta)) {

            stmt.setString(1, plataforma.getNome());
            stmt.setString(2, plataforma.getFabricante());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        String sql = "INSERT INTO plataformas "
                + "(nome, fabricante) VALUES (?, ?)";

        try (PreparedStatement stmt =
                conexao.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, plataforma.getNome());
            stmt.setString(2, plataforma.getFabricante());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Erro ao cadastrar plataforma.");
    }

    // Cadastrar jogo
    public void cadastrarJogo(Jogo jogo) {

        String sql = "INSERT INTO jogos "
                + "(titulo, preco, categoria_id, "
                + "plataforma_id, descricao) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar()) {

            conexao.setAutoCommit(false);

            try {

                int categoriaId = obterCategoria(
                        conexao, jogo.getCategoria());

                int plataformaId = obterPlataforma(
                        conexao, jogo.getPlataforma());

                try (PreparedStatement stmt =
                        conexao.prepareStatement(sql)) {

                    stmt.setString(1, jogo.getTitulo());
                    stmt.setDouble(2, jogo.getPreco());
                    stmt.setInt(3, categoriaId);
                    stmt.setInt(4, plataformaId);
                    stmt.setString(5, jogo.getDescricao());

                    stmt.executeUpdate();
                }

                conexao.commit();

            } catch (SQLException erro) {

                conexao.rollback();
                throw erro;
            }

        } catch (SQLException erro) {

            throw new RuntimeException(
                    "Erro ao cadastrar jogo: "
                    + erro.getMessage(), erro);
        }
    }

    // Listar jogos
    public ArrayList<Jogo> listarJogos() {

        ArrayList<Jogo> jogos = new ArrayList<>();

        String sql = """
            SELECT j.id, j.titulo, j.preco,
                   j.descricao AS jogo_descricao,
                   c.id AS categoria_id,
                   c.nome AS categoria_nome,
                   c.descricao AS categoria_descricao,
                   p.id AS plataforma_id,
                   p.nome AS plataforma_nome,
                   p.fabricante
            FROM jogos j
            INNER JOIN categorias c
                ON j.categoria_id = c.id
            INNER JOIN plataformas p
                ON j.plataforma_id = p.id
            ORDER BY j.id
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt =
                     conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Categoria categoria = new Categoria(
                        rs.getInt("categoria_id"),
                        rs.getString("categoria_nome"),
                        rs.getString("categoria_descricao")
                );

                Plataforma plataforma = new Plataforma(
                        rs.getInt("plataforma_id"),
                        rs.getString("plataforma_nome"),
                        rs.getString("fabricante")
                );

                Jogo jogo = new Jogo(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getDouble("preco"),
                        categoria,
                        plataforma,
                        rs.getString("jogo_descricao")
                );

                jogos.add(jogo);
            }

        } catch (SQLException erro) {

            throw new RuntimeException(
                    "Erro ao listar jogos: "
                    + erro.getMessage(), erro);
        }

        return jogos;
    }
}
