public class CelsiusFahrenheit implements Conversor {

    @Override
    public double converte(double origem) {
        return (origem * 1.8) + 32;
    }

    @Override
    public String nomeOrigem() {
        return "Celsius";
    }

    @Override
    public String nomeDestino() {
        return "Fahrenheit";
    }

    @Override
    public String simboloOrigem() {
        return "C";
    }

    @Override
    public String simboloDestino() {
        return "F";
    }
}
