public class Edredon implements Servicio{
    public int cantidad;
    @Override
    public double calcular() {
        return (6.00 * this.cantidad)+3.00;
    }

    @Override
    public String tipo() {
        return "Edredon";
    }

    public Edredon(int cantidad) {
        this.cantidad = cantidad;
    }
}
