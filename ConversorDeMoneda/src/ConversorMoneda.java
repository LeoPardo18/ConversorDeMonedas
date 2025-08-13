public class ConversorMoneda {
    private final ExchangeRateService service;

    public ConversorMoneda() {
        this.service = new ExchangeRateService();
    }

    public double convertir(String monedaOrigen, String monedaDestino, double cantidad) throws Exception {
        double tasa = service.getRate(monedaOrigen, monedaDestino);
        return cantidad * tasa;
    }
}
