public class Polynomial {
	private double[] coef;

	public Polynomial() {
		coef = new double[1];
	}

	public Polynomial(double[] coef) {
		this.coef = coef;
	}

	public Polynomial add(Polynomial other) {
		int max = Math.max(this.coef.length, other.coef.length);
		double[] result = new double[max];
		
		for (int i = 0; i < max; i++) {
			double a = 0;
			double b = 0;
			
			if (i < this.coef.length) {
				a = this.coef[i];
			}
			if (i < other.coef.length) {
				b = other.coef[i];
			}
			result[i] = a + b;
		}
		return new Polynomial(result);
	}
	
	public double evaluate(double x) {
		double result = 0;
			for (int i = 0; i < coef.length; i++) {
				result += coef[i] * Math.pow(x, i);
			}
		return result;
	}

    	public boolean hasRoot(double x) {
        	return evaluate(x) == 0;
	}

}