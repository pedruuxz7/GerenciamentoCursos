package main;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.util.List;
import model.*;

public class RelatorioPDF {

    public static void gerarRelatorioAlunos(List<Aluno> alunos, String arquivo) {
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

    public static void gerarRelatorioCursos(List<Curso> cursos, String arquivo) {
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
