package com.estacionamento.manager;

import com.estacionamento.model.Veiculo;
import com.estacionamento.model.RegistroEstacionamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Estacionamento {

    private final List<RegistroEstacionamento> registroAtivos;
    private final List<RegistroEstacionamento> historicoCompleto;
    private final int capacidadeMaxima;
    private final double tarifaHora;


    public Estacionamento(int capacidadeMaxima, double tarifaHora) {
        this.capacidadeMaxima = capacidadeMaxima;
        this.tarifaHora = tarifaHora;
        this.historicoCompleto = new ArrayList<>();
        this.registroAtivos = new ArrayList<>();
    }

    public boolean darEntrada(String placa, String modelo, String cor) {

        if (registroAtivos.size() >= capacidadeMaxima) {
            System.out.println("❌ ESTACIONAMENTO LOTADO! Vagas disponíveis: 0.");
            return false;
        }

        Veiculo novoVeiculo = new Veiculo(placa, modelo, cor);
        RegistroEstacionamento novoRegistro = new RegistroEstacionamento(novoVeiculo);

        registroAtivos.add(novoRegistro);
        historicoCompleto.add(novoRegistro);

        System.out.println("✅ ENTRADA REGISTRADA: Placa " + placa + ".");
        return true;
    }

    public double darSaida(String placa) {
        Optional<RegistroEstacionamento> registroOpt = registroAtivos.stream()
        .filter(r -> r.getVeiculo().getPlaca().equalsIgnoreCase(placa))
        .findFirst();

        if (registroOpt.isEmpty()) {
            System.out.println("❌ ERRO: Veículo com placa " + placa + " não encontrado no estacionamento.");
            return -1;
        }

        RegistroEstacionamento registro = registroOpt.get();

        registro.registrarSaida();
        registro.calcularValor(this.tarifaHora);
        double valor = registro.getValorCobrado();

        registroAtivos.remove(registro);

        return valor;
    }

    public void mostrarVagas() {

        int vagasOcupadas = registroAtivos.size();
        int vagasDisponiveis = capacidadeMaxima - vagasOcupadas;

        System.out.println("\n--- STATUS DO ESTACIONAMENTO ---");
        System.out.println("Vagas Ocupadas: " + vagasOcupadas);
        System.out.println("Vagas Disponíveis: " + vagasDisponiveis);
        System.out.println("---------------------------------");

    }

    public List<RegistroEstacionamento> getHistoricoCompleto() {
        return historicoCompleto;
    } 
}
