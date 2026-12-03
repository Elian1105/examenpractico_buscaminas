
public class Casilla {

	private boolean mina;
    private boolean descubierta;
    private int minasAdyacentes;

    public Casilla() {
        mina = false;
        descubierta = false;
        minasAdyacentes = 0;
    }

    public boolean esMina() {
        return mina;
    }

    public void setMina(boolean mina) {
        this.mina = mina;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public void descubrir() {
        descubierta = true;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }
}