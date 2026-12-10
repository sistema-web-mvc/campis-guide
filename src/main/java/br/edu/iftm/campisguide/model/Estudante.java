package br.edu.iftm.campisguide.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class Estudante {
    @Positive(message = "O ID do estudante deve ser positivo.")
    private Long id;

    @NotBlank(message = "O nome é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
    private String nome;

    @NotBlank(message = "A matrícula é obrigatória.")
    @Pattern(regexp = "\\d{11}", message = "A matrícula deve conter exatamente 11 dígitos numéricos.")
    private String matricula;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Informe um endereço de e-mail válido.")
    @Size(max = 100, message = "O e-mail deve ter no máximo 100 caracteres.")
    private String email;

    @NotBlank(message = "O curso é obrigatório.")
    @Size(min = 3, max = 100, message = "O curso deve ter entre 3 e 100 caracteres.")
    private String curso;

    public Estudante() {}

    public Estudante(Long id, String nome, String matricula, String email, String curso) {
        this.id = id; this.nome = nome; this.matricula = matricula; this.email = email; this.curso = curso;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}
