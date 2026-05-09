package com.aulaspring.aulajpa.Tarefa.exceptionHospital;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

public class ErroResponseDTO {

    private int status;
    private String erro;
    private String mensagem;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    private String path;

    // Campo opcional: lista de erros de validação de campos
    private List<CampoErroDTO> errosCampos;

    public ErroResponseDTO() {
        this.timestamp = LocalDateTime.now();
    }

    public ErroResponseDTO(int status, String erro, String mensagem, String path) {
        this();
        this.status = status;
        this.erro = erro;
        this.mensagem = mensagem;
        this.path = path;
    }

    // DTO interno para erros de validação de campo (@Valid)
    public static class CampoErroDTO {
        private String campo;
        private String mensagem;

        public CampoErroDTO(String campo, String mensagem) {
            this.campo = campo;
            this.mensagem = mensagem;
        }

        public String getCampo() { return campo; }
        public String getMensagem() { return mensagem; }
    }

    // Getters e Setters
    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getErro() { return erro; }
    public void setErro(String erro) { this.erro = erro; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public List<CampoErroDTO> getErrosCampos() { return errosCampos; }
    public void setErrosCampos(List<CampoErroDTO> errosCampos) { this.errosCampos = errosCampos; }
}
