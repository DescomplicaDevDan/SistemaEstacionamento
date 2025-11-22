package src.com.estacionamento.model;

import java.time.LocalDateTime;
import java.time.Duration;


public class RegistroEstacionamento {

    private Veiculo veiculo;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSaida;
    private double valorCobrado;

    public RegistroEstacionamento(Veiculo veiculo) {
        this.veiculo = veiculo;
        this.horaEntrada = LocalDateTime.now();
        this.valorCobrado = 0.0;
        this.horaSaida = null;
    }

    public void registrarSaida() {
        this.horaSaida = LocalDateTime.now();
    }

    public void calcularValor(double tarifaHora) {
        if (this.horaSaida == null) {
            return;
        }
    
        Duration duracao = Duration.between(this.horaEntrada, this.horaSaida);
        long minutosTotais = duracao.toMinutes();
        long horasCobradas = (long) Math.ceil(minutosTotais / 60.0);
        this.valorCobrado = horasCobradas * tarifaHora;
        
        if (this.valorCobrado < tarifaHora) {
            this.valorCobrado = tarifaHora;
        }
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalDateTime getHoraSaida() {
        return horaSaida;
    }

    public double getValorCobrado() {
        return valorCobrado;
    }   
}
