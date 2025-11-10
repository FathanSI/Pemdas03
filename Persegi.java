public class Persegi{
    private double garisSisi;

    public Persegi (double garisSisi){
        this.garisSisi = garisSisi;
    }

     public double gettergarisSisi () {
        return garisSisi;
    }

    public void setterjariJari (double garisSisi) {
        this.garisSisi = garisSisi;
    }

    public double getLuas () {
        return garisSisi*garisSisi;
    }

    public double Keliling () {
        return 4*garisSisi;
    }
}