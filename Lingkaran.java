public class Lingkaran{
    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    //Getter
    public double getterjariJari () {
        return jariJari;
    }

    //Setter
    public void setterjariJari (double jariJari) {
        this.jariJari = jariJari;
    }

    public double getLuas () {
        return  3.14*jariJari*jariJari;
    }

    public double getKeliling () {
        return 2*3.14*jariJari;
    }

}