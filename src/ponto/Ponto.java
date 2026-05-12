package ponto;

public class Ponto {

    private int coordenadaX, coordenadaY;


    public Ponto(int coordenadaX, int coordenadaY) {
        this.coordenadaX = coordenadaX;
        this.coordenadaY = coordenadaY;
    }


    public int getCoordenadaY() {
        return coordenadaY;
    }

    @Override
    public String toString() {
        return super.toString();
    }


    public int getCoordenadaX() {
        return coordenadaX;
    }

    public void setCoordenadaX(int coordenadaX) {
        this.coordenadaX = coordenadaX;
    }

    public void setCoordenadaY(int coordenadaY) {
        this.coordenadaY = coordenadaY;
    }
}


