package com.cinema.model;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private Long id;
    private int capacidade;
    private List<Poltrona> poltronas = new ArrayList<>();
    private boolean ativo;


    public Sala (Long id, int capacidade){
        this.id = id;
        setCapacidade(capacidade);
        this.ativo = true;
    }

    public Long getId() {
        return id;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        if (capacidade < poltronas.size()){
            throw new IllegalArgumentException(
                    "A capacidade não pode ser menor que a quantidade de poltronas cadastradas!"
            );
        }

        if (capacidade <=0 || capacidade > 268){
            throw new IllegalArgumentException(
                    "Verificar a capacidade!"
            );
        }
        this.capacidade = capacidade;
    }

    public List<Poltrona> getPoltronas() {
        return List.copyOf(poltronas);
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public void adicionarPoltrona (Poltrona poltrona){

        if (poltrona == null){
            throw new IllegalArgumentException(
                    "Poltrona obrigatória!"
            );
        }

        if (poltronas.size() >= capacidade){
            throw new IllegalArgumentException(
                    "A sala atingiu sua capacidade máxima!"
            );
        }

        for (Poltrona existente : poltronas) {

            if (existente.getFileira() == poltrona.getFileira()
                    && existente.getNumero() == poltrona.getNumero()) {

                throw new IllegalArgumentException(
                        "Esta poltrona já existe na sala!"
                );
            }
        }

        poltronas.add(poltrona);
    }

    public int getPoltronasRestantes(){
        return capacidade - poltronas.size();
    }

    @Override
    public String toString() {
        return "Sala{" +
                "id=" + id +
                ", capacidade=" + capacidade +
                ", poltronas=" + poltronas +
                ", ativo=" + ativo +
                '}';
    }
}
