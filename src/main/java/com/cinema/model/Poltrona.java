package com.cinema.model;

public class Poltrona {

    private Long id;
    private Fileira fileira;
    private int numero;
    private TipoPoltrona tipo;
    private boolean ativo;

    public Poltrona (Long id, Fileira fileira, int numero, TipoPoltrona tipo){
        this.id = id;
        setFileira(fileira);
        setNumero(numero);
        setTipo(tipo);
        this.ativo = true;
    }

    public Long getId() {
        return id;
    }

    public Fileira getFileira() {
        return fileira;
    }

    public void setFileira(Fileira fileira) {
        if (fileira == null){
            throw new IllegalArgumentException(
                    "Fileira obrigatoria!"
            );
        }

        this.fileira = fileira;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0){
            throw new IllegalArgumentException(
                    "Corrija o número da poltrona!"
            );
        }
        this.numero = numero;
    }

    public TipoPoltrona getTipo() {
        return tipo;
    }

    public void setTipo(TipoPoltrona tipo) {
        if (tipo == null){
            throw new IllegalArgumentException(
                    "Coloque o tipo da poltrona!"
            );
        }
        this.tipo = tipo;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public String toString() {
        return "Poltrona{" +
                "id=" + id +
                ", fileira=" + fileira +
                ", numero=" + numero +
                ", tipo=" + tipo +
                ", ativo=" + ativo +
                '}';
    }
}
