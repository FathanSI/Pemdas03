public class Segitiga{
    private double Alas;
    private double Tinggi;

    public Segitiga (double Alas, double Tinggi) {
        this.Alas=Alas;
        this.Tinggi=Tinggi;
    }

    //Gettter dan Settter Alas
    public double getterAlas () {
        return Alas;
    }

    public void setterAlas (double Alas) {
        this.Alas = Alas;
    }

    //Getter dan Setter Tinggi
    public double getterTinggi () {
        return Tinggi;
    }

    public void setterTinggi (double Tinggi) {
        this.Tinggi = Tinggi;
    }

    public double getLuas () {
        return  0.5*Alas*Tinggi;
    }

    public double getKeliling () {
        return 2*Alas;
    }
}