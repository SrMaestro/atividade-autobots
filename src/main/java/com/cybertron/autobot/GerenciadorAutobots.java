package com.cybertron.autobot;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Gerencia a equipe de Autobots e suas operações da base. */
public class GerenciadorAutobots {
    private static final double ENERGON_PARA_ELITE = 500.0;
    private static final double ENERGON_PARA_PADRAO = 200.0;
    private static final double ENERGON_POR_REPARO = 100.0;

    private final List<Autobot> autobots = new ArrayList<>();

    /** Adiciona um Autobot à equipe gerenciada. */
    public void adicionar(Autobot autobot) {
        autobots.add(Objects.requireNonNull(autobot, "autobot não pode ser nulo"));
    }

    /** @return soma do Energon atual de todos os Autobots cadastrados */
    public double calcularEnergonTotal() {
        double totalEnergon = 0.0;
        for (int indice = 0; indice < autobots.size(); indice++) {
            totalEnergon += autobots.get(indice).getEnergon();
        }
        return totalEnergon;
    }

    /**
     * Localiza um Autobot pelo nome, comparando o conteúdo do texto.
     *
     * @param nome nome procurado
     * @return Autobot correspondente ou {@code null} se não estiver cadastrado
     */
    public Autobot buscar(String nome) {
        for (Autobot autobot : autobots) {
            if (autobot.getNome().equals(nome)) {
                return autobot;
            }
        }
        return null;
    }

    /**
     * Repara um Autobot acrescentando a quantidade padrão de Energon.
     * Autobots com energia negativa não podem ser reparados e geram uma
     * exceção explícita para que o chamador possa tratar a falha.
     *
     * @param autobot Autobot que receberá o reparo
     * @throws IllegalArgumentException se o Energon atual for negativo
     */
    public void reparar(Autobot autobot) {
        Objects.requireNonNull(autobot, "autobot não pode ser nulo");
        if (autobot.getEnergon() < 0) {
            throw new IllegalArgumentException("Energon negativo: reparo não permitido");
        }
        autobot.adicionarEnergon(ENERGON_POR_REPARO);
    }

    /**
     * Classifica o Autobot de acordo com o Energon atual.
     *
     * @param autobot Autobot avaliado
     * @return ELITE, PADRAO ou RESERVA conforme os limites de Energon
     */
    public String classificar(Autobot autobot) {
        if (autobot.getEnergon() > ENERGON_PARA_ELITE) {
            return "ELITE";
        } else if (autobot.getEnergon() > ENERGON_PARA_PADRAO) {
            return "PADRAO";
        }
        return "RESERVA";
    }
}
