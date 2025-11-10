public class Main{
    public static void main(String[] args) {
        Segitiga segitiga = new Segitiga(8, 12);
        Lingkaran lingkaran = new Lingkaran(14);
        Persegi persegi = new Persegi(5);

        System.out.println("Cetak Luas dan Keliling Bangun Datar");
        System.out.println();

        System.out.println("SEGITIGA");
        System.out.println("Keliling = "+segitiga.getKeliling()+"cm");
        System.out.println("Luas = "+segitiga.getLuas()+"cm^");
        System.out.println();

        System.out.println("LINGKARAN");
        System.out.println("Keliling = "+lingkaran.getKeliling()+"cm");
        System.out.println("Luas = "+lingkaran.getLuas()+"cm^2");
        System.out.println();

        System.out.println("PERSEGI");
        System.out.println("Keliling = "+persegi.Keliling()+"cm");
        System.out.println("Luas = "+persegi.getLuas()+"cm^2");
    }
}