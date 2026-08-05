public class Camisa implements Servicio{
    public int cantidad;
    @Override
    public double calcular() {
        return 1.50 * this.cantidad;
    }

    @Override
    public String tipo() {
        return "Camisa";
    }

    public Camisa(int cantidad) {
        this.cantidad = cantidad;
    }
}
