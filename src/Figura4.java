/**
 * 3. Utwórz program o nazwie Figura4 z klasą Trojkat. Klasa powinna przechowywać
 * atrybuty potrzebne do obliczenia pola trójkąta oraz metodę obliczającą pole trójkąta.
 */

class Trojkat {
    private float podstawaTr;
    private float wysokosc;
    public float getPodstawaTr() {
        return podstawaTr;
    }

    public void setPodstawaTr(float podstawaTr) {
        if(podstawaTr<0) podstawaTr = -podstawaTr;
        this.podstawaTr = podstawaTr;
    }

    public float getWysokosc() {
        return wysokosc;
    }

    public void setWysokosc(float wysokosc) {
        if(wysokosc<0) wysokosc= -wysokosc;
        this.wysokosc = wysokosc;
    }


    public Trojkat(float podstawaTr, float wysokosc) {
//        this.podstawaTr = podstawaTr;
//        this.wysokosc = wysokosc;
        this.setWysokosc(wysokosc);
        this.setPodstawaTr(podstawaTr);
    }

    public float obliczPole() {
        return podstawaTr * wysokosc / 2;
    }
}
public class Figura4 {
    public static void main(String[] args) {
        Trojkat trojkat = new Trojkat(20, -15);
        float poleTr = trojkat.obliczPole();
        System.out.printf("Trójkąt, który ma podstawę %.2f i wysokość %.2f ma pole ->  %.2f\n", trojkat.getPodstawaTr(), trojkat.getWysokosc(), trojkat.obliczPole());

    }
}