package com.cinema.model;

public class Filme {

    private Long id;
    private String nome;
    private int duracao;
    private ClassificacaoIndicativa classificacao; //ENUM
    private GeneroFilme genero; //USAR ENUM AO INVES DE UMA STRING
    private boolean ativo;

    public Filme(Long id,String nome, int duracao, ClassificacaoIndicativa classificacao, GeneroFilme genero){
        this.id = id;
        setDuracao(duracao);
        setNome(nome);
        setClassificacao(classificacao);
        setGenero(genero);
        this.ativo = true;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do filme é obrigatório."
            );
        }

        this.nome = nome;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {

        if (duracao <= 0){
            throw new IllegalArgumentException(
                    "Duração do filme deve ser maior que zero!"
            );
        }

        this.duracao = duracao;
    }

    public ClassificacaoIndicativa getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(ClassificacaoIndicativa classificacao) {

        if(classificacao == null){
            throw new IllegalArgumentException(
                    "Classificação obrigatoria!"
            );
        }
        this.classificacao = classificacao;
    }

    public GeneroFilme getGenero() {
        return genero;
    }

    public void setGenero(GeneroFilme genero) {
        if(genero == null){
            throw new IllegalArgumentException(
                    "Adicione o genero!"
            );
        }

        this.genero = genero;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return "Filme{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", duracao='" + duracao + '\'' +
                ", classificacao='" + classificacao + '\'' +
                ", genero='" + genero + '\'' +
                ", ativo=" + ativo +
                '}';
    }
}
