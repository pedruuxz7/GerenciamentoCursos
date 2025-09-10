package main;

import dao.*;
import model.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;


import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import java.io.FileOutputStream;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/gerenciamento_cursos";
        String usuario = "postgres"; 
        String senha = "85441875";

        try (Connection conn = DriverManager.getConnection(url, usuario, senha)) {
            System.out.println("Conexão bem sucedida!");

    
            AlunoDAO alunoDAO = new AlunoDAO(conn);
            ProfessorDAO professorDAO = new ProfessorDAO(conn);
            CursoDAO cursoDAO = new CursoDAO(conn);
            MatriculaDAO matriculaDAO = new MatriculaDAO(conn);
            AulaDAO aulaDAO = new AulaDAO(conn);
            AdminDAO adminDAO = new AdminDAO(conn);

            Scanner sc = new Scanner(System.in);

            boolean logado = false;
            while (!logado) {
                System.out.print("Usuário: ");
                String usuarioLogin = sc.nextLine();
                System.out.print("Senha: ");
                String senhaLogin = sc.nextLine();

                try {
                    if (adminDAO.login(usuarioLogin, senhaLogin)) {
                        logado = true;
                        System.out.println("Login bem-sucedido!");
                    } else {
                        System.out.println("Usuário ou senha incorretos. Tente novamente.");
                    }
                } catch (SQLException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }

           
            int opcao;
            do {
                System.out.println("\n=== Sistema de Gerenciamento de Cursos ===");
                System.out.println("1. Cadastrar Aluno");
                System.out.println("2. Cadastrar Professor");
                System.out.println("3. Cadastrar Curso");
                System.out.println("4. Matricular Aluno em Curso");
                System.out.println("5. Registrar Aula");
                System.out.println("6. Listar Alunos");
                System.out.println("7. Listar Professores");
                System.out.println("8. Listar Cursos");
                System.out.println("9. Listar Alunos por Curso");
                System.out.println("10. Listar Aulas");
                System.out.println("11. Exportar Alunos para PDF");
                System.out.println("12. Exportar Cursos para PDF");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        System.out.print("Nome do Aluno: ");
                        String nomeAluno = sc.nextLine();
                        System.out.print("Email: ");
                        String emailAluno = sc.nextLine();
                        System.out.print("Telefone: ");
                        String telAluno = sc.nextLine();
                        Aluno aluno = new Aluno(nomeAluno, emailAluno, telAluno);
                        try {
                            alunoDAO.cadastrar(aluno);
                            System.out.println("Aluno cadastrado!");
                        } catch (SQLException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 2:
                        System.out.print("Nome do Professor: ");
                        String nomeProf = sc.nextLine();
                        System.out.print("Email: ");
                        String emailProf = sc.nextLine();
                        Professor prof = new Professor(nomeProf, emailProf);
                        try {
                            professorDAO.cadastrar(prof);
                            System.out.println("Professor cadastrado!");
                        } catch (SQLException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.print("Nome do Curso: ");
                        String nomeCurso = sc.nextLine();
                        System.out.print("Duração (horas): ");
                        int duracao = sc.nextInt();
                        sc.nextLine();
                        Curso curso = new Curso(nomeCurso, duracao);
                        try {
                            cursoDAO.cadastrar(curso);
                            System.out.println("Curso cadastrado!");
                        } catch (SQLException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.print("ID do Aluno: ");
                        int idAluno = sc.nextInt();
                        System.out.print("ID do Curso: ");
                        int idCurso = sc.nextInt();
                        sc.nextLine();
                        Matricula m = new Matricula(idAluno, idCurso);
                        try {
                            matriculaDAO.matricular(m);
                            System.out.println("Aluno matriculado!");
                        } catch (SQLException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 5:
                        System.out.print("ID do Curso: ");
                        int idCursoAula = sc.nextInt();
                        System.out.print("ID do Professor: ");
                        int idProfAula = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Tópico da Aula: ");
                        String topico = sc.nextLine();
                        LocalDateTime dataHora = LocalDateTime.now();
                        Aula aula = new Aula(idCursoAula, idProfAula, dataHora, topico);
                        try {
                            aulaDAO.registrar(aula);
                            System.out.println("Aula registrada!");
                        } catch (SQLException e) {
                            System.out.println("Erro: " + e.getMessage());
                        }
                        break;

                    case 6:
                        List<Aluno> alunos = alunoDAO.listar();
                        System.out.println("=== Alunos ===");
                        for (Aluno a : alunos)
                            System.out.println(a.getId() + " - " + a.getNome() + " | " + a.getEmail());
                        break;

                    case 7:
                        List<Professor> professores = professorDAO.listar();
                        System.out.println("=== Professores ===");
                        for (Professor p : professores)
                            System.out.println(p.getId() + " - " + p.getNome() + " | " + p.getEmail());
                        break;

                    case 8:
                        List<Curso> cursos = cursoDAO.listar();
                        System.out.println("=== Cursos ===");
                        for (Curso c : cursos)
                            System.out.println(c.getId() + " - " + c.getNome() + " | " + c.getDuracao() + "h");
                        break;

                    case 9:
                        System.out.print("ID do Curso: ");
                        int idCursoList = sc.nextInt();
                        sc.nextLine();
                        List<Integer> idsAlunos = matriculaDAO.listarAlunosPorCurso(idCursoList);
                        System.out.println("Alunos matriculados no curso " + idCursoList + ":");
                        for (int idA : idsAlunos) {
                            Aluno a = alunoDAO.listar().stream().filter(al -> al.getId() == idA).findFirst().orElse(null);
                            if (a != null) System.out.println(a.getId() + " - " + a.getNome());
                        }
                        break;

                    case 10:
                        List<Aula> aulas = aulaDAO.listar();
                        System.out.println("=== Aulas ===");
                        for (Aula al : aulas)
                            System.out.println(al.getId() + " - Curso: " + al.getIdCurso() + " | Professor: " + al.getIdProfessor() +
                                    " | " + al.getTopico() + " | " + al.getDataHora());
                        break;

                    case 11:
                        
                        gerarRelatorioAlunosPDF(alunoDAO.listar(), "Alunos.pdf");
                        break;

                    case 12:
                    
                        gerarRelatorioCursosPDF(cursoDAO.listar(), "Cursos.pdf");
                        break;

                    case 0:
                        System.out.println("Saindo...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                        break;
                }

            } while (opcao != 0);

            sc.close();

        } catch (SQLException e) {
            System.out.println("Erro de conexão: " + e.getMessage());
        }
    }

    public static void gerarRelatorioAlunosPDF(List<Aluno> alunos, String arquivo) {
        Document doc = new Document();
        try {
            PdfWriter.getInstance(doc, new FileOutputStream(arquivo));
            doc.open();
            doc.add(new Paragraph("Relatório de Alunos\n\n"));
            PdfPTable tabela = new PdfPTable(3);
            tabela.addCell("ID");
            tabela.addCell("Nome");
            tabela.addCell("Email");

            for (Aluno a : alunos) {
                tabela.addCell(String.valueOf(a.getId()));
                tabela.addCell(a.getNome());
                tabela.addCell(a.getEmail());
            }

            doc.add(tabela);
            doc.close();
            System.out.println("PDF gerado: " + arquivo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void gerarRelatorioCursosPDF(List<Curso> cursos, String arquivo) {
        Document doc = new Document();
        try {
            PdfWriter.getInstance(doc, new FileOutputStream(arquivo));
            doc.open();
            doc.add(new Paragraph("Relatório de Cursos\n\n"));
            PdfPTable tabela = new PdfPTable(3);
            tabela.addCell("ID");
            tabela.addCell("Nome");
            tabela.addCell("Duração (h)");

            for (Curso c : cursos) {
                tabela.addCell(String.valueOf(c.getId()));
                tabela.addCell(c.getNome());
                tabela.addCell(String.valueOf(c.getDuracao()));
            }

            doc.add(tabela);
            doc.close();
            System.out.println("PDF gerado: " + arquivo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}