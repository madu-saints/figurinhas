package geometricas;

public class Quadrado implements FiguraGeometrica2D {
    private double lado;

    public Quadrado(double lado) throws Exception {
        if (lado <= 0) {
            throw new Exception("O lado deve ser maior que zero.");
        }
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return this.lado * this.lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * this.lado;
    }

    @Override
    public String getTipoFigura() {
        return "Quadrado";
    }

    public double getLado() {
        return lado;
    }

    @Override
    public int compareTo(FiguraGeometrica2D outraFigura) {
        return Double.compare(this.calcularArea(), outraFigura.calcularArea());
    }
}
