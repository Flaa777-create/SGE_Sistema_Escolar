package sge_projeto;

public class Aluno {
    private int idAlunos;
    private String nomeCompleto;
    private String dataNascimento; // Pode usar String no formato "AAAA-MM-DD" para simplificar
    private String nomeResponsaveis;
    private String cpf;
    private String telefone;
    private int turmasIdTurmas;

    // Construtor vazio
    public Aluno() {}

    // Getters e Setters
    public int getIdAlunos() { return idAlunos; }
    public void setIdAlunos(int idAlunos) { this.idAlunos = idAlunos; }

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getNomeResponsaveis() { return nomeResponsaveis; }
    public void setNomeResponsaveis(String nomeResponsaveis) { this.nomeResponsaveis = nomeResponsaveis; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public int getTurmasIdTurmas() { return turmasIdTurmas; }
    public void setTurmasIdTurmas(int turmasIdTurmas) { this.turmasIdTurmas = turmasIdTurmas; }
}
