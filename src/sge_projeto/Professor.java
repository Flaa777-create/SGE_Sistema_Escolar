package sge_projeto;

public class Professor {
    public int id_professores;
    public String nome;
    public String area_atuacao;

    public void salvar() {
        System.out.println("Professor " + nome + " cadastrado!");
    }
}
