public class Pantalon implements Servicio{
    public int cantidad;
    @Override
    public double calcular() {
        return 3.50*this.cantidad;
    }

    @Override
    public String tipo() {
        return "Pantalon";
    }

    public Pantalon(int cantidad) {
        this.cantidad = cantidad;
    }
}
