package br.com.mesttra.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import br.com.mesttra.config.DatabaseConnection;
import br.com.mesttra.model.EditoraModel;

@Repository
public class EditoraDAO {

    private final DatabaseConnection gerenciadorBancoDados;

    public EditoraDAO(DatabaseConnection gerenciadorBancoDados) {
        this.gerenciadorBancoDados = gerenciadorBancoDados;
    }

    // BUSCAR TODOS
    public List<EditoraModel> buscarTodasEditoras() {
        List<EditoraModel> editora = new ArrayList<>();
        String sql = "SELECT * FROM editora";

        try (Connection conexao = gerenciadorBancoDados.obterConexao();
             Statement instrucao = conexao.createStatement();
             ResultSet resultado = instrucao.executeQuery(sql)) {

            while (resultado.next()) {
                EditoraModel aditora = mapearResultSetParaEditoraModel(resultado);
                editora.add(aditora);
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
        }

        return editora;
    }

    // BUSCAR POR NOME
    public EditoraModel buscarPorEditora(String editora) {
        String sql = "SELECT * FROM aluno WHERE editora like ?";
        try (Connection conexao = gerenciadorBancoDados.obterConexao();
            PreparedStatement instrucao = conexao.prepareStatement(sql)){
                
                instrucao.setString(1, "%" + editora + "%");

                try (ResultSet resultado = instrucao.executeQuery()) {
                    if (resultado.next()) {
                        return mapearResultSetParaEditoraModel(resultado);
                }
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
        }
        return null;
    }

    // BUSCAR POR ID
    public EditoraModel buscarPorId(Integer id) {
        String sql = "SELECT * FROM editora WHERE id = ?";

        try (Connection conexao = gerenciadorBancoDados.obterConexao();
             PreparedStatement instrucao = conexao.prepareStatement(sql)) {

            instrucao.setInt(1, id);
            try (ResultSet resultado = instrucao.executeQuery()) {
                if (resultado.next()) {
                    return mapearResultSetParaEditoraModel(resultado);
                }
            }
        } catch (SQLException erro) {
            erro.printStackTrace();
        }

        return null;
    }

    // SALVAR (INSERT)
    public EditoraModel salvar(EditoraModel editora) {
        String sql = "INSERT INTO editora (editora,cnpj,email,telefone,cep,estado,cidade,bairro,endereco,nacionalidade,endereco_web) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?,?,?)";

        try (Connection conexao = gerenciadorBancoDados.obterConexao();
             PreparedStatement instrucao = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            instrucao.setString(1, editora.getEditora());
            instrucao.setString(2, editora.getCnpj());
            instrucao.setString(3, editora.getEmail());
            instrucao.setString(4, editora.getTelefone());
            instrucao.setString(5, editora.getCep());
            instrucao.setString(6, editora.getEstado());
            instrucao.setString(7, editora.getCidade());
            instrucao.setString(8, editora.getBairro());    
            instrucao.setString(9, editora.getEndereco());
            instrucao.setString(10, editora.getNacionalidade());
            instrucao.setString(11, editora.getEndereco_web());
            

            instrucao.executeUpdate();

            try (ResultSet chavesGeradas = instrucao.getGeneratedKeys()) {
                if (chavesGeradas.next()) {
                    editora.setId(chavesGeradas.getInt(1));
                }
            }

            return editora;
        } catch (SQLException erro) {
            erro.printStackTrace();
            return null;
        }
    }

    // ATUALIZAR (UPDATE)
    public EditoraModel atualizar(Integer id, EditoraModel editora) {
        String sql = "UPDATE aluno SET editora = ?, cnpj = ?, email = ?, telefone = ?, cep = ?, estado = ?, cidade = ?,"+
         "bairro = ?, endereco = ?, nacionalidade = ?, endereco_web = ? WHERE id = ?";

        try (Connection conexao = gerenciadorBancoDados.obterConexao();
             PreparedStatement instrucao = conexao.prepareStatement(sql)) {

            instrucao.setString(1, editora.getEditora());
            instrucao.setString(2, editora.getCnpj());
            instrucao.setString(4, editora.getEmail());
            instrucao.setString(3, editora.getTelefone());
            instrucao.setString(5, editora.getCep());
            instrucao.setString(6, editora.getEstado());
            instrucao.setString(7, editora.getCidade());
            instrucao.setString(9, editora.getBairro());    
            instrucao.setString(10, editora.getEndereco());
            instrucao.setString(11, editora.getNacionalidade());
            instrucao.setString(12, editora.getEndereco_web());
            instrucao.setInt(13, editora.getId());    
            int linhasAfetadas = instrucao.executeUpdate();

            if (linhasAfetadas > 0) {
                editora.setId(id);
                return editora;
            }

        } catch (SQLException erro) {
            erro.printStackTrace();
        }

        return null;
    }

    // DELETAR (DELETE)
    public boolean deletar(Integer id) {
        String sql = "DELETE FROM editora WHERE id = ?";

        try (Connection conexao = gerenciadorBancoDados.obterConexao();
             PreparedStatement instrucao = conexao.prepareStatement(sql)) {

            instrucao.setInt(1, id);
            int linhasAfetadas = instrucao.executeUpdate();

            return linhasAfetadas > 0;

			} catch (SQLException erro) {
			  throw new RuntimeException(erro);
        }

    }

    private EditoraModel mapearResultSetParaEditoraModel(ResultSet resultado) throws SQLException {
        return new EditoraModel(
                resultado.getInt("id"),
                resultado.getString("editora"),
                resultado.getString("cnpj"),
                resultado.getString("email"),
                resultado.getString("telefone"),
                resultado.getString("cep"),
                resultado.getString("estado"),
                resultado.getString("cidade"),
                resultado.getString("bairro"),
                resultado.getString("endereco"),
                resultado.getString("nacionalidade"),
                resultado.getString("endereco_web")
        );
    }
}
