package src.com.estacionamento.model;

public class Veiculo {
    
    private String placa;
    private String modelo;
    private String cor;

    public Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;    
    }

    public String getPlaca() {
        return placa;
    }

    public String getmodelo() {
        return modelo;
    }

     public String getCor() {
        return cor;
     }

     @Override
     public String toString() {
        return "Veículo [Placa: " + placa + ", Modelo: " + modelo + ", Cor: " + cor + "]";
     }
}
