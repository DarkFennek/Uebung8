package h1;

public class Bruch {

	private int zaehler;
	private int nenner;

	public Bruch(int zaehler, int nenner) {
		this.zaehler = zaehler;
		this.nenner = nenner;
	}

	// a)
	private int ggT(int x, int y) {
		x = Math.abs(x);
		y = Math.abs(y);
		while (y != 0) {
			int r = x % y;
			x = y;
			y = r;
		}
		return x;
	}

	// b)
	public void shorten() {
		int g = ggT(zaehler, nenner);
		if (g != 0) {
			zaehler /= g;
			nenner /= g;
		}

		if (nenner < 0) {
			zaehler = -zaehler;
			nenner = -nenner;
		}
	}

	// c)
	public boolean hasSameValueAs(Bruch b) {

		Bruch aKopie = new Bruch(this.zaehler, this.nenner);
		Bruch bKopie = new Bruch(b.zaehler, b.nenner);
		aKopie.shorten();
		bKopie.shorten();
		return aKopie.zaehler == bKopie.zaehler && aKopie.nenner == bKopie.nenner;
	}

	public String toString() {
		return zaehler + "/" + nenner;
	}
}
