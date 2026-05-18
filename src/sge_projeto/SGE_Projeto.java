package sge_projeto;

import java.util.Scanner;

public class SGE_Projeto {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n---------- SISTEMA ESCOLAR SGE ----------");
            System.out.println("1 - Cadastrar Novo Aluno");
            System.out.println("2 - Cadastrar Novo Professor");
            System.out.println("3 - Gerar Relatório de Turmas/Matrículas");
            System.out.println("0 - Sair do Sistema");
            System.out.print("Escolha uma funcionalidade: ");
            
            opcao = leitor.nextInt();

            switch (opcao) {
                case 1:
            System.out.println(">> A abrir ecrã de Cadastro de Alunos...");
            
            // Limpa o "Enter" restante do leitor do menu
            leitor.nextLine(); 
            
            // Cria o objeto Aluno para receber os dados informados
            Aluno novoAluno = new Aluno();
            
            System.out.print("Digite o nome completo do aluno: ");
            novoAluno.setNomeCompleto(leitor.nextLine());
            
            System.out.print("Digite a data de nascimento (AAAA-MM-DD): ");
            novoAluno.setDataNascimento(leitor.nextLine());
            
            System.out.print("Digite o nome dos responsáveis: ");
            novoAluno.setNomeResponsaveis(leitor.nextLine());
            
            System.out.print("Digite o CPF do aluno: ");
            novoAluno.setCpf(leitor.nextLine());
            
            System.out.print("Digite o telefone de contato: ");
            novoAluno.setTelefone(leitor.nextLine());
            
            System.out.print("Digite o ID da Turma (Ex: 1): ");
            novoAluno.setTurmasIdTurmas(leitor.nextInt());
            
            // Instancia a classe DAO para enviar as informações gravadas para o MySQL
            dao.AlunoDAO alunoDao = new dao.AlunoDAO();
            alunoDao.cadastrarAluno(novoAluno);
            
            break;
                case 2:
                    System.out.println(">> A abrir ecrã de Cadastro de Professores...");
                    // Aqui futuramente chamarias o método salvar() da classe Professor
                    break;
                case 3:
                    System.out.println(">> A gerar relatório de turmas baseado no Banco MySQL...");
                    break;
                case 0:
                    System.out.println("Sistema a encerrar... Até breve!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        leitor.close();
    }
}