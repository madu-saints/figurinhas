package geometricas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RepositorioDeFiguras2D {
    private List<FiguraGeometrica2D> figuras = new ArrayList<>();

    public void adicionarFigura(FiguraGeometrica2D figura) {
        if (figura != null) {
            figuras.add(figura);
        }
    }
    public void removerFigura(int posicao) {
        if (posicaoValida(posicao)) {
            figuras.remove(posicao);
        }
    }
    public double recuperarArea(int posicao) {
        if (posicaoValida(posicao)) {
            return figuras.get(posicao).calcularArea(); // Chamada polimórfica
        }
        return 0.0;
    }
    public double recuperarPerimetro(int posicao) {
        if (posicaoValida(posicao)) {
            return figuras.get(posicao).calcularPerimetro(); // Chamada polimórfica
        }
        return 0.0;
    }

    public String recuperarTipoFigura(int posicao) {
        if (posicaoValida(posicao)) {
            return figuras.get(posicao).getTipoFigura(); // Chamada polimórfica
        }
        return "Posição inválida";
    }

    public void ordenarFigurasPorArea() {
        Collections.sort(this.figuras);
    }

    private boolean posicaoValida(int posicao) {
        return posicao >= 0 && posicao < figuras.size();
    }

    public List<FiguraGeometrica2D> getFiguras() {
        return figuras;
    }
}
