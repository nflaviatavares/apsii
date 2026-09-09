import java.util.ArrayList;
import java.util.List;

public class GerenteDeFiguras {
	private List<FiguraGeometrica> figuras;

	public GerenteDeFiguras() {
		figuras = new ArrayList<FiguraGeometrica>();
	}

	public void adicionaFigura(FiguraGeometrica fig) {
		this.figuras.add(fig);
	}

	public List<FiguraGeometrica> getFiguras() {
		return this.figuras;
	}

	public double calculaAreaTotalDeFiguras() {
		double total = 0.0;
		for (FiguraGeometrica fig : this.figuras) {
			total += fig.calculaArea();
		}
		return total;
	}

	public void imprimeFiguras() {
		for (FiguraGeometrica fig : this.figuras) {
			System.out.println(fig.getNomeFigura());
		}
	}

	public double getMaiorAreaDeFigura() {
		if (this.figuras.isEmpty()) {
			return 0.0;
		}
		double maior = this.figuras.get(0).calculaArea();
		for (FiguraGeometrica fig : this.figuras) {
			if (fig.calculaArea() > maior) {
				maior = fig.calculaArea();
			}
		}
		return maior;
	}
}
