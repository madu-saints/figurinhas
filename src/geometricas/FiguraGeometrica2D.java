package geometricas;

public interface FiguraGeometrica2D extends Comparable<FiguraGeometrica2D> {
    public double calcularArea();
    public double calcularPerimetro();
    public String getTipoFigura();
}
