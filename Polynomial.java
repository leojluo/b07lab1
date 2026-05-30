import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Polynomial {
	private double[] coef;
	private double[] exp;

	public Polynomial() {
		coef = new double[1];
		exp = new double[1];
	}

	public Polynomial(double[] coef, double[] exp) {
		this.coef = coef;
		this.exp = exp;
	}

	public Polynomial add(Polynomial other) {
		double[] c = new double[this.coef.length + other.coef.length];
		double[] e = new double[this.coef.length + other.coef.length];

		int size = 0;

		for (int i = 0; i < this.coef.length; i++) {
			c[size] = this.coef[i];
			e[size] = this.exp[i];
			size++;
		}

		for (int i = 0; i < other.coef.length; i++) {
			boolean found = false;
			for (int j = 0; j < size; j++) {
				if (e[j] == other.exp[i]) {
					c[j] += other.coef[i];
					found = true;
					break;
				}
			}
			if (!found) {
				c[size] = other.coef[i];
				e[size] = other.exp[i];
				size++;
			}
		}

		int count = 0;
		for (int i = 0; i < size; i++) {
			if (c[i] != 0) {
				count++;
			}
		}
		double[] coef = new double[count];
		double[] exp = new double[count];

		int index = 0;
		for (int i = 0; i < size; i++) {
			if (c[i] != 0) {
				coef[index] = c[i];
				exp[index] = e[i];
				index++;
			}
		}
		return new Polynomial(coef, exp);
	}

	// public Polynomial multiply(Polynomial other) {
    	// double[] c = new double[this.coef.length * other.coef.length];
    	// double[] e = new double[this.coef.length * other.coef.length];
	// }

	public double evaluate(double x) {
		double result = 0;
			for (int i = 0; i < coef.length; i++) {
				result += coef[i] * Math.pow(x, exp[i]);
			}
		return result;
	}

    public boolean hasRoot(double x) {
        return evaluate(x) == 0;
	}


	// public Polynomial(File file) throws FileNotFoundException {
   	// 	Scanner input = new Scanner(file);
	// 	input.close();
	// }

	public void saveToFile(String fileName) throws FileNotFoundException {
    	PrintWriter output = new PrintWriter(fileName);
			for (int i = 0; i < coef.length; i++) {
				if (coef[i] > 0 && i > 0) {
					output.print("+");
				}
				if (exp[i] == 0) {
					output.print(coef[i]);
				} else {
					output.print(coef[i] + "x^" + (int) exp[i]);
				}
			}
		output.close();
	}
}