package model;

import java.time.LocalDateTime;

public class Aula {
    private int id;
    private int idCurso;
    private int idProfessor;
    private LocalDateTime dataHora;
    private String topico;

    public Aula() {}
    public Aula(int id, int idCurso, int idProfessor, LocalDateTime dataHora, String topico) {
        this.id = id;
        this.idCurso = idCurso;
        this.idProfessor = idProfessor;
        this.dataHora = dataHora;
        this.topico = topico;
    }
    public Aula(int idCurso, int idProfessor, LocalDateTime dataHora, String topico) {
        this.idCurso = idCurso;
        this.idProfessor = idProfessor;
        this.dataHora = dataHora;
        this.topico = topico;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }
    public int getIdProfessor() { return idProfessor; }
    public void setIdProfessor(int idProfessor) { this.idProfessor = idProfessor; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public String getTopico() { return topico; }
    public void setTopico(String topico) { this.topico = topico; }
}
