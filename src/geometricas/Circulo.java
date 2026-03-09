package geometricas;

public class Circulo implements FiguraGeometrica2D {
    private double raio;

    public Circulo(double raio) throws Exception {
        if (raio <= 0) {
            throw new Exception("O raio deve ser maior que zero.");
        }
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(this.raio, 2);
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * this.raio;
    }

    @Override
    public String getTipoFigura() {
        return "Círculo";
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public int compareTo(FiguraGeometrica2D outraFigura) {
        return Double.compare(this.calcularArea(), outraFigura.calcularArea());
    }
}
