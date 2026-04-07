package com.mt.chamados.ENUM;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Prioridade {
    BAIXA(0),
    MEDIA(1),
    ALTA(2),
    URGENTE(3);

    private final int valor;

    Prioridade(int valor) {
        this.valor = valor;
    }

    @JsonCreator
    public static Prioridade fromValue(int valor){
        for(Prioridade pri: Prioridade.values()){
            if(pri.valor == valor){
                return pri;
            }
        }
        throw new IllegalArgumentException("Prioridade Invalida" + valor);
    }

    @JsonValue
    public String toValor(){
        return this.name();
    }
}
