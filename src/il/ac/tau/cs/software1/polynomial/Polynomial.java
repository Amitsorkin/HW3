package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	public Polynomial() {
		this.coefficients = new double[1];
	}

	/*
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	public int getDegree() {
		int max = 0;
		for (int i = 0; i < this.coefficients.length; i++) {
			if (this.coefficients[i] != 0) {
				max = i;
			}
		}
		return max;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n<this.coefficients.length) {
			return this.coefficients[n];
		}

		return 0.0;
	}

	/*
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (this.coefficients.length > n) {
			this.coefficients[n] = c;
		}
		else {
		double[] new_co = new double[n+1];
		for (int i=0; i<this.coefficients.length ; i++) {
			new_co[i] = this.coefficients[i];
		}
		new_co[n] = c;
		this.coefficients = new_co;
	}
	}
	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int x = this.coefficients.length;
		int y = polynomial.coefficients.length;
		double[] new_co = new double[Math.max(x,y)];
		if (x>y) {
			for (int i=0; i<y ; i++){
				new_co[i] = this.coefficients[i] + polynomial.coefficients[i];
			}
			for (int i=y; i<x ; i++) {
				new_co[i] = this.coefficients[i];
			}
		}
		else {
			for (int i=0; i<x ; i++) {
				new_co[i] = this.coefficients[i] + polynomial.coefficients[i];
			}
			for (int i=x; i<y ; i++) {
				new_co[i] = polynomial.coefficients[i];
			}
		}
		return new Polynomial(new_co);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {

		double[] new_co = new double[this.coefficients.length];
		for (int i=0; i<this.coefficients.length; i++) {
			new_co[i] = this.coefficients[i]*a;
		}
		return new Polynomial(new_co);
	}


	public double computePolynomial(double x) {
		double result = 0;
		for (int i=0; i<this.coefficients.length; i++) {
			result += this.coefficients[i] * Math.pow(x, i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		double[] new_co = new double[Math.max(1, this.coefficients.length - 1)];
		for (int i=1; i<this.coefficients.length; i++) {
			new_co[i-1] = i * this.coefficients[i];
		}
		return new Polynomial(new_co);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_d = this.getFirstDerivation();
		if (first_d.computePolynomial(x) == 0) {
			Polynomial sec_d = first_d.getFirstDerivation();
			if (sec_d.computePolynomial(x) != 0) {
				return true;
			}
		}
		return false;
	}
}
