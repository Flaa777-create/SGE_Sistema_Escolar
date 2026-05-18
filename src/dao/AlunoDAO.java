package dao;

import conexao.Conexao;
import sge_projeto.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    // Método para CADASTRAR Aluno
    public void cadastrarAluno(Aluno aluno) {
        String sql = "INSERT INTO ALUNOS (nome_completo, data_nascimento, nome_responsaveis, cpf, telefone, TURMAS_id_TURMAS) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, aluno.getNomeCompleto());
            ps.setString(2, aluno.getDataNascimento());
            ps.setString(3, aluno.getNomeResponsaveis());
            ps.setString(4, aluno.getCpf());
            ps.setString(5, aluno.getTelefone());
            ps.setInt(6, aluno.getTurmasIdTurmas());
            
            ps.execute();
            System.out.println("Aluno cadastrado com sucesso!");
            
        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar aluno: " + e.getMessage());
        }
    }

    // Método para CONSULTAR / LISTAR Alunos
    public List<Aluno> listarAlunos() {
        String sql = "SELECT * FROM ALUNOS";
        List<Aluno> lista = new ArrayList<>();
        
        try (Connection conn = Conexao.getConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Aluno aluno = new Aluno();
                aluno.setIdAlunos(rs.getInt("id_ALUNOS"));
                aluno.setNomeCompleto(rs.getString("nome_completo"));
                aluno.setDataNascimento(rs.getString("data_nascimento"));
                aluno.setNomeResponsaveis(rs.getString("nome_responsaveis"));
                aluno.setCpf(rs.getString("cpf"));
                aluno.setTelefone(rs.getString("telefone"));
                aluno.setTurmasIdTurmas(rs.getInt("TURMAS_id_TURMAS"));
                
                lista.add(aluno);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar alunos: " + e.getMessage());
        }
        return lista;
    }
}