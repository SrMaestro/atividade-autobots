package com.cybertron.autobot;

/**
 * Representa um Autobot da base, mantendo seus dados protegidos contra
 * alterações diretas por outras classes.
 */
public class Autobot {
    private final String nome;
    private double energon;
    private final int nivel;

    /**
     * Cria um Autobot com identidade, energia e nível informados.
     *
     * @param nome nome de identificação do Autobot
     * @param energon quantidade inicial de Energon
     * @param nivel nível operacional do Autobot
     */
    public Autobot(String nome, double energon, int nivel) {
        this.nome = nome;
        this.energon = energon;
        this.nivel = nivel;
    }

    /** @return nome usado para identificar o Autobot */
    public String getNome() {
        return nome;
    }

    /** @return quantidade atual de Energon */
    public double getEnergon() {
        return energon;
    }

    /** @return nível operacional do Autobot */
    public int getNivel() {
        return nivel;
    }

    /**
     * Acrescenta Energon após um reparo autorizado pelo gerenciador.
     *
     * @param quantidade quantidade de Energon recebida
     */
    void adicionarEnergon(double quantidade) {
        energon += quantidade;
    }
}
